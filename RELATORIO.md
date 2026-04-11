# Relatorio do Projeto

## 1. Criação da aplicação com Spring Boot Initializr

### Ferramenta de build escolhida

O projeto foi construído com **Maven**. A escolha foi feita porque:

- o Maven integra muito bem com o ecossistema Spring Boot por meio do `spring-boot-starter-parent`;
- o gerenciamento de dependências fica centralizado e previsível;
- a estrutura de projeto é padronizada e amplamente aceita em disciplinas acadêmicas;
- os comandos de build, teste e empacotamento ficam simples: `mvn test`, `mvn clean package` e `mvn spring-boot:run`.

### Inicialização via Spring Initializr Web

O projeto pode ser iniciado pela interface web em:

- `https://start.spring.io`

Configuração sugerida:

- Project: `Maven`
- Language: `Java`
- Spring Boot: `3.2.x`
- Group: `com.guilda`
- Artifact: `api`
- Java: `17`

Dependências selecionadas:

- Spring Web
- Spring Data JPA
- Validation
- Spring Security
- Spring Boot Actuator
- Spring Data Redis
- Spring Data MongoDB
- PostgreSQL Driver
- Lombok
- Spring Boot Test

### Inicialização via Spring Boot CLI

Exemplo de criação por linha de comando:

```bash
spring init \
  --build=maven \
  --java-version=17 \
  --boot-version=3.2.0 \
  --dependencies=web,data-jpa,validation,security,actuator,data-redis,data-mongodb,postgresql,lombok \
  --groupId=com.guilda \
  --artifactId=api \
  guilda-aventureiros-api
```

### Quando usar cada método

- A interface web do Spring Initializr é preferível quando o objetivo é montar o projeto com apoio visual e reduzir erros de configuração inicial.
- A Spring Boot CLI é preferível quando se deseja produtividade em terminal, repetibilidade e geração rápida em diferentes máquinas ou laboratórios.

### Gerenciamento de dependências

O gerenciamento de dependências foi feito com:

- `spring-boot-starter-parent` no `pom.xml`;
- starters oficiais do Spring Boot;
- separação entre dependências de produção, runtime e teste;
- controle de versão centralizado pelo BOM do Spring Boot.

Benefícios no ciclo de vida do projeto:

- menos conflito de versões;
- atualização mais simples;
- maior compatibilidade entre módulos;
- build reprodutível em desenvolvimento, teste e deploy.

### Autoconfiguração do Spring Boot

A autoconfiguração foi utilizada para reduzir código repetitivo por meio de:

- `@SpringBootApplication` em `ApiApplication`;
- configuração automática de Spring MVC, Jackson, JPA, MongoDB, Redis, Security e Actuator;
- criação automática de beans padrão a partir das dependências do `pom.xml`;
- leitura de configuração externa com `application.properties`.

### Configuração da IDE

Configuração recomendada na IDE:

- abrir a pasta `guilda-aventureiros-api`;
- apontar o JDK 17;
- habilitar suporte a Maven;
- atualizar dependências do projeto;
- usar o painel Maven para executar `test`, `package` e `spring-boot:run`.

Capturas sugeridas:

- `docs/capturas/01-ide-projeto.png`
- `docs/capturas/02-pom-e-dependencias.png`

## 2. Desenvolvimento de APIs RESTful

### Organização do código

O código foi organizado nas camadas:

- `controller`: exposição das rotas REST;
- `service`: regras de negócio e reutilização de lógica;
- `repository`: persistência com `JpaRepository`, `JpaSpecificationExecutor` e `MongoRepository`;
- `dto`: contratos de entrada e saída;
- `exception`: tratamento padronizado de erros;
- `config`: segurança e health checks.

### Cinco serviços REST de operações matemáticas com `@RequestMapping`

Foram implementados cinco serviços matemáticos em `OperacaoMatematicaController`:

- `soma`
- `subtracao`
- `multiplicacao`
- `divisao`
- `potencia`

Cada operação possui suporte a:

- `GET /operacoes-matematicas/{operacao}?valor1=10&valor2=2`
- `POST /operacoes-matematicas/{operacao}`

Exemplo de chamada:

