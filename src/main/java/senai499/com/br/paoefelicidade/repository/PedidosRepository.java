
        package senai499.com.br.paoefelicidade.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import senai499.com.br.paoefelicidade.model.PedidosModel;
import senai499.com.br.paoefelicidade.model.StatusPedidos;

@Repository
public interface PedidosRepository extends JpaRepository<PedidosModel, Long> {

    // PEDIDOS DO CLIENTE
    @EntityGraph(attributePaths = {
            "itens",
            "itens.produto"
    })
    List<PedidosModel> findByCliente_IdOrderByDataPedidoDesc(Long clienteId);

    // ÚLTIMOS CINCO PEDIDOS
    @EntityGraph(attributePaths = {
            "cliente"
    })
    List<PedidosModel> findTop5ByOrderByDataPedidoDesc();

    // TODOS OS PEDIDOS PARA O ADMINISTRADOR
    @EntityGraph(attributePaths = {
            "cliente",
            "itens",
            "itens.produto"
    })
    List<PedidosModel> findAllByOrderByDataPedidoDesc();

    // PEDIDOS FILTRADOS POR STATUS - MAIS RECENTES PRIMEIRO
    @EntityGraph(attributePaths = {
            "cliente",
            "itens",
            "itens.produto"
    })
    List<PedidosModel> findByStatusOrderByDataPedidoDesc(
            StatusPedidos status
    );

    // PEDIDOS PENDENTES - MAIS ANTIGOS PRIMEIRO
    @EntityGraph(attributePaths = {
            "cliente",
            "itens",
            "itens.produto"
    })
    List<PedidosModel> findByStatusOrderByDataPedidoAsc(
            StatusPedidos status
    );

    // CONTAR PEDIDOS POR STATUS
    long countByStatus(StatusPedidos status);

    // SOMAR VALOR DOS PEDIDOS
    @Query("SELECT COALESCE(SUM(p.valorTotal), 0) FROM PedidosModel p")
    BigDecimal somarTotalVendas();
}
