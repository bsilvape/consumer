# CONSUMER — Spring Boot + Kafka + Oracle

## Pré-requisitos
- Docker e Docker Compose
- Portas 8080, 9092 e 1521 livres

## Subir tudo com Docker Compose
```bash
docker compose up -d --build
```

A aplicação estará em `http://localhost:8080` e o Kafka em `localhost:9092`.

## Criar o tópico (se necessário)
```bash
docker compose exec kafka kafka-topics --create --topic paciente.events \
  --bootstrap-server kafka:9092 --replication-factor 1 --partitions 1
```

## Publicar uma mensagem de teste
```bash
echo '{"codigo":1,"nome":"Maria","cpf":"12345678901","data_nascimento":"1990-01-01"}' | \
docker compose exec -T kafka kafka-console-producer --broker-list kafka:9092 --topic paciente.events
```

## Consultar via REST (opcional)
```bash
curl http://localhost:8080/api/pacientes
```

## Build local (sem Docker)
```bash
./gradlew clean bootRun \
  -Dspring-boot.run.jvmArguments='-Dkafka.bootstrap-servers=localhost:9092'
```

## Testes
```bash
./gradlew test
```
