
package senai499.com.br.paoefelicidade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import senai499.com.br.paoefelicidade.model.ItensPedidoModel;
import senai499.com.br.paoefelicidade.model.StatusPedidos;

@Repository
public interface ItensPedidoRepository
        extends JpaRepository<ItensPedidoModel, Long> {

    @EntityGraph(attributePaths = {
            "produto",
            "pedido",
            "pedido.cliente"
    })
    List<ItensPedidoModel>
    findByPedido_StatusNotOrderByPedido_DataPedidoDesc(
            StatusPedidos status
    );
}
