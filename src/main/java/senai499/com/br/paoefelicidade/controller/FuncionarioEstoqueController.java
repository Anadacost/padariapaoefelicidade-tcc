
package senai499.com.br.paoefelicidade.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import senai499.com.br.paoefelicidade.model.ProdutosModel;
import senai499.com.br.paoefelicidade.repository.ProdutosRepository;
import senai499.com.br.paoefelicidade.service.ProdutosService;

@Controller
@RequestMapping("/funcionario/estoque")
public class FuncionarioEstoqueController {

    private final ProdutosRepository produtosRepository;
    private final ProdutosService produtosService;

    public FuncionarioEstoqueController(
            ProdutosRepository produtosRepository,
            ProdutosService produtosService) {

        this.produtosRepository = produtosRepository;
        this.produtosService = produtosService;
    }

    // CONSULTAR ESTOQUE
    @GetMapping
    public String consultarEstoque(Model model) {

        List<ProdutosModel> produtos =
                produtosRepository.findByAtivoTrueOrderByNomeAsc();

        List<ProdutosModel> produtosEstoqueBaixo = produtos.stream()
                .filter(produto ->
                        produto.getQuantidadeEstoque() != null
                                && produto.getQuantidadeEstoque() < 10)
                .collect(Collectors.toList());

        model.addAttribute("produtos", produtos);
        model.addAttribute("produtosEstoqueBaixo", produtosEstoqueBaixo);

        return "funcionario/estoque";
    }

    // ATUALIZAR QUANTIDADE EM ESTOQUE
    @PostMapping("/atualizar/{id}")
    public String atualizarQuantidade(
            @PathVariable Long id,
            @RequestParam Integer quantidadeEstoque,
            RedirectAttributes redirectAttributes) {

        try {
            produtosService.atualizarQuantidadeEstoque(
                    id, quantidadeEstoque);

            redirectAttributes.addFlashAttribute(
                    "mensagem", "Estoque atualizado com sucesso!");

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "erro", e.getMessage());
        }

        return "redirect:/funcionario/estoque";
    }
}
