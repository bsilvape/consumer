package com.example.consumer.service;

import com.example.consumer.model.Paciente;
import com.example.consumer.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PacienteService {
    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Paciente salvar(Paciente p) {
        return repository.save(p);
    }
}
