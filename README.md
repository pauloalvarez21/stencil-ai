# 🤖 Stencil AI

API REST construida con Spring Boot 4 que integra con modelos de IA a través de OpenRouter (compatible con cualquier API tipo OpenAI).

---

## 📋 Requisitos

- **Java 25+**
- **Maven 3.9+** (o usar el wrapper `./mvnw`)
- **Cuenta en [OpenRouter](https://openrouter.ai/)** con una API Key

---

## 🚀 Instalación

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/stencil-ai.git
cd stencil-ai
```

### 2. Configurar variables de entorno

Crea un archivo `.env` en la raíz del proyecto:

```env
OPENAI_API_KEY=tu-api-key-aqui
OPENAI_BASE_URL=https://openrouter.ai/api/v1
OPENAI_MODEL=anthropic/claude-3.5-sonnet
```

> ⚠️ **Nunca subas el archivo `.env` a repositorios públicos.** Ya está incluido en `.gitignore`.

### 3. Ejecutar la aplicación

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

La app estará disponible en: **http://localhost:8080**

---

## 📡 Endpoints

| Método | Ruta | Descripción | Ejemplo |
|--------|------|-------------|---------|
| `GET` | `/api/health` | Verificar estado del servicio | [localhost:8080/api/health](http://localhost:8080/api/health) |
| `GET` | `/api/preguntar?pregunta=...` | Enviar pregunta via query param | [localhost:8080/api/preguntar?pregunta=hola](http://localhost:8080/api/preguntar?pregunta=hola) |
| `POST` | `/api/preguntar` | Enviar pregunta via JSON body | Ver ejemplo abajo |

### Ejemplo POST

```bash
curl -X POST http://localhost:8080/api/preguntar \
  -H "Content-Type: application/json" \
  -d '{"pregunta": "¿Qué es Spring Boot?"}'
```

### Respuesta exitosa

```json
{
    "id": "chatcmpl-abc123",
    "model": "qwen/qwen3.8-max-free",
    "choices": [
        {
            "index": 0,
            "message": {
                "role": "assistant",
                "content": "Spring Boot es un framework..."
            }
        }
    ],
    "usage": {
        "prompt_tokens": 54,
        "completion_tokens": 51,
        "total_tokens": 105
    }
}
```

### Respuesta de error

```json
{
    "timestamp": "2026-08-22T15:40:47.1794562",
    "status": 400,
    "error": "Falta un parámetro requerido",
    "detail": "El parámetro 'pregunta' es obligatorio"
}
```

---

## 🏗️ Estructura del proyecto

```
src/main/java/com/gaelectronica/stencil_ai/
├── StencilAiApplication.java          # Punto de entrada
├── config/
│   ├── OpenRouterConfig.java          # Bean RestClient
│   └── OpenRouterProperties.java      # Propiedades tipadas
├── controller/
│   ├── AiController.java              # Endpoints de IA
│   └── HealthController.java          # Endpoint de salud
├── dto/
│   ├── AiRequest.java                 # Request body
│   ├── AiResponse.java                # Response tipado
│   └── ErrorResponse.java             # Respuesta de error
├── exception/
│   └── GlobalExceptionHandler.java    # Manejo global de errores
└── service/
    └── AiService.java                 # Lógica de negocio
```

### Capas

| Capa | Responsabilidad |
|------|-----------------|
| **Config** | Bean `RestClient` + propiedades de OpenRouter |
| **Controller** | Endpoints REST, solo recibe y delega |
| **Service** | Lógica para llamar a la API de IA |
| **DTO** | Contratos de request/response tipados |
| **Exception** | Manejo centralizado de errores |

---

## ⚙️ Configuración

### Variables de entorno

| Variable | Descripción | Ejemplo |
|----------|-------------|---------|
| `OPENAI_API_KEY` | API key de OpenRouter | `sk-or-v1-abc...` |
| `OPENAI_BASE_URL` | URL base de la API | `https://openrouter.ai/api/v1` |
| `OPENAI_MODEL` | Modelo a utilizar | `anthropic/claude-3.5-sonnet` |

### application.yaml

```yaml
spring:
  application:
    name: stencil-ai

logging:
  level:
    com.gaelectronica.stencil_ai: DEBUG

openrouter:
  api-key: ${OPENAI_API_KEY}
  base-url: ${OPENAI_BASE_URL}
  model: ${OPENAI_MODEL}
```

---

## 🛠️ Desarrollo

### Compilar

```bash
./mvnw compile
```

### Ejecutar tests

```bash
./mvnw test
```

### Empaquetar

```bash
./mvnw package
```

### Ejecutar el JAR

```bash
java -jar target/stencil-ai-0.0.1-SNAPSHOT.jar
```

---

## 📝 Logs

Para ver logs de debug (requests/responses):

```yaml
logging:
  level:
    com.gaelectronica.stencil_ai: DEBUG
```

Ejemplo de salida:

```
INFO  - AiService inicializado con modelo: qwen3.8-max-pd
DEBUG - Enviando pregunta: hola
DEBUG - Request body: {"model":"qwen3.8-max-pd","messages":[...]}
DEBUG - Response recibida - modelo: qwen3.8-max-pd, tokens: 105
```

---

## 🤝 Contribuir

1. Forkear el repositorio
2. Crear una rama para tu feature (`git checkout -b feature/nueva-funcionalidad`)
3. Hacer commit de tus cambios (`git commit -m 'Agregar nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Abrir un Pull Request

---

## 📄 Licencia

Este proyecto está bajo la licencia MIT. Ver el archivo [LICENSE](LICENSE) para más detalles.

---

## 👨‍💻 Autor

**Gaelectronica** - [GitHub](https://github.com/gaelectronica)

---

> ⚡ Construido con Spring Boot 4.1.1 + Java 25
