# Início — Por que o Chamaê?

Bem-vindo à documentação oficial — e ao diário sem filtro — do **`chamae-api`**, um SaaS *multi-tenant* de agendamento e retenção desenvolvido por **Vitor Moreira** (`@vitormrock`).

---

## De onde veio a ideia do Chamaê?

O Chamaê já era um sonho antigo, bem antes dessa ascensão toda da Inteligência Artificial. Sempre que eu frequentava clínicas, barbearias e outros lugares que trabalham com hora marcada, esbarrava no mesmo problema: agendar era demorado, confuso e cheio de falhas.

A gota d'água foi bem recente. Eu estava no Instagram procurando uma barbearia para cortar o cabelo: ninguém me respondia e o "robô" de atendimento era muito burro — não conseguia resolver o básico. Ali deu o estalo de construir algo simples, direto e que realmente resolvesse essa dor: um atendimento 24 horas com resposta clara, que ajude de verdade e **faça o serviço acontecer**.

Como estamos na era da IA, por que não usar a tecnologia a favor? No meu trabalho atual também estou envolvido em um projeto com uma pegada parecida de ecossistema, então trouxe parte das minhas pesquisas para cá. Não sei se o Chamaê vai ser algo revolucionário, mas o que mais me dá gás de construir tudo isso é a **arquitetura do projeto** — cada peça que estou desenhando e tirando do papel com minhas pesquisas e com o apoio da IA.

---

## Por que uma documentação aberta?

Esta documentação não é um manual frio. A ideia aqui é abrir a minha cabeça para quem está lendo:

* **O que eu pensei vs. o que a IA sugeriu** — e por que eu aceitei ou recusei cada caminho.
* **Os livros que li, as pesquisas que fiz e os erros que enfrentei** no meio do trajeto.
* **Os dias reais de desenvolvimento** — inclusive os dias sem codar, os dias travado pensando em como resolver um bug e até os dias sem vontade.

Este espaço também é uma conversa direta com você, programador experiente que talvez esteja há anos no mercado sentindo falta de um projeto interessante para mexer. Sendo 100% transparente: hoje eu não conseguiria conciliar trabalho, estudos e a correria do dia a dia sem o apoio da IA. Tem bastante IA no processo, mas **tudo o que está aqui passou pela minha revisão suprema** — nada de sair colando código no escuro.

!!! note "Nota para leitores do futuro"
    Neste projeto eu não usei nenhum agente autônomo de programação saindo codando sozinho no repositório. Se você estiver lendo isso no futuro e os agentes já tiverem dominado o mercado, fica o registro histórico: nessa época eu ainda era extremamente preconceituoso com agentes de IA codando por mim.

---

## O que você (ou um recrutador) vai encontrar por aqui

Navegando por este site, você vai ver um projeto em que eu realmente coloquei dedicação para resolver um problema de verdade, entender como eu penso arquitetura e ver na prática como eu lido com IA no meu fluxo de engenharia.

Qualquer crítica construtiva é muito bem-vinda — eu vou agradecer de verdade. Ainda tenho muito o que aprender, mas, como o grande **ET Bilu** deixou de recado para a humanidade: *"busquem conhecimento"*. É exatamente isso que estou fazendo aqui, sempre com a minha caneca de chopp vazia, pronta para encher de mais aprendizado.

---

## Mapa de Navegação Rápida

| Quero... | Onde ir |
| :--- | :--- |
| Entender os "porquês" e trade-offs do código | [Diário de Decisões Técnicas](01-diario-de-decisoes.md) |
| Consultar comandos de Git, PR e limpeza de branch | [Git & GitHub — Passo a Passo](02-git-github-passo-a-passo.md) |
| Subir o Docker/Postgres ou diagnosticar um erro | [Docker, Postgres & Diagnóstico](03-docker-postgres-diagnostico.md) |
| Ver o fluxograma BPMN 2.0 interativo e as camadas | [Arquitetura & Fluxo (BPMN)](04-arquitetura-e-fluxo.md) |
| Testar o contrato e os cenários do `POST /api/tenants` | [Endpoint `POST /api/tenants`](endpoints/tenants.md) |

---

!!! tip "Obrigado por chegar até aqui!"
    Valeu mesmo por ler esse textão até o final — juro que esqueci de colocar os números dos versículos para você não se perder no meio da leitura. Agora bora para a parte técnica!
---