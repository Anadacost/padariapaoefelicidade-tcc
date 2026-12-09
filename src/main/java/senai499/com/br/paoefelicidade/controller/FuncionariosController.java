
package senai499.com.br.paoefelicidade.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import senai499.com.br.paoefelicidade.dto.CadastroFuncionarioDTO;
import senai499.com.br.paoefelicidade.model.Cargo;
import senai499.com.br.paoefelicidade.model.FuncionariosModel;
import senai499.com.br.paoefelicidade.repository.HistoricoDesligamentoRepository;
import senai499.com.br.paoefelicidade.service.FuncionariosService;

@Controller
@RequestMapping("/admin/funcionarios")
public class FuncionariosController {

    private final FuncionariosService funcionariosService;
    private final HistoricoDesligamentoRepository historicoRepository;

    public FuncionariosController(
            FuncionariosService funcionariosService,
            HistoricoDesligamentoRepository historicoRepository) {

        this.funcionariosService = funcionariosService;
        this.historicoRepository = historicoRepository;
    }

    // ==========================================
    // LISTAR FUNCIONÁRIOS
    // ==========================================

    @GetMapping
    public String listar(
            @RequestParam(required = false) String busca,
            Model model) {

        model.addAttribute(
                "funcionarios",
                funcionariosService.pesquisar(busca));

        model.addAttribute("busca", busca);

        return "admin/funcionarios/index";
    }

    // ==========================================
    // DETALHES DO FUNCIONÁRIO
    // ==========================================

    @GetMapping("/detalhes/{id}")
    public String detalhes(
            @PathVariable Long id,
            Model model) {

        FuncionariosModel funcionario =
                funcionariosService.buscarPorId(id);

        model.addAttribute("funcionario", funcionario);

        return "admin/funcionarios/detalhes";
    }

    // ==========================================
    // FORMULÁRIO DE CADASTRO
    // ==========================================

    @GetMapping("/novo")
    public String novo(Model model) {

        model.addAttribute(
                "funcionario",
                new CadastroFuncionarioDTO());

        model.addAttribute("cargos", Cargo.values());

        return "admin/funcionarios/cadastro";
    }

    // ==========================================
    // SALVAR FUNCIONÁRIO
    // ==========================================

    @PostMapping("/salvar")
    public String cadastrar(
            @ModelAttribute("funcionario") CadastroFuncionarioDTO form,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {

            funcionariosService.cadastrar(form);

            redirectAttributes.addFlashAttribute(
                    "sucesso",
                    "Funcionário cadastrado com sucesso!");

            return "redirect:/admin/funcionarios";

        } catch (IllegalArgumentException e) {

            model.addAttribute("erro", e.getMessage());
            model.addAttribute("cargos", Cargo.values());

            return "admin/funcionarios/cadastro";
        }
    }

    // ==========================================
    // FORMULÁRIO DE EDIÇÃO
    // ==========================================

    @GetMapping("/editar/{id}")
    public String editar(
            @PathVariable Long id,
            Model model) {

        FuncionariosModel funcionario =
                funcionariosService.buscarPorId(id);

        CadastroFuncionarioDTO form =
                new CadastroFuncionarioDTO();

        form.setNome(funcionario.getNome());
        form.setCpf(funcionario.getCpf());
        form.setTelefone(funcionario.getTelefone());
        form.setCargo(funcionario.getCargo());
        form.setDataAdmissao(funcionario.getDataAdmissao());
        form.setEmail(funcionario.getUsuario().getEmail());
        form.setSenha("");

        model.addAttribute("funcionario", form);
        model.addAttribute("id", id);
        model.addAttribute("cargos", Cargo.values());

        return "admin/funcionarios/editar";
    }

    // ==========================================
    // ATUALIZAR FUNCIONÁRIO
    // ==========================================

    @PostMapping("/editar/{id}")
    public String atualizar(
            @PathVariable Long id,
            @ModelAttribute("funcionario") CadastroFuncionarioDTO form,
            Model model,
            RedirectAttributes redirectAttributes) {

        try {

            funcionariosService.editar(id, form);

            redirectAttributes.addFlashAttribute(
                    "sucesso",
                    "Funcionário atualizado com sucesso!");

            return "redirect:/admin/funcionarios";

        } catch (IllegalArgumentException e) {

            model.addAttribute("erro", e.getMessage());
            model.addAttribute("id", id);
            model.addAttribute("cargos", Cargo.values());

            return "admin/funcionarios/editar";
        }
    }

    // ==========================================
    // INATIVAR FUNCIONÁRIO
    // ==========================================

    @PostMapping("/desativar/{id}")
    public String desativar(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        funcionariosService.desativar(id);

        redirectAttributes.addFlashAttribute(
                "sucesso",
                "Funcionário inativado com sucesso!");

        return "redirect:/admin/funcionarios";
    }

    // ==========================================
    // ATIVAR FUNCIONÁRIO
    // ==========================================

    @PostMapping("/reativar/{id}")
    public String reativar(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        funcionariosService.reativar(id);

        redirectAttributes.addFlashAttribute(
                "sucesso",
                "Funcionário reativado com sucesso!");

        return "redirect:/admin/funcionarios";
    }

    // ==========================================
    // ABRIR TELA DE EXCLUSÃO
    // ==========================================

    @GetMapping("/excluir/{id}")
    public String confirmarExclusao(
            @PathVariable Long id,
            Model model) {

        FuncionariosModel funcionario =
                funcionariosService.buscarPorId(id);

        model.addAttribute("funcionario", funcionario);

        return "admin/funcionarios/excluir";
    }

    // ==========================================
    // EXCLUIR E REGISTRAR NO HISTÓRICO
    // ==========================================

    @PostMapping("/excluir/{id}")
    public String excluir(
            @PathVariable Long id,
            @RequestParam String motivo,
            @RequestParam String justificativa,
            RedirectAttributes redirectAttributes) {

        try {

            funcionariosService.excluirDefinitivamente(
                    id,
                    motivo,
                    justificativa);

            redirectAttributes.addFlashAttribute(
                    "sucesso",
                    "Funcionário desligado e registrado no histórico com sucesso!");

            return "redirect:/admin/funcionarios/historico";

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "erro",
                    e.getMessage());

            return "redirect:/admin/funcionarios/excluir/" + id;

        } catch (DataIntegrityViolationException e) {

            redirectAttributes.addFlashAttribute(
                    "erro",
                    "Não foi possível excluir este funcionário porque existem registros vinculados à sua conta. O histórico não foi alterado.");

            return "redirect:/admin/funcionarios";
        }
    }

    // ==========================================
    // HISTÓRICO DE DESLIGAMENTOS
    // ==========================================

    @GetMapping("/historico")
    public String historico(Model model) {

        model.addAttribute(
                "historicos",
                historicoRepository.findAllByOrderByDataDesligamentoDesc());

        return "admin/funcionarios/historico";
    }

    // ==========================================
    // DETALHES DO DESLIGAMENTO
    // ==========================================

    @GetMapping("/historico/detalhes/{id}")
    public String detalhesHistorico(
            @PathVariable Long id,
            Model model) {

        var historico = historicoRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Registro de desligamento não encontrado."));

        model.addAttribute("historico", historico);

        return "admin/funcionarios/historico-detalhes";
    }
}
