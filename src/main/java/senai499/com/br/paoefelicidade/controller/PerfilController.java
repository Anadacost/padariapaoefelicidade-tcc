
package senai499.com.br.paoefelicidade.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import senai499.com.br.paoefelicidade.dto.AlterarSenhaForm;
import senai499.com.br.paoefelicidade.model.UsuariosModel;
import senai499.com.br.paoefelicidade.repository.UsuariosRepository;

@Controller
public class PerfilController {

    private final UsuariosRepository usuariosRepository;
    private final PasswordEncoder passwordEncoder;

    public PerfilController(
            UsuariosRepository usuariosRepository,
            PasswordEncoder passwordEncoder) {

        this.usuariosRepository = usuariosRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ABRIR TELA DE ALTERAÇÃO DE SENHA
    @GetMapping("/cliente/senha")
    public String abrirAlteracaoSenha(
            Authentication authentication,
            Model model) {

        System.out.println("========== ACESSO À SENHA ==========");
        System.out.println("USUÁRIO: " +
                (authentication != null ? authentication.getName() : "NULL"));
        System.out.println("AUTORIDADES: " +
                (authentication != null ? authentication.getAuthorities() : "NULL"));
        System.out.println("====================================");

        model.addAttribute("form", new AlterarSenhaForm());

        return "perfil/alterar-senha";
    }

    // PROCESSAR ALTERAÇÃO DE SENHA
    @PostMapping("/cliente/senha")
    public String alterarSenha(
            @ModelAttribute("form") AlterarSenhaForm form,
            Authentication authentication,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {

            if (authentication == null || !authentication.isAuthenticated()) {
                return "redirect:/login";
            }

            String email = authentication.getName();

            UsuariosModel usuario = usuariosRepository
                    .findByEmailIgnoreCase(email)
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Usuário não encontrado."));

            if (form.getSenhaAtual() == null
                    || form.getSenhaAtual().isBlank()) {
                throw new IllegalArgumentException(
                        "Informe sua senha atual.");
            }

            if (!passwordEncoder.matches(
                    form.getSenhaAtual(), usuario.getSenha())) {
                throw new IllegalArgumentException(
                        "A senha atual está incorreta.");
            }

            if (form.getNovaSenha() == null
                    || form.getNovaSenha().isBlank()) {
                throw new IllegalArgumentException(
                        "Informe a nova senha.");
            }

            if (form.getNovaSenha().length() < 8) {
                throw new IllegalArgumentException(
                        "A nova senha deve conter pelo menos 8 caracteres.");
            }

            if (form.getConfirmarSenha() == null
                    || form.getConfirmarSenha().isBlank()) {
                throw new IllegalArgumentException(
                        "Confirme sua nova senha.");
            }

            if (!form.getNovaSenha().equals(form.getConfirmarSenha())) {
                throw new IllegalArgumentException(
                        "A confirmação da senha não corresponde.");
            }

            if (passwordEncoder.matches(
                    form.getNovaSenha(), usuario.getSenha())) {
                throw new IllegalArgumentException(
                        "A nova senha deve ser diferente da senha atual.");
            }

            usuario.setSenha(
                    passwordEncoder.encode(form.getNovaSenha()));

            usuariosRepository.save(usuario);

            redirectAttributes.addFlashAttribute(
                    "sucesso",
                    "Sua senha foi alterada com sucesso!");

            return "redirect:/cliente/senha";

        } catch (IllegalArgumentException e) {

            model.addAttribute("form", form);
            model.addAttribute("erro", e.getMessage());

            return "perfil/alterar-senha";
        }
    }
}
