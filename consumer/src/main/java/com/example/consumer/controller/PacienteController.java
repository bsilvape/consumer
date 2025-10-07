package com.example.consumer.controller;

import com.example.consumer.model.Paciente;
import com.example.consumer.repository.PacienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    private final PacienteRepository repo;

    public PacienteController(PacienteRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Paciente> list() { return repo.findAll(); }

    @GetMapping("/{codigo}")
    public ResponseEntity<Paciente> get(@PathVariable Long codigo) {
        return repo.findById(codigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Paciente> create(@RequestBody Paciente p) {
        return ResponseEntity.ok(repo.save(p));
    }
}
