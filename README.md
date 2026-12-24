# EAD Lab 12: Spring AI with Ollama

A Spring Boot application for learning how to connect Java to a local AI model through Spring AI and Ollama.

## Current status

Stage 1: project skeleton. There is no web server, AI integration or REST endpoint yet.

## Technologies

| Tool | Version |
|---|---|
| Java | 25 |
| Spring Boot | 4.2.0 |
| Maven (through Maven Wrapper) | 3.9.16 |

## Prerequisites

- JDK 25, with `JAVA_HOME` pointing to it
- Internet access for the first build, to download Maven and dependencies

## Project structure

```text
src/main/java/com/bontu/springai/   Application entry point
src/main/resources/                 Configuration
src/test/java/com/bontu/springai/   Tests
```

## Build and test

In Windows PowerShell, from the repository root:

```powershell
.\mvnw.cmd clean test
```

## Planned

1. Ollama installation and model setup
2. Spring AI `ChatClient` service
3. REST endpoint and API testing
