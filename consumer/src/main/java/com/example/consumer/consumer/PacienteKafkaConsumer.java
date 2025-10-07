package com.example.consumer.consumer;

import com.example.consumer.model.Paciente;
import com.example.consumer.service.PacienteService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class PacienteKafkaConsumer {

    private final ObjectMapper mapper = new ObjectMapper();
    private final PacienteService service;

    @Value("${kafka.topic.paciente}")
    private String topic;

    public PacienteKafkaConsumer(PacienteService service) {
        this.service = service;
    }

    @KafkaListener(topics = "#{'${kafka.topic.paciente}'}", containerFactory = "kafkaListenerContainerFactory")
    public void consume(@Payload String message) throws Exception {
        JsonNode node = mapper.readTree(message);
        Paciente p = Paciente.builder()
                .codigo(node.get("codigo").asLong())
                .nome(node.get("nome").asText())
                .cpf(node.get("cpf").asText())
                .dataNascimento(LocalDate.parse(node.get("data_nascimento").asText()))
                .build();
        service.salvar(p);
    }
}
