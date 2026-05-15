package com.titrisation.benchmark.service;

import com.titrisation.benchmark.dto.BenchmarkDTO;
import com.titrisation.benchmark.dto.OperationTitrisationDTO;
import com.titrisation.benchmark.model.OperationTitrisation;
import com.titrisation.benchmark.repository.OperationTitrisationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OperationTitrisationService {

    private final OperationTitrisationRepository repository;

    public OperationTitrisationService(OperationTitrisationRepository repository) {
        this.repository = repository;
    }

    public List<OperationTitrisation> getAll() {
        return repository.findAll();
    }

    public OperationTitrisation save(OperationTitrisationDTO dto) {

        OperationTitrisation op = OperationTitrisation.builder()
                .nom(dto.nom)
                .pays(dto.pays)
                .type(dto.type)
                .montant(dto.montant)
                .dateEmission(dto.dateEmission)
                .secteur(dto.secteur)
                .build();

        return repository.save(op);
    }

    public List<OperationTitrisation> byCountry(String pays) {
        return repository.findByPays(pays);
    }

    public List<BenchmarkDTO> operationsByCountry() {

        return repository.countByCountry()
                .stream()
                .map(obj -> new BenchmarkDTO(
                        (String) obj[0],
                        (Long) obj[1]
                ))
                .toList();
    }

    public List<BenchmarkDTO> operationsByType() {

        return repository.countByType()
                .stream()
                .map(obj -> new BenchmarkDTO(
                        (String) obj[0],
                        (Long) obj[1]
                ))
                .toList();
    }

    public List<BenchmarkDTO> operationsBySector() {

        return repository.countBySector()
                .stream()
                .map(obj -> new BenchmarkDTO(
                        (String) obj[0],
                        (Long) obj[1]
                ))
                .toList();
    }

}