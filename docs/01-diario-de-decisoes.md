# Diário de Decisões Técnicas

Mais importante do que *o que* foi codado é **por que** cada caminho foi escolhido. Aqui eu registro com 100% de transparência o que partiu da minha própria bagagem em Java, o que foi sugestão da IA que eu fui estudar para validar e os *trade-offs* técnicos de cada decisão.

---

## 1. Enums (`BusinessSegment` e `ToneOfVoice`) em vez de `String` solta

!!! quote "Como eu pensei"
    Essa ideia de criar os Enums fez total sentido logo de cara. Como eu já terminei o curso de Java e tinha feito alguns miniprojetos antes, eu já sabia que deixar esses campos como `String` solta ia virar dor de cabeça lá na frente. Como a ideia do Chamaê é evoluir bastante, trabalhar com `Enum` deixa tudo muito mais organizado e fácil de manter.

!!! info "A parte técnica & o que vale destacar"
    * **Segurança em tempo de compilação (*type-safety*):** Com `String` livre, um usuário poderia mandar `"clinica"`, outro `"Clínica"` e outro `"CLINIC"`. Lá na frente, qualquer filtro ou regra de atendimento por segmento quebraria. Com `BusinessSegment` (`CLINIC`, `BARBERSHOP`, `SALON`, `PET_SHOP`, `OTHER`) e `ToneOfVoice` (`FORMAL`, `FRIENDLY`, `CASUAL`), só entram valores válidos.
    * **Validação automática na desserialização:** Se alguém mandar um valor fora da lista no JSON, o próprio Spring/Jackson já rejeita a requisição antes mesmo de chegar na regra de negócio.
    * **Boas práticas no PostgreSQL (`@Enumerated(EnumType.STRING)`):** Salvar o nome do Enum no banco (e não o número da posição/ordinal) evita que reordenar ou adicionar um novo segmento no futuro corrompa os registros antigos.
    * **Trade-off:** Adicionar um novo segmento exige uma pequena alteração no código e um novo deploy, mas o ganho em integridade dos dados compensa totalmente nessa fase.

---

## 2. `GlobalExceptionHandler` (`409` e `400` limpos em vez de erro `500`)

!!! quote "Como eu pensei"
    Sendo bem sincero: essa ideia foi da IA. Eu não conhecia esse padrão e não entendia direito como o Spring tratava erros de forma centralizada. Em vez de só copiar o código, fui pesquisar na internet, em livros e na documentação oficial para entender o porquê disso existir — e quando a ficha caiu, ficou óbvio que deixar a API estourar erro `500` para tudo seria amador demais.

!!! info "A parte técnica"
    * **Centralização com `@RestControllerAdvice`:** Em vez de encher cada Controller com blocos `try/catch` repetidos, o `GlobalExceptionHandler` intercepta as exceções da aplicação em um único lugar usando métodos anotados com `@ExceptionHandler`.
    * **Semântica HTTP correta:** Quando tentamos cadastrar um `slug` que já existe (`clinica-sorriso`), o `TenantService` lança uma `IllegalArgumentException` e o handler traduz isso para **`409 Conflict`** com uma mensagem clara em JSON. Já erros de validação de entrada (`MethodArgumentNotValidException`) viram **`400 Bad Request`** listando exatamente qual campo falhou.
    * **Segurança:** Impede que a API vaze *stack traces* internos do Java ou mensagens cruas do PostgreSQL para quem está consumindo o endpoint.

---

## 3. Validação na entrada com Bean Validation (`@Valid`) no `TenantCreateDTO`

!!! quote "Como eu pensei"
    Essa também entrou por sugestão da IA no meio da construção da Issue #1. Na hora eu não sabia que dava para travar dados inválidos direto no DTO só usando anotações, sem precisar escrever um monte de `if` manual dentro do Service. Quando testei no Insomnia mandando nome vazio e ticket negativo e vi a resposta voltar limpinha em milissegundos, entendi o valor disso na prática.

!!! info "A parte técnica"
    * **Estratégia *Fail-Fast* (falhar rápido):** Com a dependência `spring-boot-starter-validation`, colocamos regras declarativas no `TenantCreateDTO` — como `@NotBlank` (impede texto nulo, vazio ou só espaços) e `@Positive` (garante `averageTicket > 0`).
    * **Catraca no Controller:** A anotação `@Valid` no `TenantController` funciona como uma catraca na porta de entrada. Se o JSON vier torto, a requisição é barrada ali mesmo (~80 ms) sem desperdiçar processamento no `TenantService` nem abrir conexão à toa com o PostgreSQL.
    * **Separação DTO vs. Entidade:** Validar no DTO protege a entidade `Tenant` (que representa a tabela real no banco) de receber campos indevidos ou incompletos.

---

## 4. E-mail `noreply` no GitHub (o bloqueio `GH007`)

!!! quote "Como eu pensei"
    Quando fui dar o primeiro `git push` da branch `feat/tenant-dna`, tomei um erro na cara (`GH007: Your push would publish a private email address`). No primeiro segundo pareceu mais um perrengue do Git para me atrasar, mas depois entendi que era o próprio GitHub me protegendo de expor meu e-mail pessoal num repositório público. Em vez de desligar a trava de segurança, configurei do jeito profissional.

!!! info "A parte técnica"
    * **Privacidade sem perder o histórico:** O GitHub fornece um endereço oficial no formato `ID+usuario@users.noreply.github.com`. Ele impede que bots varram o histórico público do Git para coletar e-mails de spam.
    * **Vinculação ao perfil:** Configurando globalmente (`git config --global user.email`) e ajustando o autor do commit local com `git commit --amend --reset-author --no-edit`, o commit sobe com a minha foto/avatar vinculada ao `@vitormrock` e contabiliza normalmente no gráfico de contribuições assim que entra na `main`.

---

!!! tip "Valeu por acompanhar o diário!"
    Obrigado por ler até o final — se chegou até aqui sem pular nenhuma decisão, já pode cobrar um café (ou encher a caneca de chopp de conhecimento). Conforme o Chamaê for crescendo, novas decisões entram aqui!