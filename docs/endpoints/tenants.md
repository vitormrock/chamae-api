# POST `/api/tenants`

Cadastra um novo estabelecimento (*tenant*) com seu **Business DNA** completo. Todos os 3 cenários abaixo foram validados no Insomnia antes do merge da Issue #1.

---

## Contrato do Endpoint

* **URL Local:** `http://localhost:8080/api/tenants`
* **Método:** `POST`
* **Content-Type:** `application/json`

### Payload de Exemplo (`Clinica Sorriso`)

```json
{
  "name": "Clinica Sorriso",
  "slug": "clinica-sorriso",
  "segment": "CLINIC",
  "toneOfVoice": "FRIENDLY",
  "averageTicket": 250.00,
  "businessRules": "Atendimento de segunda a sexta das 8h as 18h."
}
```

---

## Cenários Validados

=== "200 OK (Caminho Feliz)"

    Clínica criada com sucesso, `active: true` e `dueDate` calculado automaticamente (+7 dias de teste).

    ```json
    {
      "id": 1,
      "name": "Clinica Sorriso",
      "slug": "clinica-sorriso",
      "dueDate": "2026-12-15",
      "active": true,
      "averageTicket": 250.00,
      "segment": "CLINIC",
      "toneOfVoice": "FRIENDLY",
      "businessRules": "Atendimento de segunda a sexta das 8h as 18h."
    }
    ```

=== "409 Conflict (Slug Duplicado)"

    Tentativa de cadastrar um `slug` já existente, interceptada pelo `GlobalExceptionHandler` sem estourar erro `500`.

    ```json
    {
      "message": "Já existe uma loja cadastrada com este link (slug)."
    }
    ```

=== "400 Bad Request (Validação Fail-Fast)"

    Bean Validation barrando `name` vazio e `averageTicket` negativo antes mesmo de consultar o PostgreSQL (~80 ms).

    ```json
    {
      "name": "obrigatório e não pode ser vazio/espaços em branco.",
      "averageTicket": "O ticket médio deve ser maior que zero."
    }
    ```

---

## Campos do Payload

| Campo | Tipo | Regra |
| :--- | :--- | :--- |
| `name` | `String` | Obrigatório, não pode ser vazio ou espaços em branco (`@NotBlank`). |
| `slug` | `String` | Obrigatório e único no banco de dados (`unique`). |
| `segment` | `Enum` | `CLINIC`, `BARBERSHOP`, `SALON`, `PET_SHOP`, `OTHER`. |
| `toneOfVoice` | `Enum` | `FORMAL`, `FRIENDLY`, `CASUAL`. |
| `averageTicket` | `BigDecimal` | Obrigatório e maior que zero (`@Positive`). |
| `businessRules` | `String` | Opcional. Regras e horários de atendimento da empresa. |