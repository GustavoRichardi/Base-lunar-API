# Lunar Base Resource Management API

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-green?style=flat-square&logo=spring-boot)](https://spring.io/projects/spring-boot)
[![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=java)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.8%2B-blue?style=flat-square&logo=apache-maven)](https://maven.apache.org/)
[![H2 Database](https://img.shields.io/badge/H2%20Database-2.2-blue?style=flat-square)](https://h2database.com/)
[![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)](LICENSE)

---

##  Sobre o Projeto

**Lunar Base Resource Management API** é uma API RESTful de alta disponibilidade para monitoramento e controle de recursos em uma base lunar. O sistema gerencia criticamente cinco categorias de recursos essenciais para manter operações seguras e eficientes em ambiente extraterrestre.

###  Objetivo

Fornecer uma plataforma integrada para:
- Monitoramento em tempo real de **Sensores** distribuídos na base
- Gestão de **Reservatórios** de água, oxigênio e combustível
- Análise de **Consumo de Energia** com previsão de autonomia
- Controle de **Climatização** (temperatura, umidade, CO₂) para suporte de vida
- Sistema de **Alertas Operacionais** com priorização por severidade

###  Contexto Operacional

A base lunar enfrenta desafios únicos:
- **Comunicação de latência alta** com Terra (1,3 segundos)
- **Recursos limitados** com impossibilidade de reabastecimento rápido
- **Ambiente hostil** (vácuo, radiação, temperaturas extremas)
- **Equipes reduzidas** com múltiplas responsabilidades

Por isso, a API foi projetada com **redundância**, **persistência de dados** e **alertas automáticas** para cenários críticos.

---

## Tecnologias Utilizadas

### Backend
| Tecnologia | Versão | Propósito |
|------------|--------|----------|
| **Java** | 17 | Linguagem principal |
| **Spring Boot** | 3.2.0 | Framework web |
| **Spring Data JPA** | - | ORM e persistência |
| **Spring Validation** | - | Validação de dados |
| **Lombok** | 1.18.30 | Redução de boilerplate |
| **H2 Database** | 2.2.224 | Banco de dados embedded + persistente |
| **Maven** | 3.8+ | Gerenciamento de dependências |
| **SLF4J + Logback** | - | Logging estruturado |

### Arquitetura

┌─────────────────────────────────────────────────────────┐
│          Spring Boot REST API (porta 8080)              │
├─────────────────────────────────────────────────────────┤
│  Controller Layer                                       │
│  ├─ SensorController                                    │
│  ├─ ReservoirController                                 │
│  ├─ EnergyConsumptionController                         │
│  ├─ ClimatizationController                             │
│  └─ OperationalAlertController                          │
├─────────────────────────────────────────────────────────┤
│  Service Layer (Regras de negócio)                      │
│  ├─ SensorService                                       │
│  ├─ ReservoirService                                    │
│  ├─ EnergyConsumptionService                            │
│  ├─ ClimatizationService                                │
│  └─ OperationalAlertService                             │
├─────────────────────────────────────────────────────────┤
│  Repository Layer (JPA/SQL)                             │
│  └─ Acesso a dados com queries otimizadas               │
├─────────────────────────────────────────────────────────┤
│  H2 Database (Embedded + File Mode)                     │
│  └─ Persistência em: ./data/lunar_base.mv.db            │
└─────────────────────────────────────────────────────────┘

---

##  Como Rodar o Projeto

### Pré-requisitos

- **Java 17+** instalado
```bash
  java -version
```
- **Maven 3.8+** instalado
```bash
  mvn -version
```
- **Git** (para clonar o repositório)

### 1️⃣ Clonar o Repositório

```bash
git clone https://github.com/seu-usuario/lunar-resource-api.git
cd lunar-resource-api
```

### 2️⃣ Compilar o Projeto

```bash
mvn clean install
```

**Tempo esperado:** ~30 segundos (primeira execução pode ser mais lenta)

### 3️⃣ Executar a Aplicação

#### Opção A: Via Maven
```bash
mvn spring-boot:run
```

#### Opção B: Via JAR
```bash
mvn clean package
java -jar target/lunar-resource-api-1.0.0.jar
```

**Você verá:**
Started LunarResourceApiApplication in 3.245 seconds

 **API está acessível em:** `http://localhost:8080/api/v1`

### 4 Acessar o H2 Console (Development Only)

O H2 Console permite visualizar e gerenciar dados diretamente no browser.

1. **Abra o browser** e acesse:
http://localhost:8080/api/v1/h2-console

2. **Configure a conexão:**
   - **JDBC URL:** `jdbc:h2:file:./data/lunar_base`
   - **User Name:** `sa`
   - **Password:** (deixe em branco)

3. **Clique em "Connect"**

4. **Você verá as tabelas:**

SENSORS
RESERVOIRS
ENERGY_CONSUMPTION
CLIMATIZATION
OPERATIONAL_ALERTS


### 5️ Verificar Saúde da Aplicação

```bash
curl http://localhost:8080/api/v1/sensors
```

Deve retornar:
```json
[]
```

(Lista vazia inicialmente, sem erro)

###  Configurações Importantes

**Arquivo:** `src/main/resources/application.properties`

```properties
# Banco de dados persistente em file mode
spring.datasource.url=jdbc:h2:file:./data/lunar_base

# H2 Console acessível (desabilitar em produção)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Logs detalhados para debug
logging.level.com.lunarbase=DEBUG
```

---

##  Endpoints Disponíveis

###  Sensores (`/api/v1/sensors`)

| Método | Endpoint | Descrição | Status |
|--------|----------|-----------|--------|
| **POST** | `/sensors` | Criar novo sensor | 201 Created |
| **GET** | `/sensors` | Listar todos os sensores | 200 OK |
| **GET** | `/sensors/{id}` | Buscar sensor por UUID | 200 OK \| 404 |
| **GET** | `/sensors/code/{code}` | Buscar sensor por código | 200 OK \| 404 |
| **PUT** | `/sensors/{id}` | Atualizar sensor | 200 OK \| 404 |
| **DELETE** | `/sensors/{id}` | Deletar sensor | 204 No Content \| 404 |
| **GET** | `/sensors/offline?minutes=10` | Sensores sem leitura recente | 200 OK |
| **GET** | `/sensors/battery/low?threshold=15` | Sensores com bateria baixa | 200 OK |
| **GET** | `/sensors/anomalies?type=TEMPERATURE&maxThreshold=50` | Leituras anômalas | 200 OK |
| **GET** | `/sensors/status/{status}` | Filtrar por status | 200 OK |
| **GET** | `/sensors/location/{location}` | Sensores por localização | 200 OK |

---

### 🟦 Reservatórios (`/api/v1/reservoirs`)

| Método | Endpoint | Descrição | Status |
|--------|----------|-----------|--------|
| **POST** | `/reservoirs` | Criar novo reservatório | 201 Created |
| **GET** | `/reservoirs` | Listar todos | 200 OK |
| **GET** | `/reservoirs/{id}` | Buscar por ID | 200 OK \| 404 |
| **GET** | `/reservoirs/code/{code}` | Buscar por código | 200 OK \| 404 |
| **PUT** | `/reservoirs/{id}` | Atualizar | 200 OK \| 404 |
| **DELETE** | `/reservoirs/{id}` | Deletar | 204 No Content \| 404 |
| **GET** | `/reservoirs/critical-level` |  Nível crítico | 200 OK |
| **GET** | `/reservoirs/maintenance-due` | Manutenção vencida | 200 OK |
| **POST** | `/reservoirs/{id}/maintenance` | Registrar manutenção | 200 OK |
| **GET** | `/reservoirs/type/{type}` | Por tipo de recurso | 200 OK |
| **GET** | `/reservoirs/type/{type}/total` | Volume total | 200 OK |
| **GET** | `/reservoirs/status/{status}` | Por status | 200 OK |

---

###  Energia (`/api/v1/energy`)

| Método | Endpoint | Descrição | Status |
|--------|----------|-----------|--------|
| **POST** | `/energy` | Registrar consumo | 201 Created |
| **GET** | `/energy` | Listar registros | 200 OK |
| **GET** | `/energy/{id}` | Buscar por ID | 200 OK \| 404 |
| **PUT** | `/energy/{id}` | Atualizar | 200 OK \| 404 |
| **DELETE** | `/energy/{id}` | Deletar | 204 No Content \| 404 |
| **GET** | `/energy/critical?threshold=5.0` |  Consumo crítico | 200 OK |
| **GET** | `/energy/analysis/average?system=X&startTime=...&endTime=...` | Consumo médio | 200 OK |
| **GET** | `/energy/analysis/total?startTime=...&endTime=...` | Consumo total | 200 OK |
| **GET** | `/energy/forecast/autonomy?totalBatteryKwh=100&currentBatteryPercent=30` | Autonomia bateria | 200 OK |
| **GET** | `/energy/system/{systemName}` | Por sistema | 200 OK |
| **GET** | `/energy/priority/{priority}` | Por prioridade | 200 OK |

---

###  Climatização (`/api/v1/climate`)

| Método | Endpoint | Descrição | Status |
|--------|----------|-----------|--------|
| **POST** | `/climate` | Criar climatização | 201 Created |
| **GET** | `/climate` | Listar todas | 200 OK |
| **GET** | `/climate/{id}` | Buscar por ID | 200 OK \| 404 |
| **GET** | `/climate/zone/{code}` | Buscar por código zona | 200 OK \| 404 |
| **PUT** | `/climate/{id}` | Atualizar | 200 OK \| 404 |
| **DELETE** | `/climate/{id}` | Deletar | 204 No Content \| 404 |
| **GET** | `/climate/alerts/temperature?deviation=2.0` |  Descontrole temp | 200 OK |
| **GET** | `/climate/alerts/co2?threshold=1000` |  CO₂ elevado | 200 OK |
| **GET** | `/climate/alerts/humidity?threshold=80` | Umidade excessiva | 200 OK |
| **GET** | `/climate/alerts/emergency` |  Modo emergência | 200 OK |
| **GET** | `/climate/maintenance` | Filtros vencidos | 200 OK |
| **POST** | `/climate/{id}/filter` | Registrar troca filtro | 200 OK |
| **GET** | `/climate/status/{status}` | Por status | 200 OK |

---

###  Alertas Operacionais (`/api/v1/alerts`)

| Método | Endpoint | Descrição | Status |
|--------|----------|-----------|--------|
| **POST** | `/alerts` | Criar alerta | 201 Created |
| **GET** | `/alerts` | Listar todas | 200 OK |
| **GET** | `/alerts/{id}` | Buscar por ID | 200 OK \| 404 |
| **GET** | `/alerts/code/{code}` | Buscar por código | 200 OK \| 404 |
| **PUT** | `/alerts/{id}` | Atualizar | 200 OK \| 404 |
| **DELETE** | `/alerts/{id}` | Deletar | 204 No Content \| 404 |
| **GET** | `/alerts/open` |  Todas abertas | 200 OK |
| **GET** | `/alerts/critical` |  CRÍTICAS | 200 OK |
| **GET** | `/alerts/unacknowledged` | Não reconhecidas | 200 OK |
| **POST** | `/alerts/{id}/acknowledge?operatorName=X` | Reconhecer | 200 OK |
| **POST** | `/alerts/{id}/resolve?resolutionAction=X&resolvedBy=Y` | Resolver | 200 OK |
| **GET** | `/alerts/system/{systemName}?days=7` | Padrão falha | 200 OK |
| **GET** | `/alerts/zone/{zone}` | Por zona | 200 OK |
| **GET** | `/alerts/severity/{severity}` | Por severidade | 200 OK |

---

## 💻 Exemplos de Uso (cURL)

### Criar Sensor
```bash
curl -X POST http://localhost:8080/api/v1/sensors \
  -H "Content-Type: application/json" \
  -d '{
    "sensorCode": "TEMP_HABITAT_A_01",
    "sensorType": "TEMPERATURE",
    "location": "HABITAT_A",
    "minThreshold": 15.0,
    "maxThreshold": 28.0,
    "unit": "°C",
    "status": "ACTIVE"
  }'
```

### Buscar Sensores Offline
```bash
curl http://localhost:8080/api/v1/sensors/offline?minutes=10
```

### Criar Reservatório
```bash
curl -X POST http://localhost:8080/api/v1/reservoirs \
  -H "Content-Type: application/json" \
  -d '{
    "reservoirCode": "WATER_TANK_01",
    "resourceType": "WATER",
    "location": "CENTRAL",
    "totalCapacityLiters": 10000,
    "currentVolumeLiters": 8500,
    "criticalLevelLiters": 2000
  }'
```

### Registrar Consumo de Energia
```bash
curl -X POST http://localhost:8080/api/v1/energy \
  -H "Content-Type: application/json" \
  -d '{
    "systemName": "OXYGEN_GENERATION",
    "powerConsumptionKw": 3.5,
    "priority": "CRITICAL",
    "batteryLevelPercentage": 65.0
  }'
```

### Estimar Autonomia de Bateria
```bash
curl "http://localhost:8080/api/v1/energy/forecast/autonomy?totalBatteryKwh=100&currentBatteryPercent=30&lookbackHours=24"
```

### Criar Alerta Operacional
```bash
curl -X POST http://localhost:8080/api/v1/alerts \
  -H "Content-Type: application/json" \
  -d '{
    "alertCode": "ALERT_OXY_001",
    "severity": "CRITICAL",
    "alertType": "LOW_OXYGEN",
    "description": "Gerador de oxigênio em habitat A falhou. Nível de O2 caindo.",
    "affectedZone": "HABITAT_A",
    "affectedSystem": "OXYGEN_GENERATION"
  }'
```

---

##  Estrutura de Dados

### Enums Principais

**SensorStatus:**
- `ACTIVE` - Sensor operacional
- `INACTIVE` - Desativado
- `CALIBRATING` - Em calibração
- `MALFUNCTION` - Defeito
- `OFFLINE` - Sem comunicação

**ReservoirStatus:**
- `OPERATIONAL` - Funcionando
- `MAINTENANCE` - Em manutenção
- `CRITICAL` - Nível crítico
- `EMPTY` - Vazio
- `ISOLATED` - Isolado

**AlertSeverity:**
- `CRITICAL` - Risco imediato à missão 🔴
- `HIGH` - Ação urgente ⚠️
- `MEDIUM` - Atenção necessária 🟡
- `LOW` - Informativo 🟢

---

##  Segurança

 **Notas de Segurança:**

1. **H2 Console habilitado apenas em desenvolvimento**
   - Desabilitar em produção (`spring.h2.console.enabled=false`)

2. **CORS configurado para mobile**
   - Ajustar domínios permitidos conforme necessário

3. **Validação de entrada**
   - Todas as entidades usam `@Valid` nos Controllers

4. **Tratamento centralizado de exceções**
   - `GlobalExceptionHandler` padroniza respostas de erro

5. **Logging estruturado**
   - SLF4J registra operações críticas para auditoria

---

##  Monitoramento e Alertas

### Métricas Importantes

```bash
# Health check
curl http://localhost:8080/api/v1/sensors

# Total de sensores
curl http://localhost:8080/api/v1/sensors | jq 'length'

# Alertas críticas abertas
curl http://localhost:8080/api/v1/alerts/critical | jq 'length'
```

### Recomendações para Produção

-  Implementar Spring Actuator para métricas
-  Integrar com ferramentas de APM (DataDog, NewRelic)
-  Configurar logs centralizados (ELK Stack)
-  Implementar circuit breakers para serviços externos
-  Adicionar cache com Redis para queries frequentes

---

##  Troubleshooting

### Erro: "Porta 8080 já em uso"
```bash
# Mudar porta
java -Dserver.port=8081 -jar target/lunar-resource-api-1.0.0.jar

# Ou matar processo
lsof -ti:8080 | xargs kill -9
```

### Erro: "Cannot connect to H2 Console"
```bash
# Verificar se a URL está correta
http://localhost:8080/api/v1/h2-console

# Verificar logs da aplicação
# Procurar por "H2 Console available"
```

### Banco de dados não persiste
- Verificar se diretório `./data/` existe
- Verificar permissões de escrita: `chmod 755 ./data/`
- Checar caminho em `application.properties`

---

## Arquitetura e Decisões

### Padrão de Camadas
Controllers (REST)
↓
Services (Regras de Negócio)
↓
Repositories (Acesso a Dados)
↓
Entities (Modelos JPA)
↓
H2 Database (Persistência)

### Decisões Arquiteturais

| Decisão | Justificativa |
|---------|--------------|
| **H2 Embedded** | Não requer banco externo; persistente em file |
| **JPA/Hibernate** | ORM robusto com suporte a queries complexas |
| **@Transactional** | Gerenciamento automático de transações |
| **Constructor Injection** | Melhor testabilidade e imutabilidade |
| **Exception Handling Global** | Consistência nas respostas de erro |
| **Logging Estruturado** | Rastreabilidade para debugging |

---

##  Integrantes

| Nome Completo | RM |
|---------------|-----|
| [Gustavo Henrique Richardi] | RM: [563874] |
| [Gustavo Pereira]           | RM: [563280] |
| [Nicolas Antonio Alves]     | RM: [561692] |

---

##  Licença

Este projeto é licenciado sob a **MIT License** - veja o arquivo [LICENSE](LICENSE) para detalhes.

---

##  Suporte e Contato

Para dúvidas ou problemas:

1. **Verificar documentação** no código-fonte (comentários detalhados)
2. **Consultar H2 Console** para visualizar dados
3. **Checar logs** em `application-dev.log`
4. **Abrir issue** no GitHub

---

##  Próximos Passos (Roadmap)

- [ ] Implementar autenticação JWT
- [ ] Adicionar paginação nos endpoints GET
- [ ] Criar DTOs para separar modelos de API
- [ ] Implementar cache com Redis
- [ ] Adicionar testes unitários e integração
- [ ] Integração com App Mobile (Flutter/React Native)
- [ ] Deployment em nuvem (AWS/GCP/Azure)
- [ ] Monitoring com Prometheus/Grafana
- [ ] CI/CD pipeline (GitHub Actions)

---

<div align="center">

**Explorando o universo através da tecnologia **



[⬆ Voltar ao topo](#-lunar-base-resource-management-api)

</div>