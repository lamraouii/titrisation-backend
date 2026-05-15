package com.titrisation.benchmark.controller;

import com.titrisation.benchmark.dto.BenchmarkDTO;
import com.titrisation.benchmark.dto.OperationTitrisationDTO;
import com.titrisation.benchmark.model.OperationTitrisation;
import com.titrisation.benchmark.service.OperationTitrisationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
//@CrossOrigin(origins = "*")
@CrossOrigin(origins = "http://localhost:3000")
public class OperationTitrisationController {

    private final OperationTitrisationService service;

    public OperationTitrisationController(OperationTitrisationService service) {
        this.service = service;
    }

    @GetMapping("/operations")
    public List<OperationTitrisation> getAll() {
        return service.getAll();
    }

    @PostMapping("/operations")
    public OperationTitrisation create(@RequestBody OperationTitrisationDTO dto) {
        return service.save(dto);
    }

    @GetMapping("/country")
    public List<OperationTitrisation> byCountry(@RequestParam String pays) {
        return service.byCountry(pays);
    }

    @GetMapping("/benchmark/countries")
    public List<BenchmarkDTO> countries() {
        return service.operationsByCountry();
    }

    @GetMapping("/benchmark/types")
    public List<BenchmarkDTO> types() {
        return service.operationsByType();
    }

    @GetMapping("/benchmark/sectors")
    public List<BenchmarkDTO> sectors() {
        return service.operationsBySector();
    }



}