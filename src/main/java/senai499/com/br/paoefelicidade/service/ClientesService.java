
package senai499.com.br.paoefelicidade.service;

import java.util.List;
import java.util.Locale;

import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import senai499.com.br.paoefelicidade.dto.CadastroClienteDTO;
import senai499.com.br.paoefelicidade.model.ClientesModel;
import senai499.com.br.paoefelicidade.model.PerfilUsuario;
import senai499.com.br.paoefelicidade.model.UsuariosModel;
import senai499.com.br.paoefelicidade.repository.ClientesRepository;
import senai499.com.br.paoefelicidade.repository.UsuariosRepository;

@Service
public class ClientesService {

    private final ClientesRepository clientesRepository;
    private final UsuariosRepository usuariosRepository;
    private final PasswordEncoder passwordEncoder;

    public ClientesService(
            ClientesRepository clientesRepository,
            UsuariosRepository usuariosRepository,
            PasswordEncoder passwordEncoder) {

        this.clientesRepository = clientesRepository;
        this.usuariosRepository = usuariosRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ==========================================
    // CADASTRAR CLIENTE
    // ==========================================
    @Transactional
    public void cadastrar(CadastroClienteDTO form) {

        validarCampos(form);

        if (form.getSenha() == null || form.getSenha().length() < 8) {
            throw new IllegalArgumentException(
                    "A senha deve possuir pelo menos 8 caracteres.");
        }

        if (!form.getSenha().equals(form.getConfirmarSenha())) {
            throw new IllegalArgumentException(
                    "As senhas não coincidem.");
        }

        salvarCliente(form, form.getSenha());
    }

    // ==========================================
    // CADASTRAR CLIENTE PELO SISTEMA
    // ==========================================
    @Transactional
    public void cadastrarPeloSistema(CadastroClienteDTO form) {

        validarCampos(form);

        salvarCliente(form, "12345678");
    }

    // ==========================================
    // VALIDAR CAMPOS
    // ==========================================
    private void validarCampos(CadastroClienteDTO form) {

        if (form.getNome() == null || form.getNome().isBlank()
                || form.getCpf() == null || form.getCpf().isBlank()
                || form.getTelefone() == null || form.getTelefone().isBlank()
                || form.getEmail() == null || form.getEmail().isBlank()) {

            throw new IllegalArgumentException(
                    "Preencha todos os campos obrigatórios.");
        }
    }

    // ==========================================
    // SALVAR CLIENTE
    // ==========================================
    private void salvarCliente(CadastroClienteDTO form, String senha) {

        String cpf = form.getCpf().replaceAll("\\D", "");
        String email = form.getEmail().trim().toLowerCase(Locale.ROOT);

        if (cpf.length() != 11) {
            throw new IllegalArgumentException(
                    "Informe um CPF válido.");
        }

        if (clientesRepository.existsByCpf(cpf)) {
            throw new IllegalArgumentException(
                    "Este CPF já está cadastrado.");
        }

        if (usuariosRepository.existsByEmailIgnoreCase(email)) {
            throw new IllegalArgumentException(
                    "Este e-mail já está cadastrado.");
        }

        UsuariosModel usuario = new UsuariosModel();

        usuario.setEmail(email);
        usuario.setSenha(passwordEncoder.encode(senha));
        usuario.setPerfil(PerfilUsuario.CLIENTE);
        usuario.setAtivo(true);

        usuariosRepository.save(usuario);

        ClientesModel cliente = new ClientesModel();

        cliente.setNome(form.getNome().trim());
        cliente.setCpf(cpf);
        cliente.setTelefone(form.getTelefone().trim());
        cliente.setUsuario(usuario);
        cliente.setAtivo(true);

        clientesRepository.save(cliente);
    }

    // ==========================================
    // PESQUISAR CLIENTES
    // ==========================================
    @Transactional(readOnly = true)
    public List<ClientesModel> pesquisar(String busca) {

        if (busca == null || busca.isBlank()) {
            return clientesRepository.findAll(
                    Sort.by(Sort.Direction.ASC, "nome"));
        }

        String termo = busca.trim();

        return clientesRepository.findAll(
                        Sort.by(Sort.Direction.ASC, "nome"))
                .stream()
                .filter(cliente ->
                        (cliente.getNome() != null
                                && cliente.getNome().toLowerCase(Locale.ROOT)
                                .contains(termo.toLowerCase(Locale.ROOT)))
                                ||
                                (cliente.getCpf() != null
                                        && cliente.getCpf().contains(termo)))
                .toList();
    }

    // ==========================================
    // BUSCAR CLIENTE POR ID
    // ==========================================
    @Transactional(readOnly = true)
    public ClientesModel buscarPorId(Long id) {

        return clientesRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Cliente não encontrado."));
    }

    // ==========================================
    // ATUALIZAR CLIENTE
    // ==========================================
    @Transactional
    public void atualizar(Long id, CadastroClienteDTO form) {

        validarCampos(form);

        ClientesModel cliente = buscarPorId(id);

        String cpf = form.getCpf().replaceAll("\\D", "");
        String email = form.getEmail().trim().toLowerCase(Locale.ROOT);

        if (cpf.length() != 11) {
            throw new IllegalArgumentException(
                    "Informe um CPF válido.");
        }

        if (clientesRepository.existsByCpfAndIdNot(cpf, id)) {
            throw new IllegalArgumentException(
                    "Este CPF já está cadastrado.");
        }

        UsuariosModel usuario = cliente.getUsuario();

        if (usuario != null
                && usuariosRepository.existsByEmailIgnoreCaseAndIdNot(
                email, usuario.getId())) {

            throw new IllegalArgumentException(
                    "Este e-mail já está cadastrado.");
        }

        cliente.setNome(form.getNome().trim());
        cliente.setCpf(cpf);
        cliente.setTelefone(form.getTelefone().trim());

        if (usuario != null) {
            usuario.setEmail(email);
            usuariosRepository.save(usuario);
        }

        clientesRepository.save(cliente);
    }

    // ==========================================
    // BUSCAR PERFIL DO CLIENTE LOGADO
    // ==========================================
    @Transactional(readOnly = true)
    public ClientesModel buscarPorUsuarioId(Long usuarioId) {

        return clientesRepository.findByUsuario_Id(usuarioId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Cliente não encontrado."));
    }

    // ==========================================
    // ATUALIZAR PERFIL DO CLIENTE LOGADO
    // ==========================================
    @Transactional
    public void atualizarPerfil(Long usuarioId, CadastroClienteDTO form) {

        if (form.getNome() == null || form.getNome().isBlank()
                || form.getTelefone() == null || form.getTelefone().isBlank()
                || form.getEmail() == null || form.getEmail().isBlank()) {

            throw new IllegalArgumentException(
                    "Preencha todos os campos obrigatórios.");
        }

        ClientesModel cliente = clientesRepository.findByUsuario_Id(usuarioId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Cliente não encontrado."));

        UsuariosModel usuario = cliente.getUsuario();

        if (usuario == null) {
            throw new IllegalArgumentException(
                    "Usuário não encontrado para este cliente.");
        }

        String email = form.getEmail().trim().toLowerCase(Locale.ROOT);

        if (usuariosRepository.existsByEmailIgnoreCaseAndIdNot(
                email, usuario.getId())) {

            throw new IllegalArgumentException(
                    "Este e-mail já está cadastrado.");
        }

        cliente.setNome(form.getNome().trim());
        cliente.setTelefone(form.getTelefone().trim());

        usuario.setEmail(email);

        clientesRepository.save(cliente);
        usuariosRepository.save(usuario);
    }

    // ==========================================
    // ALTERAR SENHA DO CLIENTE PELO ADMIN
    // ==========================================
    @Transactional
    public void alterarSenhaPeloAdmin(
            Long id,
            String novaSenha,
            String confirmarSenha) {

        ClientesModel cliente = buscarPorId(id);

        if (cliente.getUsuario() == null) {
            throw new IllegalArgumentException(
                    "Não existe um usuário vinculado a este cliente.");
        }

        if (novaSenha == null || novaSenha.isBlank()
                || confirmarSenha == null || confirmarSenha.isBlank()) {

            throw new IllegalArgumentException(
                    "Preencha os dois campos de senha.");
        }

        if (novaSenha.length() < 8) {
            throw new IllegalArgumentException(
                    "A nova senha deve possuir pelo menos 8 caracteres.");
        }

        if (!novaSenha.equals(confirmarSenha)) {
            throw new IllegalArgumentException(
                    "A nova senha e a confirmação não coincidem.");
        }

        UsuariosModel usuario = cliente.getUsuario();

        usuario.setSenha(passwordEncoder.encode(novaSenha));

        usuariosRepository.save(usuario);
    }

    // ==========================================
    // ALTERAR STATUS DO CLIENTE
    // ==========================================
    @Transactional
    public void alterarStatus(Long id) {

        ClientesModel cliente = buscarPorId(id);

        cliente.setAtivo(!cliente.isAtivo());

        clientesRepository.save(cliente);
    }
}
