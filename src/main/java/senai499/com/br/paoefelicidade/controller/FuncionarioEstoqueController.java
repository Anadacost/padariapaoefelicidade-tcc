
package senai499.com.br.paoefelicidade.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import senai499.com.br.paoefelicidade.model.ProdutosModel;
import senai499.com.br.paoefelicidade.repository.ProdutosRepository;

@Controller
@RequestMapping("/funcionario/estoque")
public class FuncionarioEstoqueController {

    private final ProdutosRepository produtosRepository;

    public FuncionarioEstoqueController(
            ProdutosRepository produtosRepository) {
        this.produtosRepository = produtosRepository;
    }

    @GetMapping
    public String consultarEstoque(Model model) {

        List<ProdutosModel> produtos =
                produtosRepository.findByAtivoTrueOrderByNomeAsc();

        List<ProdutosModel> produtosEstoqueBaixo = produtos.stream()
                .filter(produto -> produto.getQuantidadeEstoque() != null
                        && produto.getQuantidadeEstoque() < 10)
                .collect(Collectors.toList());

        model.addAttribute("produtos", produtos);
        model.addAttribute("produtosEstoqueBaixo", produtosEstoqueBaixo);

        return "funcionario/estoque";
    }
}
