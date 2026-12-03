
package senai499.com.br.paoefelicidade.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import senai499.com.br.paoefelicidade.repository.PedidosRepository;

@Controller
@RequestMapping("/admin/vendas")
public class AdminVendasController {

    private final PedidosRepository pedidosRepository;

    public AdminVendasController(PedidosRepository pedidosRepository) {
        this.pedidosRepository = pedidosRepository;
    }

    // ==========================================
    // LISTAR TODOS OS PEDIDOS
    // ACESSO EXCLUSIVO DO ADMINISTRADOR
    // ==========================================
    @GetMapping
    public String listarVendas(Model model) {

        model.addAttribute(
                "pedidos",
                pedidosRepository.findAllByOrderByDataPedidoDesc()
        );

        return "admin/vendas";
    }
}
