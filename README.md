# 🚀 Product Ultra API

API REST escalável de catálogo de produtos construída com Spring Boot, demonstrando práticas modernas de arquitetura distribuída, cache, mensageria e observabilidade.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Redis](https://img.shields.io/badge/Redis-Alpine-red)
![RabbitMQ](https://img.shields.io/badge/RabbitMQ-3-orange)
![Docker](https://img.shields.io/badge/Docker-Compose-blue)

---

## 📋 Índice

- [Visão Geral](#-visão-geral)
- [Arquitetura](#-arquitetura)
- [Tecnologias](#-tecnologias)
- [Funcionalidades](#-funcionalidades)
- [Pré-requisitos](#-pré-requisitos)
- [Instalação e Execução](#-instalação-e-execução)
- [Endpoints da API](#-endpoints-da-api)
- [Monitoramento](#-monitoramento)
- [Testes de Carga](#-testes-de-carga)
- [Configuração](#-configuração)
- [Estrutura do Projeto](#-estrutura-do-projeto)

---

## 🎯 Visão Geral

O **Product Ultra** é uma API de gerenciamento de produtos projetada para demonstrar conceitos avançados de arquitetura de microsserviços, incluindo:

- **Cache Distribuído** com Redis para otimização de performance
- **Mensageria Assíncrona** com RabbitMQ para desacoplamento
- **Circuit Breaker** com Resilience4j para resiliência
- **Load Balancing** com Nginx para distribuição de carga
- **Observabilidade** com Prometheus + Grafana
- **Containerização** completa com Docker Compose

---

## 🏗️ Arquitetura

```
                    ┌─────────────┐
                    │   Cliente   │
                    └──────┬──────┘
                           │
                    ┌──────▼──────┐
                    │    Nginx    │
                    │Load Balancer│
                    └──────┬──────┘
                           │
          ┌────────────────┼────────────────┐
          │                │                │
    ┌─────▼─────┐   ┌─────▼─────┐   ┌─────▼─────┐
    │Instance 1 │   │Instance 2 │   │Instance 3 │
    │  :8080    │   │  :8080    │   │  :8080    │
    └─────┬─────┘   └─────┬─────┘   └─────┬─────┘
          │                │                │
          └────────────────┼────────────────┘
                           │
          ┌────────────────┼────────────────┐
          │                │                │
    ┌─────▼─────┐   ┌─────▼─────┐   ┌─────▼─────┐
    │   MySQL   │   │   Redis   │   │ RabbitMQ  │
    │  :3306    │   │   :6379   │   │  :5672    │
    └───────────┘   └───────────┘   └───────────┘
                           │
          ┌────────────────┼────────────────┐
          │                │                │
    ┌─────▼─────┐   ┌─────▼─────┐
    │Prometheus │   │  Grafana  │
    │  :9090    │   │  :3000    │
    └───────────┘   └───────────┘
```

### Fluxo de Dados

1. **Leitura (GET)**: Cliente → Nginx → Instância → Redis (cache) → MySQL (se miss)
2. **Escrita (POST/PUT)**: Cliente → Nginx → Instância → MySQL → RabbitMQ (notificação) → Cache Invalidation
3. **Monitoramento**: Instâncias → Prometheus → Grafana (visualização)

---

## 🛠️ Tecnologias

### Backend
- **Java 21** - Linguagem de programação
- **Spring Boot 3.x** - Framework principal
- **Spring Data JPA** - Persistência de dados
- **Spring AMQP** - Integração com RabbitMQ
- **Spring Cache** - Abstração de cache

### Infraestrutura
- **MySQL 8.0** - Banco de dados relacional
- **Redis Alpine** - Cache distribuído
- **RabbitMQ 3** - Message broker
- **Nginx** - Load balancer e reverse proxy
- **Docker + Docker Compose** - Containerização

### Resiliência e Observabilidade
- **Resilience4j** - Circuit breaker pattern
- **Prometheus** - Coleta de métricas
- **Grafana** - Visualização de métricas
- **Spring Actuator** - Endpoints de health/metrics

### Documentação e Testes
- **Swagger/OpenAPI 3** - Documentação da API
- **K6** - Testes de carga e performance
- **Lombok** - Redução de boilerplate

---

## ✨ Funcionalidades

### CRUD Completo de Produtos
- ✅ Criar produto
- ✅ Listar produtos (com paginação)
- ✅ Buscar produto por ID
- ✅ Atualizar produto
- ✅ Deletar produto

### Características Avançadas
- ✅ **Cache inteligente**: Cache em 2 níveis (item individual e página)
- ✅ **Invalidação automática**: Cache é limpo em operações de escrita
- ✅ **Circuit Breaker**: Fallback automático em caso de falha
- ✅ **Notificações assíncronas**: RabbitMQ notifica criação de produtos
- ✅ **Balanceamento de carga**: 3 instâncias com round-robin
- ✅ **Health checks**: Verificação de saúde de todos os serviços
- ✅ **Métricas em tempo real**: Prometheus + Grafana

---

## 📦 Pré-requisitos

- **Docker** >= 20.10
- **Docker Compose** >= 2.0
- **Java 21** (apenas para desenvolvimento local)
- **Maven** >= 3.9 (incluído via wrapper)
- **(Opcional) K6** para testes de carga

---

## 🚀 Instalação e Execução

### 1. Clone o repositório
```bash
git clone <seu-repositorio>
cd product-ultra
```

### 2. Inicie toda a infraestrutura
```bash
docker-compose up -d
```

Este comando iniciará:
- 3 instâncias da API (portas internas :8080)
- MySQL na porta 3306
- Redis na porta 6379
- RabbitMQ nas portas 5672 (AMQP) e 15672 (Management)
- Nginx na porta 80
- Prometheus na porta 9090
- Grafana na porta 3000

### 3. Aguarde os health checks
```bash
docker-compose ps
```

Aguarde até que todos os serviços estejam com status `healthy` ou `running`.

### 4. Acesse a aplicação

- **API**: http://localhost/api/products
- **Swagger UI**: http://localhost/swagger-ui.html
- **RabbitMQ Management**: http://localhost:15672 (guest/guest)
- **Prometheus**: http://localhost:9090
- **Grafana**: http://localhost:3000 (admin/admin)

---

## 📡 Endpoints da API

### Base URL
```
http://localhost/api/products
```

### 1. Criar Produto
```http
POST /api/products
Content-Type: application/json

{
  "name": "Notebook Dell",
  "description": "Notebook i7 16GB RAM",
  "price": 4500.00
}
```

**Resposta (200 OK)**:
```json
{
  "id": 1,
  "name": "Notebook Dell",
  "description": "Notebook i7 16GB RAM",
  "price": 4500.00
}
```

### 2. Listar Produtos (Paginado)
```http
GET /api/products?page=0&size=10
```

**Resposta (200 OK)**:
```json
{
  "content": [...],
  "pageable": {...},
  "totalElements": 50,
  "totalPages": 5
}
```

### 3. Buscar por ID
```http
GET /api/products/1
```

**Resposta (200 OK)**:
```json
{
  "id": 1,
  "name": "Notebook Dell",
  "description": "Notebook i7 16GB RAM",
  "price": 4500.00
}
```

**Headers de Resposta**:
```
X-Instance-Name: API-INSTANCIA-01
```

### 4. Atualizar Produto
```http
PUT /api/products/1
Content-Type: application/json

{
  "name": "Notebook Dell XPS",
  "description": "Notebook i7 32GB RAM",
  "price": 5500.00
}
```

### 5. Deletar Produto
```http
DELETE /api/products/1
```

**Resposta**: `204 No Content`

---

## 📊 Monitoramento

### Prometheus

Acesse http://localhost:9090 e execute queries como:

```promql
# Taxa de requisições por segundo
rate(http_server_requests_seconds_count[1m])

# Tempo de resposta P95
histogram_quantile(0.95, rate(http_server_requests_seconds_bucket[5m]))

# Status do Circuit Breaker
resilience4j_circuitbreaker_state{name="productService"}
```

### Grafana

1. Acesse http://localhost:3000
2. Login: `admin` / `admin`
3. Adicione Prometheus como Data Source:
    - URL: `http://prometheus:9090`
4. Importe dashboard pre-configurado (ID: 4701 - JVM Micrometer)

### Métricas Disponíveis

- **JVM**: Heap, threads, garbage collection
- **HTTP**: Request rate, response times, error rate
- **Circuit Breaker**: Estado, taxa de falha, chamadas permitidas
- **Cache**: Hit rate, miss rate, evictions
- **Database**: Conexões ativas, query time

---

## 🔥 Testes de Carga

### Com K6

```bash
k6 run load-test.js
```

**Cenário do Teste**:
- Ramp-up: 50 usuários em 5s
- Sustentação: 100 usuários por 20s
- Ramp-down: 0 usuários em 5s

**Métricas Esperadas**:
- ✅ Status 200: >99%
- ✅ Tempo de resposta: <200ms (com cache)
- ✅ Throughput: ~500 req/s

### Com cURL (Teste Manual)

```bash
# Criar produto
curl -X POST http://localhost/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Teste","description":"Desc","price":100}'

# Buscar produto (primeira vez - sem cache)
time curl http://localhost/api/products/1

# Buscar novamente (com cache - deve ser mais rápido)
time curl http://localhost/api/products/1
```

---

## ⚙️ Configuração

### Variáveis de Ambiente

As principais variáveis configuráveis estão no `docker-compose.yml`:

```yaml
environment:
  SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/catalog_db
  SPRING_DATASOURCE_USERNAME: root
  SPRING_DATASOURCE_PASSWORD: root
  SPRING_DATA_REDIS_HOST: redis
  SPRING_RABBITMQ_HOST: rabbitmq
  INSTANCE_NAME: "API-INSTANCIA-01"
```

### Cache (Redis)

Configuração em `RedisConfig.java`:
- **TTL**: 10 minutos
- **Serialização**: JSON (via Jackson)
- **Estratégia**: Cache-aside pattern

### Circuit Breaker (Resilience4j)

Configuração em `application.yml`:
```yaml
resilience4j:
  circuitbreaker:
    instances:
      productService:
        slidingWindowSize: 10           # Janela de 10 requisições
        failureRateThreshold: 50        # 50% de falha abre o circuito
        waitDurationInOpenState: 10000  # 10s aguardando antes de half-open
        permittedNumberOfCallsInHalfOpenState: 3
```

### Load Balancer (Nginx)

Estratégia: **Round-robin** (padrão)

Para mudar para Least Connections:
```nginx
upstream product_api {
    least_conn;
    server app-instance-1:8080;
    server app-instance-2:8080;
    server app-instance-3:8080;
}
```

---

## 📁 Estrutura do Projeto

```
product-ultra/
├── src/main/java/br/leetjourney/productultra/
│   ├── config/              # Configurações (Redis, RabbitMQ, OpenAPI)
│   │   ├── OpenApiConfig.java
│   │   ├── RabbitConfig.java
│   │   └── RedisConfig.java
│   ├── consumer/            # Consumidores RabbitMQ
│   │   └── ProductConsumer.java
│   ├── controller/          # REST Controllers
│   │   └── ProductController.java
│   ├── dto/                 # Data Transfer Objects
│   │   └── response/
│   │       ├── ProductResponseDTO.java
│   │       └── StandardError.java
│   ├── exception/           # Exception Handlers
│   │   └── GlobalExceptionHandler.java
│   ├── model/               # Entidades JPA
│   │   └── Product.java
│   ├── repo/                # Repositories
│   │   └── ProductRepository.java
│   └── service/             # Lógica de negócio
│       └── ProductService.java
├── src/main/resources/
│   └── application.yml      # Configurações Spring Boot
├── docker-compose.yml       # Orquestração de containers
├── Dockerfile               # Build da aplicação
├── nginx.conf               # Configuração do load balancer
├── prometheus.yml           # Configuração de scraping
├── load-test.js             # Script K6 de teste de carga
└── pom.xml                  # Dependências Maven
```

---

## 🔍 Troubleshooting

### Problema: Containers não iniciam

```bash
# Verificar logs
docker-compose logs -f

# Reconstruir imagens
docker-compose down -v
docker-compose build --no-cache
docker-compose up -d
```

### Problema: Cache não está funcionando

```bash
# Verificar logs do Redis
docker-compose logs redis

# Conectar ao Redis e verificar chaves
docker exec -it redis-container redis-cli
> KEYS *
> TTL products::1
```

### Problema: RabbitMQ não recebe mensagens

1. Acesse http://localhost:15672
2. Verifique se a fila `product-creation-queue` existe
3. Verifique os logs do container:
```bash
docker-compose logs rabbitmq
docker-compose logs app-instance-1
```

### Problema: Circuit Breaker sempre aberto

```bash
# Verificar métricas no Actuator
curl http://localhost/actuator/metrics/resilience4j.circuitbreaker.state

# Ajustar threshold no application.yml
failureRateThreshold: 80  # Aumentar tolerância
```

---

## 🤝 Contribuindo

1. Fork o projeto
2. Crie uma branch: `git checkout -b feature/nova-funcionalidade`
3. Commit suas mudanças: `git commit -m 'Adiciona nova funcionalidade'`
4. Push para a branch: `git push origin feature/nova-funcionalidade`
5. Abra um Pull Request

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.

---

## 👤 Autor

**Alexander Brasiliano**

- GitHub: (https://github.com/alexanderbs3)

---

## 🙏 Agradecimentos

- Spring Boot Team
- Resilience4j Contributors
- Docker Community
- K6 Load Testing Tool

---

**## 📚 Recursos Adicionais**

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Redis Best Practices](https://redis.io/topics/best-practices)
- [RabbitMQ Tutorials](https://www.rabbitmq.com/getstarted.html)
- [Resilience4j User Guide](https://resilience4j.readme.io/)
- [Prometheus Documentation](https://prometheus.io/docs/)
- [Grafana Tutorials](https://grafana.com/tutorials/)

---

**⭐ Se este projeto foi útil, considere dar uma estrela no GitHub!**# product-ultra
# product-ultra
