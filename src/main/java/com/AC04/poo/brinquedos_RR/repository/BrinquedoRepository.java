package com.AC04.poo.brinquedos_RR.repository;

import com.AC04.poo.brinquedos_RR.model.Brinquedo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BrinquedoRepository extends JpaRepository<Brinquedo, Long>{

    List<Brinquedo> findByNomeContainingIgnoreCase(String nome);

    List<Brinquedo> findByTipoIgnoreCase(String tipo);

    List<Brinquedo> findByMarcaIgnoreCase(String marca);
}
