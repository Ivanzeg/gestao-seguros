package com.seguradora.gestaoseguros.repository;
import com.seguradora.gestaoseguros.model.Seguro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SeguroRepository extends JpaRepository<Seguro, Long> {

    List<Seguro> findByStatus(String status);

    List<Seguro> findByNumeroApolice(String numeroApolice);

}
