
package senai499.com.br.paoefelicidade.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import senai499.com.br.paoefelicidade.dto.CadastroClienteDTO;
import senai499.com.br.paoefelicidade.model.ClientesModel;
import senai499.com.br.paoefelicidade.service.ClientesService;

@Controller
public class ClientesController {

    private final ClientesService clientesService;

    public ClientesController(ClientesService clientesService) {
        this.clientesService = clientesService;
    }

    // ==========================================
    // TELA DE CADASTRO
    // ==========================================
    @GetMapping("/cliente/cadastro")
    public String cadastro(Model model) {

        model.addAttribute("cliente", new CadastroClienteDTO());

        return "cliente/cadastro";
    }

    // ==========================================
    // SALVAR CADASTRO
    // ==========================================
    @PostMapping("/cliente/cadastro")
    public String cadastrar(
            @ModelAttribute("cliente") CadastroClienteDTO form,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {

            clientesService.cadastrar(form);

            redirectAttributes.addFlashAttribute(
                    "sucesso",
                    "Cadastro realizado com sucesso! Faça login para continuar.");

            return "redirect:/login";

        } catch (IllegalArgumentException e) {

            model.addAttribute("erro", e.getMessage());

            return "cliente/cadastro";
        }
    }

    // ==========================================
    // CONSULTAR MEU PERFIL
    // ==========================================
    @GetMapping("/cliente/perfil")
    public String perfil(HttpSession session, Model model) {

        Long usuarioId = (Long) session.getAttribute("usuarioId");

        if (usuarioId == null) {
            return "redirect:/login";
        }

        ClientesModel cliente =
                clientesService.buscarPorUsuarioId(usuarioId);

        CadastroClienteDTO form = new CadastroClienteDTO();

        form.setNome(cliente.getNome());
        form.setCpf(cliente.getCpf());
        form.setTelefone(cliente.getTelefone());
        form.setEmail(cliente.getUsuario().getEmail());

        model.addAttribute("cliente", form);

        return "cliente/perfil";
    }

    // ==========================================
    // ATUALIZAR MEU PERFIL
    // ==========================================
    @PostMapping("/cliente/perfil/atualizar")
    public String atualizarPerfil(
            @ModelAttribute("cliente") CadastroClienteDTO form,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Long usuarioId = (Long) session.getAttribute("usuarioId");

        if (usuarioId == null) {
            return "redirect:/login";
        }

        try {

            clientesService.atualizarPerfil(usuarioId, form);

            redirectAttributes.addFlashAttribute(
                    "sucesso",
                    "Seus dados foram atualizados com sucesso!");

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "erro",
                    e.getMessage());
        }

        return "redirect:/cliente/perfil";
    }
}
