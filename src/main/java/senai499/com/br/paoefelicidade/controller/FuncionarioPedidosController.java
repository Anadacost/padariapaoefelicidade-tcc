
package senai499.com.br.paoefelicidade.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import senai499.com.br.paoefelicidade.model.StatusPedidos;
import senai499.com.br.paoefelicidade.repository.PedidosRepository;
import senai499.com.br.paoefelicidade.repository.ItensPedidoRepository;

@Controller
@RequestMapping("/funcionario/pedidos")
public class FuncionarioPedidosController {

    private final PedidosRepository pedidosRepository;
    private final ItensPedidoRepository itensPedidoRepository;

    public FuncionarioPedidosController(
            PedidosRepository pedidosRepository,
            ItensPedidoRepository itensPedidoRepository) {

        this.pedidosRepository = pedidosRepository;
        this.itensPedidoRepository = itensPedidoRepository;
    }

    // CONSULTAR TODOS OS PEDIDOS
    @GetMapping
    public String consultarPedidos(Model model) {

        model.addAttribute(
                "pedidos",
                pedidosRepository.findAllByOrderByDataPedidoDesc()
        );

        model.addAttribute(
                "statusDisponiveis",
                StatusPedidos.values()
        );

        return "funcionario/pedidos";
    }

    // CONSULTAR PEDIDOS PENDENTES
    @GetMapping("/pendentes")
    public String consultarPedidosPendentes(Model model) {

        model.addAttribute(
                "pedidos",
                pedidosRepository.findByStatusOrderByDataPedidoAsc(
                        StatusPedidos.PENDENTE
                )
        );

        return "funcionario/pedidos-pendentes";
    }

    // CONSULTAR HISTÓRICO DE VENDAS
    @GetMapping("/historico")
    public String consultarHistoricoVendas(Model model) {

        model.addAttribute(
                "itensVendidos",
                itensPedidoRepository
                        .findByPedido_StatusNotOrderByPedido_DataPedidoDesc(
                                StatusPedidos.CANCELADO
                        )
        );

        return "funcionario/pedidos-historico";
    }
}
