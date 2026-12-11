
package senai499.com.br.paoefelicidade.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import senai499.com.br.paoefelicidade.model.StatusPedidos;
import senai499.com.br.paoefelicidade.repository.PedidosRepository;
import senai499.com.br.paoefelicidade.repository.ItensPedidoRepository;

@Controller
@RequestMapping("/admin/vendas")
public class AdminVendasController {

    private final PedidosRepository pedidosRepository;
    private final ItensPedidoRepository itensPedidoRepository;

    public AdminVendasController(
            PedidosRepository pedidosRepository,
            ItensPedidoRepository itensPedidoRepository) {

        this.pedidosRepository = pedidosRepository;
        this.itensPedidoRepository = itensPedidoRepository;
    }

    // =========================================
    // LISTAR TODOS OS PEDIDOS
    // Mais recentes primeiro
    // =========================================
    @GetMapping
    public String listarVendas(Model model) {

        model.addAttribute(
                "pedidos",
                pedidosRepository.findAllByOrderByDataPedidoDesc()
        );

        model.addAttribute(
                "statusDisponiveis",
                StatusPedidos.values()
        );

        return "admin/vendas";
    }

    // =========================================
    // HISTÓRICO DE PRODUTOS VENDIDOS
    // =========================================
    @GetMapping("/historico")
    public String consultarHistoricoVendas(Model model) {

        model.addAttribute(
                "itensVendidos",
                itensPedidoRepository
                        .findByPedido_StatusNotOrderByPedido_DataPedidoDesc(
                                StatusPedidos.CANCELADO
                        )
        );

        return "admin/consultar-vendas";
    }

    // =========================================
    // LISTAR SOMENTE PEDIDOS PENDENTES
    // Mais antigos primeiro
    // =========================================
    @GetMapping("/pendentes")
    public String listarPendentes(Model model) {

        model.addAttribute(
                "pedidos",
                pedidosRepository.findByStatusOrderByDataPedidoAsc(
                        StatusPedidos.PENDENTE
                )
        );

        return "admin/vendas-pendentes";
    }

    // =========================================
    // ALTERAR STATUS DO PEDIDO
    // Disponível para ADMIN e FUNCIONÁRIO
    // =========================================
    @PostMapping("/alterar-status/{id}")
    public String alterarStatus(
            @PathVariable Long id,
            @RequestParam StatusPedidos status,
            @RequestParam(required = false) String origem,
            RedirectAttributes redirectAttributes) {

        String destino = "funcionario".equals(origem)
                ? "redirect:/funcionario/pedidos"
                : "redirect:/admin/vendas";

        return pedidosRepository.findById(id).map(pedido -> {

            pedido.setStatus(status);
            pedidosRepository.save(pedido);

            redirectAttributes.addFlashAttribute(
                    "mensagem",
                    "Status do pedido atualizado com sucesso!"
            );

            return destino;

        }).orElseGet(() -> {

            redirectAttributes.addFlashAttribute(
                    "mensagem",
                    "Pedido não encontrado."
            );

            return destino;
        });
    }
}