```bash
curl -u operador:operador123 "http://localhost:8080/operacoes-matematicas/soma?valor1=10&valor2=5"
```

Resposta esperada:

```json
{
  "operacao": "soma",
  "valor1": 10,
  "valor2": 5,
  "resultado": 15
}
```

### Operações do domínio

Também foram implementadas rotas de domínio:

- cadastro e listagem de organizações;
- cadastro e listagem de usuários;
- cadastro, consulta, atualização, recrutamento, vínculo de companheiro e encerramento de aventureiros;
- cadastro, consulta, atualização e gerenciamento de participações em missões;
- cadastro e busca de produtos com MongoDB;
- relatórios táticos e métricas.

### Integridade e diferenciação de cenários

O projeto diferencia:

- sucesso: `200`, `201` e `204`;
- recurso inexistente: `404`;
- dados inválidos: `400`;
- violação de integridade ou conflito: `409`;
- regra de negócio inválida: `422`.

Isso foi implementado com:

- validação Bean Validation nos DTOs;
- `GlobalExceptionHandler`;
- exceções próprias como `ResourceNotFoundException`, `ConflictException` e `BusinessRuleException`.

Exemplo de regra de integridade:

- não é possível encerrar o vínculo de um aventureiro se ele estiver em missão com status `EM_ANDAMENTO`;
- não é possível adicionar o mesmo aventureiro duas vezes à mesma missão;
- missão concluída ou cancelada não permite alteração de participações.

### Exemplos de chamadas do domínio

Criar organização:

```bash
curl -u operador:operador123 -X POST http://localhost:8080/organizacoes \
  -H "Content-Type: application/json" \
  -d "{\"nome\":\"Guilda Central\",\"ativo\":true}"
```

Criar usuário:

```bash
curl -u operador:operador123 -X POST http://localhost:8080/usuarios \
  -H "Content-Type: application/json" \
  -d "{\"nome\":\"Maria\",\"email\":\"maria@guilda.dev\",\"organizacaoId\":1}"
```

Criar aventureiro:

```bash
curl -u operador:operador123 -X POST http://localhost:8080/aventureiros \
  -H "Content-Type: application/json" \
  -d "{\"nome\":\"Luna\",\"classe\":\"MAGO\",\"nivel\":12,\"organizacaoId\":1,\"usuarioResponsavelId\":1}"
```

Criar missão:

```bash
curl -u operador:operador123 -X POST http://localhost:8080/missoes \
  -H "Content-Type: application/json" \
  -d "{\"titulo\":\"Resgate no Vale\",\"nivelPerigo\":\"ALTO\",\"status\":\"PLANEJADA\",\"organizacaoId\":1}"
```

Adicionar participação:

```bash
curl -u operador:operador123 -X POST http://localhost:8080/missoes/1/participacoes \
  -H "Content-Type: application/json" \
  -d "{\"aventureiroId\":1,\"papel\":\"Lider\",\"recompensaOuro\":150.0,\"destaque\":true}"
```

Buscar produtos por faixa de preço:

```bash
curl -u leitor:leitor123 "http://localhost:8080/produtos/busca/faixa-preco?min=10&max=100"
```

### Relatório e capturas

Para atender a rubrica de apresentação, incluir no envio:

- captura da IDE com o projeto aberto;
- captura do `pom.xml` com dependências;
- captura da aplicação executando;
- captura do Actuator em `/actuator/health`;
- captura dos testes executando com sucesso;
- captura do `docker compose up`.

Arquivos sugeridos:

- `docs/capturas/01-ide-projeto.png`
- `docs/capturas/02-pom-e-dependencias.png`
- `docs/capturas/03-app-executando.png`
- `docs/capturas/04-actuator-health.png`
- `docs/capturas/05-testes.png`
- `docs/capturas/06-docker-compose.png`

## 3. Persistência com JPA, Redis e MongoDB

### JPA

Persistência relacional implementada com:

- entidades JPA para `Organizacao`, `Usuario`, `Aventureiro`, `Companheiro`, `Missao` e `ParticipacaoMissao`;
- repositórios baseados em `JpaRepository`;
- uso de `JpaSpecificationExecutor` para filtros dinâmicos;
- consultas derivadas e consultas customizadas para ranking e métricas.

