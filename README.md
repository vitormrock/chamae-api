# Chamaê API

**SaaS B2B Multi-Tenant de agendamento, escudo anti-falta e atendimento via WhatsApp para negócios com hora marcada.**

[![Documentação Oficial](https://img.shields.io/badge/Documenta%C3%A7%C3%A3o_Oficial-Acessar_Site-10B981?style=for-the-badge&logo=materialformkdocs&logoColor=white)](https://vitormrock.github.io/chamae-api/)
[![Java 21](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://www.docker.com/)

---

## Documentação Interativa & Diário de Engenharia

Em vez de concentrar tudo em um README gigante, toda a história do projeto, as decisões técnicas e a arquitetura estão publicadas em um site dedicado (construído com **Docs-as-Code** via MkDocs Material + GitHub Actions):

### 👉 [Acesse o site oficial da documentação: vitormrock.github.io/chamae-api](https://vitormrock.github.io/chamae-api/)

Lá você encontra:
* **A Ideia & o Diário de Decisões:** por que o Chamaê nasceu, o que foi pensado por mim, o que veio de pesquisa/IA e os *trade-offs* de cada escolha técnica.
* **Diagrama BPMN 2.0 Interativo:** fluxograma clicável com zoom e filtro por fase mostrando o sistema ponta a ponta.
* **Arquitetura & Contratos de API:** fluxo das camadas (`Controller` → `Service` → `Repository` → `PostgreSQL`), validação *fail-fast* e cenários validados (`200`, `409` e `400`).
* **Guias Práticos (Runbook):** passo a passo de Docker, PostgreSQL, diagnóstico de erros e fluxo Git/GitHub.

---

## Resumo da Stack

| Camada | Tecnologia |
| :--- | :--- |
| **Back-end** | Java 21, Spring Boot, Spring Data JPA, Bean Validation |
| **Banco de Dados** | PostgreSQL 16 (containerizado via Docker) |
| **Qualidade & Erros** | `@RestControllerAdvice` (`GlobalExceptionHandler`), DTOs e Enums |
| **Documentação** | MkDocs Material + GitHub Pages (deploy automático via GitHub Actions) |

---

## Rodando Localmente

Quer subir o banco e testar o `POST /api/tenants` na sua máquina? O passo a passo completo está no [Runbook de Docker & Diagnóstico](https://vitormrock.github.io/chamae-api/03-docker-postgres-diagnostico/).

---

Desenvolvido por **Vitor Moreira** ([@vitormrock](https://github.com/vitormrock)) — *buscando conhecimento e construindo software de verdade.*