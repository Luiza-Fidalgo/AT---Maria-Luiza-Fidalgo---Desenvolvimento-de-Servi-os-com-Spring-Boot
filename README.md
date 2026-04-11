# Guilda Aventureiros API

API Spring Boot desenvolvida para atender as rubricas de criação com Spring Initializr, REST, persistência com JPA/Redis/MongoDB, testes, segurança e deploy.

## Execução rápida

1. Suba os serviços de apoio:

```bash
docker compose up -d postgres-db redis-cache mongodb
```

2. Rode a aplicação localmente:

```bash
mvn spring-boot:run
```

3. Ou gere e execute o JAR:

```bash
mvn clean package
java -jar target/api-0.0.1-SNAPSHOT.jar
```

## Credenciais padrão

- `admin / admin123`
- `operador / operador123`
- `leitor / leitor123`

## Endpoints principais

- `POST /organizacoes`
- `POST /usuarios`
- `GET|POST /operacoes-matematicas/{soma|subtracao|multiplicacao|divisao|potencia}`
- `GET|POST|PUT|PATCH|DELETE /aventureiros`
- `GET|POST|PUT|DELETE /missoes`
- `GET|POST /produtos`
- `GET /actuator/health`

## Documentação da entrega

O detalhamento completo das escolhas, rubricas atendidas, exemplos de chamadas, passos de build, segurança, testes e capturas solicitadas está em [RELATORIO.md](RELATORIO.md).
