# CloudArch Demo — Spring Boot no PaaS (Render.com)

Aplicação de demonstração para a cadeira de **Sistemas Distribuídos** — UAN.
Mostra o modelo **PaaS** em acção: fazemos deploy do código Java e o Render.com
gere o SO, o runtime Java, os patches de segurança e a escalabilidade.

## Funcionalidades

- API REST com Spring Boot (GET, POST, DELETE)
- Interface web com Thymeleaf
- Health check via Spring Actuator (usado pelo Render)
- Demonstração ao vivo dos endpoints REST

## Como fazer deploy no Render.com (gratuito)

### 1. Pré-requisitos
- Conta no [Render.com](https://render.com) (gratuita)
- Conta no [GitHub](https://github.com) (gratuita)
- Git instalado na tua máquina

### 2. Publicar no GitHub
```bash
git init
git add .
git commit -m "Primeiro deploy — CloudArch Demo"
git branch -M main
git remote add origin https://github.com/SEU_UTILIZADOR/cloudarch-demo.git
git push -u origin main
```

### 3. Deploy no Render
1. Vai a https://render.com → **New → Web Service**
2. Liga a tua conta GitHub e seleciona o repositório `cloudarch-demo`
3. Preenche os campos:
   - **Name**: cloudarch-demo
   - **Runtime**: Java
   - **Build Command**: `mvn clean package -DskipTests`
   - **Start Command**: `java -jar target/cloudarch-demo.jar`
4. Clica **Create Web Service**
5. Aguarda o build (≈ 3 minutos)
6. A tua app fica disponível em `https://cloudarch-demo.onrender.com`

## Estrutura do Projecto
```
cloudarch-demo/
├── pom.xml                         # Dependências Maven
├── src/main/java/ao/unagostinho/cloudarch/
│   ├── CloudArchApplication.java   # Ponto de entrada
│   ├── model/Produto.java          # Entidade
│   ├── service/ProdutoService.java # Lógica de negócio
│   └── controller/
│       ├── ProdutoApiController.java  # Endpoints REST /api/produtos
│       └── PaginaController.java      # Página web /
├── src/main/resources/
│   ├── application.properties      # Config (porta, actuator)
│   └── templates/index.html        # Interface web (Thymeleaf)
└── README.md
```

## Endpoints da API

| Método | URL | Descrição |
|--------|-----|-----------|
| GET | `/api/produtos` | Lista todos os produtos |
| GET | `/api/produtos/{id}` | Busca por ID |
| POST | `/api/produtos` | Cria novo produto |
| DELETE | `/api/produtos/{id}` | Elimina produto |
| GET | `/api/produtos/estatisticas` | Info do PaaS + stats |
| GET | `/actuator/health` | Health check (Render) |

## Correr localmente

```bash
mvn spring-boot:run
# Abre http://localhost:8080
```
