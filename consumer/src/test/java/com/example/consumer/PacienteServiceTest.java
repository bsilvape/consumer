package com.example.consumer;

import com.example.consumer.model.Paciente;
import com.example.consumer.repository.PacienteRepository;
import com.example.consumer.service.PacienteService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.time.LocalDate;
import static org.assertj.core.api.Assertions.assertThat;

public class PacienteServiceTest {
    @Test
    void deveSalvarPaciente() {
        PacienteRepository repo = Mockito.mock(PacienteRepository.class);
        PacienteService service = new PacienteService(repo);

        Paciente p = Paciente.builder()
                .codigo(1L)
                .nome("Teste")
                .cpf("12345678901")
                .dataNascimento(LocalDate.parse("2000-01-01"))
                .build();

        Mockito.when(repo.save(Mockito.any(Paciente.class))).thenReturn(p);
        Paciente salvo = service.salvar(p);
        assertThat(salvo.getCodigo()).isEqualTo(1L);
    }
}
