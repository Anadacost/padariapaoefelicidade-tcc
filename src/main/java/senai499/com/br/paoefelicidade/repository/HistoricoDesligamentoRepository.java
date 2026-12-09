package senai499.com.br.paoefelicidade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import senai499.com.br.paoefelicidade.model.HistoricoDesligamentoModel;

@Repository
public interface HistoricoDesligamentoRepository
        extends JpaRepository<HistoricoDesligamentoModel, Long> {

    List<HistoricoDesligamentoModel> findAllByOrderByDataDesligamentoDesc();

}