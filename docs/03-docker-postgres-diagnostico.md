# Docker, Postgres & Diagnóstico de Erros

Comandos essenciais para controlar o container `chamae-postgres` e tabela de diagnóstico rápido baseada nos erros reais já enfrentados no projeto.

---

## 1. Subir e parar o banco PostgreSQL (`chamae-postgres`)

```bash
# 1. Ver todos os containers (inclusive os parados com status Exited)
docker ps -a

# 2. Subir o container do PostgreSQL
docker start chamae-postgres

# 3. Confirmar que está rodando na porta 5432
docker ps

# 4. Parar o banco no fim do dia (libera RAM sem apagar os dados)
docker stop chamae-postgres
```

!!! note "Ordem de subida do ambiente"
    Primeiro suba o `chamae-postgres` no Docker, depois dê **Run (▶)** na classe `ApiApplication` no IntelliJ IDEA e aguarde aparecer `Tomcat started on port 8080` no console.

---

## 2. Diagnóstico Rápido ("Deu erro no Insomnia ou Terminal, o que pode ser?")

| Erro / Sintoma | Causa Raiz | Solução Imediata |
| :--- | :--- | :--- |
| `Couldn't connect to server` (~15 ms) | Ninguém ouvindo na porta `8080` — o Spring Boot está parado no IntelliJ. | Rodar `ApiApplication` (▶) no IntelliJ e aguardar subir. |
| `Timeout` (~30 s) | O Spring Boot está de pé, mas o PostgreSQL no Docker está parado (`Exited`). | Rodar `docker ps -a` e ligar com `docker start chamae-postgres`. |
| `GH007: push declined due to email privacy` | Tentativa de `push` com e-mail pessoal em repositório público no GitHub. | Configurar `@users.noreply.github.com` e rodar `git commit --amend --reset-author --no-edit`. |
| `zsh: parse error near ')'` | O texto do prompt do terminal (`(base) ... %`) foi colado junto com o comando. | Limpar a linha e colar apenas o comando (ex.: `git config ...`). |

!!! warning "Regra de ouro ao investigar erros"
    Antes de buscar ajuda, procure no log do IntelliJ pela linha que começa com `Caused by:` — ela quase sempre aponta o motivo real do problema.