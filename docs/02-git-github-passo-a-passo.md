# Git & GitHub — Passo a Passo

Minha cola prática para o ciclo completo de versionamento do `chamae-api`. Sempre que bater dúvida de qual comando rodar, basta seguir esta ordem.

---

## 1. Começar uma tarefa nova (criar branch da `main` limpa)

Antes de escrever código novo, garanto que estou na `main` atualizada e crio uma branch separada para a feature, correção ou documentação.

```bash
git checkout main
git pull origin main
git checkout -b feat/nome-da-tarefa
```

!!! tip "Verificação no terminal"
    Deve aparecer `Switched to a new branch 'feat/nome-da-tarefa'`. Nunca codar direto na `main`.

---

## 2. Salvar meu trabalho (`add`, `commit` e conferir autor)

Adiciono os arquivos alterados, faço commit seguindo **Conventional Commits** (`feat:`, `fix:`, `docs:`, `chore:`) e confiro se o autor está com meu e-mail `noreply`.

```bash
git add .
git commit -m "feat(tenant): add business DNA fields and global error handling"
git log -1
```

!!! tip "Verificação no terminal"
    O `git log -1` deve mostrar `Author: Vitor Moreira <42820933+vitormrock@users.noreply.github.com>`.

---

## 3. Errei o e-mail ou a mensagem do último commit (`--amend`)

Se o commit ainda está **apenas na minha máquina** (antes do `push`), posso corrigir o autor ou a mensagem sem criar um commit extra:

```bash
# Corrigir o e-mail global (sem espaço no final!) e atualizar o último commit
git config --global user.email "42820933+vitormrock@users.noreply.github.com"
git commit --amend --reset-author --no-edit

# Ou, se quiser apenas alterar a mensagem do último commit:
git commit --amend -m "nova mensagem correta"
```

!!! tip "Verificação no terminal"
    Rode `git log -1` e confirme que a linha `Author:` ou a mensagem foi atualizada corretamente.

---

## 4. Subir para o GitHub e abrir PR fechando Issue

Envio a branch local para o repositório remoto e abro o Pull Request apontando para a `main`.

```bash
git push origin feat/nome-da-tarefa
```

1. No GitHub, clique em **Compare & pull request** (`base: main` ← `compare: feat/...`).
2. Na descrição do PR, escreva `Closes #1` (trocando pelo número da Issue) para fechá-la automaticamente no merge.
3. Revise a aba **Files changed**, clique em **Merge pull request** e depois em **Delete branch**.

!!! tip "Verificação"
    O terminal mostra `feat/... -> feat/...` sem erro `GH007`, e no GitHub o selo do PR muda para roxo (**Merged**).

---

## 5. Terminei o merge: limpar e atualizar minha máquina

Depois que o PR entra na `main` no GitHub, volto para a `main` local, puxo as alterações e apago a branch velha.

```bash
git checkout main
git pull origin main
git branch -d feat/nome-da-tarefa
```

!!! tip "Verificação no terminal"
    Aparece `Fast-forward` no pull e `Deleted branch feat/nome-da-tarefa`. Rodando `git branch`, sobra apenas `* main`.