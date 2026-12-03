
package senai499.com.br.paoefelicidade.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import senai499.com.br.paoefelicidade.model.PedidosModel;
import senai499.com.br.paoefelicidade.model.StatusPedidos;
import senai499.com.br.paoefelicidade.repository.PedidosRepository;

@Service
public class PedidosService {

    private final PedidosRepository pedidosRepository;

    public PedidosService(PedidosRepository pedidosRepository) {
        this.pedidosRepository = pedidosRepository;
    }

    // ==========================================
    // QUANTIDADE TOTAL DE PEDIDOS
    // ==========================================
    @Transactional(readOnly = true)
    public long contarPedidos() {
        return pedidosRepository.count();
    }

    // ==========================================
    // QUANTIDADE DE PEDIDOS PENDENTES
    // ==========================================
    @Transactional(readOnly = true)
    public long contarPedidosPendentes() {
        return pedidosRepository.countByStatus(StatusPedidos.PENDENTE);
    }

    // ==========================================
    // TOTAL DE VENDAS
    // ==========================================
    @Transactional(readOnly = true)
    public BigDecimal calcularTotalVendas() {
        BigDecimal total = pedidosRepository.somarTotalVendas();

        return total != null ? total : BigDecimal.ZERO;
    }

    // ==========================================
    // ÚLTIMOS CINCO PEDIDOS
    // ==========================================
    @Transactional(readOnly = true)
    public List<PedidosModel> buscarUltimosPedidos() {
        return pedidosRepository.findTop5ByOrderByDataPedidoDesc();
    }
}