### Redis

O Redis foi utilizado por meio de um serviço baseado em template:

- `RankingCacheService` usa `StringRedisTemplate`;
- o ranking tático de aventureiros é serializado em cache por 10 minutos;
- ao alterar participações, o cache é invalidado.

### MongoDB

O MongoDB foi utilizado como banco orientado a documentos para o catálogo de produtos:

- documento `ProdutoDocumento`;
- repositório `ProdutoMongoRepository`;
- buscas por nome, múltiplos campos, faixa de preço e busca avançada.

### Configuração dinâmica e diagnóstico

A aplicação foi preparada para configuração dinâmica via variáveis de ambiente:

- `SPRING_DATASOURCE_URL`
- `SPRING_DATA_REDIS_HOST`
- `SPRING_DATA_MONGODB_URI`
- `APP_SECURITY_ADMIN_USERNAME`

O diagnóstico pode ser consultado via Actuator:

- `/actuator/env`
- `/actuator/configprops`
- `/actuator/conditions`

O relatório de autoconfiguração também pode ser observado rodando a aplicação com:

```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--debug
```

## 4. Testes em Spring Boot

### Estrutura de testes

Foram implementados testes em diferentes níveis da pirâmide:

- integração com `@SpringBootTest`: `ApiIntegrationTest`;
- slice web com `@WebMvcTest`: `AventureiroControllerWebMvcTest`;
- slice de persistência com `@DataJpaTest`: `AventureiroRepositoryDataJpaTest`.

### Execução

```bash
mvn test
```

Os testes validam:

- carregamento do contexto completo;
- autenticação e resposta do endpoint REST;
- funcionamento de health check;
- comportamento do controller isolado;
- consulta JPA filtrada por status, classe e nível.

## 5. Segurança com Spring Security

Foram aplicadas medidas de segurança com:

- dependência `spring-boot-starter-security`;
- `SecurityConfig` com `SecurityFilterChain`;
- autenticação HTTP Basic;
- autorização por perfil:
  - `LEITOR`: leitura;
  - `OPERADOR`: leitura e gravação;
  - `ADMIN`: leitura, gravação e remoção.

Customizações da autoconfiguração:

- desativação de CSRF para API stateless;
- sessão `STATELESS`;
- regras explícitas por método HTTP e rota;
- exposição pública apenas para `/actuator/health` e `/actuator/info`.

## 6. Build e deploy

### Build do projeto

```bash
mvn clean package
```

O empacotamento gera o artefato:

- `target/api-0.0.1-SNAPSHOT.jar`

### Execução autônoma do JAR

```bash
java -jar target/api-0.0.1-SNAPSHOT.jar
```

### Health checks

Foi incluído o Spring Boot Actuator com:

- `/actuator/health`
- `GuildaHealthIndicator`

### Docker

Foram criados:

- `Dockerfile`
- `docker-compose.yml`

Execução completa em contêiner:

```bash
docker compose up --build
```

Serviços previstos:

- PostgreSQL
- Redis
- MongoDB
- aplicação Spring Boot

## 7. Versionamento em Git

O projeto já está estruturado dentro de um repositório Git local. Para submissão remota, basta vincular o remoto e enviar:

```bash
git remote add origin <url-do-repositorio>
git add .
git commit -m "Entrega Spring Boot com JPA Redis MongoDB testes seguranca e deploy"
git push -u origin main
```

## 8. Fechamento da rubrica

Itens efetivamente cobertos por código e configuração:

- criação do projeto com Maven e justificativa documentada;
- uso do Initializr web e Spring CLI documentados;
- autoconfiguração do Spring Boot aplicada e explicada;
- API REST com operações matemáticas e rotas de domínio;
- persistência com JPA, Redis e MongoDB;
- filtros dinâmicos e repositórios Spring Data;
- testes automatizados em múltiplas camadas;
- Spring Security com autenticação e autorização;
- Actuator, health checks, empacotamento JAR e Docker.

Pendência manual do envio acadêmico:

- adicionar as capturas de tela reais na pasta `docs/capturas/` para compor a versão final do relatório submetido.
