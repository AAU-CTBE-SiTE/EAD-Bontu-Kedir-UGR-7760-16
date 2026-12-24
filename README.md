# EAD Lab 12: Spring AI with Ollama

## Overview

A REST API that sends a question to a language model running locally in Ollama and returns the answer as JSON. It uses no cloud AI service or API key.

## Lecturer's requirements

1. Run and test an Ollama model independently of Spring.
2. Create a Spring Boot project with the Spring AI Ollama starter.
3. Explain `ChatModel`, `OllamaChatModel`, `ChatClient` and auto-configuration.
4. Build a `ChatClient`-backed service using constructor injection.
5. Expose it through a REST endpoint and test it with Postman or curl.

## Learning objectives

- Run a local model with Ollama
- Integrate it with Spring Boot through Spring AI
- Understand `ChatModel`, `OllamaChatModel`, `ChatClient`, auto-configuration and dependency injection
- Expose and test a REST endpoint

## Technologies

| Tool | Version |
|---|---|
| Java | 25 |
| Spring Boot | 4.2.0 |
| Spring AI | 2.1.0 |
| Maven (through Maven Wrapper) | 3.9.16 |
| Ollama with `qwen2.5:0.5b` | Local install |

## Architecture and request flow

```text
Postman or curl
  -> AiController     HTTP, JSON and validation
  -> AiService        asks the question
  -> ChatClient       fluent Spring AI API
  -> OllamaChatModel  Ollama implementation of ChatModel
  -> Ollama server    http://localhost:11434
  -> local model
```

The answer travels back along the same path.

## How Spring AI integrates with Ollama

### ChatModel

Spring AI's common interface for chat models. It takes a prompt and returns a model response, whichever provider is behind it.

### OllamaChatModel

The `ChatModel` implementation for Ollama. It turns Spring AI prompts into HTTP requests to the Ollama server and turns the replies back into Spring AI responses.

### ChatClient

A fluent API built on top of a `ChatModel`. This project calls `prompt()`, `user(question)`, `call()` and `content()`.

### Spring Boot auto-configuration

Spring Boot creates objects (beans) based on the libraries and settings it finds. With the Ollama starter present, it reads `application.properties` and creates an `OllamaChatModel` and a `ChatClient.Builder`. Spring passes the builder to the `AiService` constructor, which is constructor injection.

## Project structure

```text
src/main/java/com/bontu/springai/
  SpringAiApplication.java
  controller/  AiController, ApiExceptionHandler
  service/     AiService, AiServiceException
  dto/         ChatRequest, ChatResponse
src/main/resources/application.properties
src/test/java/com/bontu/springai/
```

## Prerequisites

- JDK 25, with `JAVA_HOME` pointing to it
- Ollama
- Internet access to download dependencies and the model

## Ollama setup

Install Ollama from https://ollama.com/download, open a new terminal, then:

```powershell
ollama --version
ollama pull qwen2.5:0.5b
ollama run qwen2.5:0.5b "Say hello"
```

Check the download with `ollama list`. This very small model suits limited hardware, but its answers can be inaccurate.

The Windows app normally starts the server in the background. If it isn't running, use `ollama serve`.

## Configuration

| Environment variable | Default |
|---|---|
| `OLLAMA_BASE_URL` | `http://localhost:11434` |
| `OLLAMA_MODEL` | `qwen2.5:0.5b` |

## Run and test

```powershell
.\mvnw.cmd clean test
.\mvnw.cmd spring-boot:run
```

The automated tests use mocks, so they don't need Ollama.

## API

`POST http://localhost:8080/api/ai/chat` with header `Content-Type: application/json`.

In Postman, choose Body, raw, JSON:

```json
{
  "question": "What is dependency injection?"
}
```

Use the Postman desktop app, or Postman web with its Desktop Agent, to reach `localhost`. In PowerShell:

```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/ai/chat `
  -ContentType "application/json" `
  -Body '{"question":"What is dependency injection?"}'
```

With curl in PowerShell:

```powershell
'{"question":"What is Java?"}' | curl.exe -i -X POST http://localhost:8080/api/ai/chat `
  -H "Content-Type: application/json" --data-binary "@-"
```

Expected response shape (`200 OK`; the wording varies between runs):

```json
{
  "answer": "Dependency injection is ..."
}
```

| Status | Meaning |
|---|---|
| 200 | Answer returned |
| 400 | Blank or missing question, or invalid JSON |
| 503 | Ollama unreachable, model missing, or empty answer |

## Troubleshooting

| Problem | Fix |
|---|---|
| `ollama` not recognized | Finish installing, then restart the terminal or IntelliJ |
| 503 response | Check the application log and run `ollama list` |
| Port 8080 in use | Stop the other application, or set `$env:SERVER_PORT = "8081"` |
| `JAVA_HOME` not set | Point it to your JDK 25 folder |

## Practical Demonstration and Screenshots

To be completed after Ollama is installed.

### Ollama model running independently

_Screenshot pending._

### Ollama model list

_Screenshot pending._

### Spring Boot application starting

_Screenshot pending._

### Successful Postman request

_Screenshot pending._

### Successful response

_Screenshot pending._

## Development Notes and Issues Encountered

| Issue | Cause | Solution |
|---|---|---|
| | | |
