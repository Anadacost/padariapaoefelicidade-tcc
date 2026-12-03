
package senai499.com.br.paoefelicidade.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import senai499.com.br.paoefelicidade.service.PedidosService;

@Controller
public class PaginasController {

    private final PedidosService pedidosService;

    public PaginasController(PedidosService pedidosService) {
        this.pedidosService = pedidosService;
    }

    // ==========================================
    // PAINEL DO CLIENTE
    // ==========================================
    @GetMapping("/cliente")
    public String cliente() {
        return "cliente/index";
    }

    // ==========================================
    // PÁGINA INICIAL
    // ==========================================
    @GetMapping({"/", "/index"})
    public String index() {
        return "index";
    }

    // ==========================================
    // LOGIN
    // ==========================================
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // ==========================================
    // PAINEL ADMINISTRATIVO
    // ==========================================
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute(
                "totalPedidos",
                pedidosService.contarPedidos());

        model.addAttribute(
                "pedidosPendentes",
                pedidosService.contarPedidosPendentes());

        model.addAttribute(
                "totalVendas",
                pedidosService.calcularTotalVendas());

        model.addAttribute(
                "ultimosPedidos",
                pedidosService.buscarUltimosPedidos());

        return "admin/dashboard";
    }

    // ==========================================
    // PAINEL DO FUNCIONÁRIO
    // ==========================================
    @GetMapping("/funcionario")
    public String funcionario() {
        return "admin/funcionarios/index";
    }

    // ==========================================
    // ACESSO NEGADO
    // ==========================================
    @GetMapping("/acesso-negado")
    public String acessoNegado() {
        return "acesso-negado";
    }
}
