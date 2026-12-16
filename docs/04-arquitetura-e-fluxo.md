# Arquitetura & Fluxo (BPMN)

Desenhei o `chamae-api` em camadas com responsabilidades bem separadas para que cada classe faça apenas um trabalho — fácil de testar, dar manutenção e explicar em entrevistas técnicas.

---

## 1. Diagrama BPMN 2.0 Interativo (Chamaê V1)

Abaixo está o fluxo completo da arquitetura do Chamaê V1 — do onboarding do estabelecimento até o atendimento multiagente no WhatsApp e o Escudo Anti-Falta. Você pode **arrastar, dar zoom, filtrar por fase e clicar em qualquer bloco** para abrir a ficha técnica.

<div style="margin: 1rem 0;">
  <iframe
    src="../assets/chamae_bpmn_v1.html"
    title="Chamaê V1 — Diagrama BPMN 2.0 Interativo"
    style="width: 100%; height: 640px; border: 1px solid rgba(148, 163, 184, 0.35); border-radius: 12px; background: #f8fafc;"
    loading="lazy">
  </iframe>
  <p style="margin-top: 0.5rem; font-size: 0.85rem;">
    <a href="../assets/chamae_bpmn_v1.html" target="_blank" rel="noopener noreferrer">
      Abrir diagrama BPMN em tela cheia ↗
    </a>
  </p>
</div>

---

## 2. Caminho da Requisição no Back-end (Issue #1)

```text
Insomnia / Cliente (POST /api/tenants)
   │
   ▼
TenantController (@Valid TenantCreateDTO) ──► Erro de campo ──► GlobalExceptionHandler (400 Bad Request)
   │
   ▼
TenantService (Regra de unicidade + trial 7d) ──► Slug duplicado ──► GlobalExceptionHandler (409 Conflict)
   │
   ▼
TenantRepository (Spring Data JPA)
   │
   ▼
PostgreSQL 16 (Docker :5432) ──► 200 OK
```

### Papel de cada camada

1. **`TenantController` (Porta de entrada):** Recebe o JSON, aciona o `@Valid` no `TenantCreateDTO` e só repassa adiante se os campos obrigatórios estiverem válidos.
2. **`TenantService` (Regra de negócio):** Verifica se o `slug` já existe no banco, ativa o estabelecimento (`active = true`) e calcula o período de teste (`dueDate` = +7 dias).
3. **`TenantRepository` (Persistência):** Interface Spring Data JPA que traduz as operações Java em SQL seguro para o PostgreSQL rodando no container Docker.
4. **`GlobalExceptionHandler` (Rede de proteção):** Intercepta exceções de validação (`400`) e conflito de negócio (`409`), devolvendo JSON limpo e previsível sem vazar erros internos (`500`).