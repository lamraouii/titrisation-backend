package com.titrisation.benchmark.repository;

import com.titrisation.benchmark.model.OperationTitrisation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OperationTitrisationRepository extends JpaRepository<OperationTitrisation, Long> {
    List<OperationTitrisation> findByPays(String pays);
    List<OperationTitrisation> findByType(String type);
    List<OperationTitrisation> findBySecteur(String secteur);

    @Query("SELECT o.pays, COUNT(o) FROM OperationTitrisation o GROUP BY o.pays")
    List<Object[]> countByCountry();

    @Query("SELECT o.type, COUNT(o) FROM OperationTitrisation o GROUP BY o.type")
    List<Object[]> countByType();

    @Query("SELECT o.secteur, COUNT(o) FROM OperationTitrisation o GROUP BY o.secteur")
    List<Object[]> countBySector();


}