# Prêmio da Resenha --- Plano de Implementação e Especificações

**Documento-base para orientar o desenvolvimento com agentes de IA**\
**Versão:** 1.0\
**Status:** Planejamento aprovado; decisões em aberto identificadas ao
longo do documento.

------------------------------------------------------------------------

## 1. Objetivo do documento

Este documento reúne a visão do produto, as regras de negócio, as
decisões arquiteturais e a sequência de implementação do **Prêmio da
Resenha**.

A ideia é utilizar este arquivo como contexto inicial em outro agente de
desenvolvimento. O trabalho será conduzido em duas camadas:

1.  **Plano de implementação:** apresentar o produto, sua história, os
    objetivos, as regras e a arquitetura geral.
2.  **Specs individuais:** fornecer ao agente somente a especificação da
    próxima tarefa, na ordem definida neste documento.

O agente deve implementar apenas a spec solicitada no momento. Não deve
antecipar etapas, criar funcionalidades futuras ou alterar decisões já
aprovadas sem explicar o motivo e solicitar confirmação quando
necessário.

Este documento é a referência principal. Se uma decisão ainda estiver
marcada como **em aberto**, o agente não deve tratá-la como requisito
confirmado.

## 2. Visão do produto

O **Prêmio da Resenha** é uma aplicação interativa para grupos de amigos
realizarem uma premiação divertida. Um apresentador cria uma sala,
compartilha um link ou QR Code e os convidados entram informando seus
nomes. Durante a premiação, todos participam das votações das
categorias, e os resultados são revelados de forma sincronizada para
todos.

A experiência deve ser simples para os convidados: sem criação de conta
ou processo de autenticação tradicional no MVP. O apresentador possui
controles especiais para organizar e conduzir a premiação.

### 2.1 História principal

Como apresentador, quero criar uma premiação e compartilhar o acesso com
meus amigos para que todos possam entrar na sala e participar.

Como participante, quero entrar em uma sala por link ou QR Code,
informar meu nome e votar nas categorias para participar da premiação.

Como participante, quero acompanhar a categoria atual, o andamento da
votação e os resultados ao mesmo tempo que os demais convidados.

Como apresentador, quero controlar o início e o encerramento de cada
votação, revelar os resultados e avançar pelas categorias até finalizar
a premiação.

### 2.2 Objetivos do MVP

-   Criar uma sala de premiação.
-   Gerar um código público de acesso e um link de entrada.
-   Permitir entrada de convidados sem conta.
-   Exibir a lista de participantes.
-   Permitir categorias predefinidas e categorias personalizadas.
-   Controlar o ciclo de vida da premiação.
-   Registrar um voto por participante em cada votação.
-   Impedir que alguém vote em si mesmo.
-   Exibir progresso sem revelar escolhas individuais antes do
    encerramento.
-   Calcular e revelar resultados por categoria.
-   Sincronizar as telas dos participantes em tempo real.
-   Exibir um ranking geral ao final, depois que a regra de pontuação
    for definida.

### 2.3 Fora do escopo inicial

Salvo decisão posterior, não fazem parte do MVP:

-   Cadastro tradicional de contas e senhas para convidados.
-   Aplicativo mobile nativo.
-   Microserviços.
-   Pagamentos, assinaturas ou monetização.
-   Chat entre participantes.
-   Upload de fotos ou vídeos.
-   Integração com redes sociais.
-   Painel administrativo global da plataforma.
-   Infraestrutura distribuída ou arquitetura complexa de mensageria.

## 3. Regras de negócio

As regras abaixo representam o entendimento atual do produto. Itens em
aberto devem ser decididos antes da implementação da funcionalidade
correspondente.

### 3.1 Apresentador e sala

1.  A primeira pessoa que acessa a aplicação pode escolher iniciar uma
    premiação como apresentador e informar seu nome.
2.  O apresentador cria uma sala/premiação.
3.  A sala possui um identificador interno e um código público de
    acesso.
4.  O código público deve ser aleatório e difícil de adivinhar; não deve
    ser o ID interno.
5.  A aplicação fornece um link de entrada que pode ser convertido em QR
    Code.
6.  O QR Code representa o link de entrada. Não é necessário armazenar a
    imagem do QR Code no banco.
7.  O apresentador possui credencial própria para executar ações de
    controle.
8.  O nome do apresentador, isoladamente, nunca pode autorizar operações
    privilegiadas.

### 3.2 Participantes

1.  Convidados entram pelo link/código da sala.
2.  Para entrar, informam o nome.
3.  Não é necessário criar conta no MVP.
4.  O participante recebe uma credencial individual para continuar sua
    sessão e realizar ações permitidas.
5.  O participante deve aparecer na lista da sala.
6.  A lista deve ser atualizada em tempo real.
7.  O apresentador também deve ser representado como participante da
    sala, podendo receber votos. A participação do apresentador nas
    votações deve ser mantida, salvo decisão de produto em contrário.
8.  Cada participante deve ser associado a uma única sala no contexto
    daquela participação.

### 3.3 Categorias

1.  Cada sala possui uma lista ordenada de categorias.
2.  Deve existir uma biblioteca inicial de categorias predefinidas.
3.  O apresentador pode adicionar categorias personalizadas.
4.  Cada categoria possui, no mínimo, nome e descrição.
5.  O apresentador pode editar, remover e ordenar categorias antes do
    início da premiação.
6.  Depois que a premiação começar, alterações estruturais nas
    categorias devem ser restringidas para preservar a consistência do
    jogo.

### 3.4 Votação

1.  Todos os participantes são candidatos em todas as categorias.
2.  Cada participante pode registrar um voto por categoria/votação.
3.  O participante não pode votar em si mesmo.
4.  A lista de candidatos apresentada ao eleitor não deve incluir o
    próprio eleitor.
5.  O voto só pode ser registrado enquanto a votação estiver aberta.
6.  O voto confirmado não pode ser alterado no fluxo normal.
7.  O apresentador pode encerrar a votação mesmo que nem todos tenham
    votado.
8.  O apresentador pode acompanhar a quantidade de votos registrados e
    quais participantes já votaram.
9.  Antes da revelação, ninguém deve visualizar a escolha individual de
    outro participante, inclusive o apresentador.
10. A aplicação deve impedir votos duplicados mesmo em situações de
    requisições simultâneas.
11. O backend deve validar se eleitor e candidato pertencem à sala
    correta.
12. O backend deve validar que o eleitor e o candidato são diferentes.

**Em aberto --- reabertura/reset:** definir se o apresentador poderá
reabrir uma votação ou reiniciá-la. A regra inicial recomendada é não
permitir alteração de votos confirmados; qualquer reinício deve ser uma
ação explícita, auditável e definida antes da implementação dessa
funcionalidade.

### 3.5 Controle da premiação

O apresentador controla o fluxo:

1.  Aguardar participantes.
2.  Iniciar a premiação.
3.  Abrir a votação da categoria atual.
4.  Encerrar a votação.
5.  Revelar o resultado.
6.  Avançar para a próxima categoria.
7.  Repetir até a última categoria.
8.  Encerrar a premiação e revelar o ranking geral.

Os participantes acompanham automaticamente a etapa atual, sem precisar
atualizar a página.

O apresentador pode encerrar uma votação manualmente, sem esperar todos
os votos.

### 3.6 Resultados

1.  O resultado só é calculado/revelado depois que o apresentador
    encerra a votação.
2.  O resultado da categoria é disponibilizado simultaneamente para
    todos os clientes da sala.
3.  O resultado deve apresentar o vencedor e a quantidade de votos; a
    apresentação de ranking completo por categoria pode incluir os
    demais candidatos e seus totais.
4.  O backend deve ser a fonte oficial do resultado.
5.  Resultados já revelados devem permanecer consistentes mesmo após
    reconexões.

**Em aberto --- empate:** definir a regra oficial para empate.
Alternativas incluem declarar empate ou iniciar uma rodada de desempate
controlada pelo apresentador. Não implementar desempate aleatório sem
aprovação.

**Em aberto --- ranking geral:** definir como os resultados das
categorias geram pontuação geral. Exemplo possível: pontuação por
colocação, mas valores e tratamento de empate ainda precisam ser
aprovados. Não inventar pontuação no código.

### 3.7 Sincronização e reconexão

1.  Todos os clientes de uma sala devem acompanhar o mesmo estado
    oficial.
2.  O backend é a fonte da verdade; mensagens em tempo real são
    notificações de mudança.
3.  Ao reconectar, o cliente consulta o estado atual da sala e retoma a
    tela correta.
4.  Eventos não devem transportar escolhas individuais de voto antes da
    revelação.
5.  Eventos devem ser publicados somente depois que a alteração
    correspondente estiver persistida.
6.  A implementação inicial pode usar WebSocket com STOMP. A escolha
    final deve ser validada na etapa de comunicação em tempo real.

## 4. Arquitetura e decisões técnicas

### 4.1 Stack definida

  -----------------------------------------------------------------------
  Área                                Tecnologia
  ----------------------------------- -----------------------------------
  Linguagem                           Java 25

  Framework                           Spring Boot, versão estável
                                      compatível com Java 25

  Build                               Maven

  API                                 Spring Web / REST

  Persistência                        Spring Data JPA

  Banco                               PostgreSQL

  Migrações                           Flyway

  Validação                           Jakarta Bean Validation / Spring
                                      Validation

  Testes                              JUnit 5, Mockito e Spring Boot Test

  Monitoramento                       Spring Boot Actuator

  Comunicação em tempo real           Spring WebSocket / STOMP, em etapa
                                      posterior

  Segurança                           Spring Security, em etapa posterior

  Ambiente local                      Docker Compose
  -----------------------------------------------------------------------

A versão exata do Spring Boot e das dependências deve ser escolhida no
momento da geração do projeto, verificando compatibilidade oficial com
Java 25. Não fixar versões arbitrárias sem verificar compatibilidade.

### 4.2 Estilo arquitetural: MVC organizado por funcionalidade

A aplicação será um monólito modular, utilizando Spring MVC e
organização **por funcionalidade/domínio**, com camadas MVC dentro de
cada módulo.

Essa abordagem mantém a familiaridade do padrão MVC sem criar pastas
globais enormes com todos os controllers, services e repositories
misturados.

Estrutura conceitual:

``` com.lggustavo.premiodaresenha
│
├── config/
│   └── WebConfig.java
│
├── controller/
│   ├── SalaController.java
│   ├── ParticipanteController.java
│   ├── CategoriaController.java
│   ├── PremiacaoController.java
│   ├── VotacaoController.java
│   └── ResultadoController.java
│
├── service/
│   ├── SalaService.java
│   ├── ParticipanteService.java
│   ├── CategoriaService.java
│   ├── PremiacaoService.java
│   ├── VotacaoService.java
│   └── ResultadoService.java
│
├── repository/
│   ├── SalaRepository.java
│   ├── ParticipanteRepository.java
│   ├── CategoriaRepository.java
│   ├── PremiacaoRepository.java
│   ├── VotacaoRepository.java
│   └── VotoRepository.java
│
├── model/
│   ├── entity/
│   │   ├── Sala.java
│   │   ├── Participante.java
│   │   ├── Categoria.java
│   │   ├── Premiacao.java
│   │   ├── Votacao.java
│   │   ├── Voto.java
│   │   └── Resultado.java
│   │
│   └── enums/
│       ├── StatusSala.java
│       ├── StatusPremiacao.java
│       └── StatusVotacao.java
│
├── dto/
│   ├── request/
│   │   ├── CriarSalaRequest.java
│   │   ├── EntrarSalaRequest.java
│   │   └── RegistrarVotoRequest.java
│   │
│   └── response/
│       ├── SalaResponse.java
│       ├── ParticipanteResponse.java
│       ├── CategoriaResponse.java
│       └── ResultadoResponse.java
│
├── mapper/
│   ├── SalaMapper.java
│   ├── ParticipanteMapper.java
│   ├── CategoriaMapper.java
│   └── ResultadoMapper.java
│
├── exception/
│   ├── GlobalExceptionHandler.java
│   ├── BusinessException.java
│   └── ResourceNotFoundException.java
│
└── PremioDaResenhaApplication.java
```

A estrutura é uma referência evolutiva, não uma obrigação de criar todas
as pastas no primeiro commit. Criar módulos e classes somente quando a
respectiva spec exigir.

### 4.3 Responsabilidades das camadas

-   **Controller:** recebe requisições HTTP, valida o formato de
    entrada, chama o serviço e retorna status/resposta HTTP. Não deve
    conter regra de negócio.
-   **Service:** implementa e coordena regras de negócio e transações.
-   **Repository:** abstrai operações de persistência e consultas.
-   **Entity:** representa o modelo persistido e seus relacionamentos.
-   **DTO:** define contratos de entrada e saída da API. Não expor
    entidades JPA diretamente.
-   **Mapper:** converte entidades e DTOs. Manter conversões claras e
    testáveis.
-   **Config:** configurações transversais do Spring.
-   **Shared:** componentes realmente compartilhados, como tratamento
    global de exceções e respostas comuns. Evitar transformar `shared`
    em depósito de classes sem domínio claro.

### 4.4 Diretrizes de qualidade Java

-   Seguir convenções oficiais de Java e Spring.
-   Usar nomes claros e consistentes, preferencialmente substantivos
    para classes e métodos que representem ações com verbos.
-   Manter classes e métodos com responsabilidade única.
-   Aplicar SOLID quando trouxer benefício real, sem abstrações
    prematuras.
-   Preferir injeção de dependência por construtor.
-   Não utilizar `@Autowired` em atributos.
-   Manter métodos auxiliares privados quando não fizerem parte do
    contrato público da classe.
-   Evitar números e strings mágicos; usar constantes ou tipos adequados
    quando necessário.
-   Utilizar enums para estados e tipos fechados.
-   Usar `BigDecimal` quando houver necessidade de valores decimais com
    precisão; não é necessário para contagem de votos.
-   Não retornar entidades JPA diretamente pela API.
-   Validar dados na borda da aplicação e também proteger invariantes no
    serviço/domínio.
-   Utilizar transações nas operações que alterem múltiplos registros
    relacionados.
-   Evitar lógica de negócio em controllers, mappers e repositories.
-   Criar abstrações apenas quando houver necessidade concreta.
-   Não adotar microserviços nesta fase.

### 4.5 Diretrizes de API e frontend

O backend deve oferecer contratos REST consistentes para permitir
desenvolvimento independente do frontend.

-   Utilizar recursos e rotas com nomes consistentes.
-   Utilizar DTOs de request e response.
-   Utilizar códigos HTTP apropriados.
-   Padronizar erros por meio de tratamento global de exceções.
-   Documentar exemplos de request/response quando a API crescer.
-   Não acoplar o backend à estrutura visual do Angular.
-   Não enviar dados sigilosos ou votos individuais em respostas
    destinadas a convidados.
-   O frontend futuro provavelmente utilizará Angular; organizar o
    contrato para consumo por aplicações web.
-   O cliente deve obter o estado atual por REST e receber notificações
    por WebSocket.
-   O frontend não deve ser considerado autoridade para permissões,
    regras de voto ou resultados.

### 4.6 Persistência e banco de dados

-   PostgreSQL desde o início.
-   Flyway controla a evolução do schema.
-   Hibernate deve usar `ddl-auto=validate`; não usar `update` em
    ambientes controlados.
-   Não criar tabelas manualmente fora das migrações versionadas.
-   Restrições importantes devem existir também no banco, como unicidade
    de voto por eleitor e votação.
-   Avaliar índices para código público da sala, chaves estrangeiras e
    consultas frequentes.
-   Credenciais e segredos não devem ser versionados em arquivos do
    repositório.
-   Dados locais podem usar valores de desenvolvimento documentados,
    nunca credenciais de produção.

### 4.7 Segurança

-   O código público da sala serve para localizar/entrar na sala, não
    para conceder poderes de apresentador.
-   A credencial do apresentador deve ser independente do nome e do
    código público.
-   Cada participante deve possuir credencial individual.
-   Preferir tokens aleatórios criptograficamente seguros.
-   Se tokens forem persistidos, avaliar armazenar somente hash/digest
    do segredo, conforme o desenho escolhido.
-   Proteger endpoints de controle da premiação.
-   Validar autorização no backend em toda operação protegida.
-   Não confiar em IDs enviados pelo cliente sem validar sua relação com
    a sala e com a sessão.
-   Não revelar votos individuais antes da divulgação oficial.
-   Não registrar tokens ou segredos em logs.

A estratégia concreta de autenticação/autorização será detalhada na spec
de segurança. Não implementar um esquema improvisado na primeira etapa.

### 4.8 Concorrência e consistência

-   Criar restrição única no banco para impedir mais de um voto por
    eleitor em uma mesma votação.
-   Validar estado da votação dentro de uma transação.
-   Validar eleitor, candidato e sala.
-   Garantir que a publicação de eventos em tempo real ocorra após o
    commit da transação.
-   Tratar resultados como dados oficiais do backend.
-   Considerar concorrência entre comandos do apresentador, como fechar
    votação e avançar categoria.

## 5. Modelo de domínio preliminar

O modelo abaixo é uma hipótese inicial para orientar as specs. A
modelagem final deve ser validada antes das migrações definitivas.

### 5.1 Entidades candidatas

-   **Sala:** representa o espaço de acesso e agrupamento dos
    participantes e da premiação.
-   **Participante:** pessoa que participa de uma sala; o apresentador
    pode ser um participante com permissões especiais.
-   **Premiação:** representa a execução/evento conduzido pelo
    apresentador. Pode ser parte da própria Sala no MVP, mas a separação
    deve ser avaliada na modelagem.
-   **Categoria:** tema de votação, associado à premiação.
-   **Votação:** execução da votação de uma categoria em uma rodada
    específica.
-   **Voto:** escolha de um participante por outro participante em uma
    votação.
-   **Resultado:** resultado oficial de uma votação após
    encerramento/revelação, se houver benefício em persistir uma
    fotografia imutável do resultado.

### 5.2 Relacionamentos conceituais

-   Uma sala possui muitos participantes.
-   Uma sala possui uma premiação ativa no MVP.
-   Uma premiação possui várias categorias ordenadas.
-   Uma categoria pode ter uma votação em cada execução/rodada.
-   Uma votação possui vários votos.
-   Um voto possui um eleitor e um candidato, ambos participantes da
    mesma sala.
-   Uma votação encerrada pode possuir um resultado oficial.

Não criar entidade apenas porque ela aparece nesta lista. Avaliar se a
separação melhora o modelo e atende às regras.

## 6. Estados do fluxo

Evitar representar todo o ciclo de vida com um único enum se isso
misturar conceitos diferentes. Avaliar separar o estado da
sala/premiação do estado da votação.

Estados conceituais possíveis para a premiação:

-   `AGUARDANDO_PARTICIPANTES`
-   `EM_ANDAMENTO`
-   `FINALIZADA`

Estados conceituais possíveis para a votação:

-   `NAO_INICIADA`
-   `ABERTA`
-   `ENCERRADA`
-   `RESULTADO_REVELADO`

A transição exata e os comandos permitidos devem ser definidos na spec
de controle da premiação.

## 7. Plano de implementação

A implementação será dividida em fases e specs pequenas. Cada spec deve
ser concluída, testada e revisada antes de iniciar a próxima.

### Fase 01 --- Fundação do projeto

1.  **SPEC-01 --- Criar projeto Spring Boot e estrutura Maven**
2.  **SPEC-02 --- Configurar dependências e propriedades da aplicação**
3.  **SPEC-03 --- Configurar PostgreSQL com Docker Compose**
4.  **SPEC-04 --- Configurar Flyway e primeira migração**
5.  **SPEC-05 --- Validar inicialização, Actuator e testes básicos**

### Fase 02 --- Sala e acesso

6.  **SPEC-06 --- Modelar e persistir Sala**
7.  **SPEC-07 --- Criar sala e gerar código público**
8.  **SPEC-08 --- Definir credencial e proteção inicial do
    apresentador**
9.  **SPEC-09 --- Consultar estado e informações públicas da sala**

### Fase 03 --- Participantes

10. **SPEC-10 --- Modelar Participante**
11. **SPEC-11 --- Permitir entrada de participante na sala**
12. **SPEC-12 --- Listar participantes e tratar nomes duplicados**
13. **SPEC-13 --- Implementar credencial individual e autorização do
    participante**

### Fase 04 --- Categorias

14. **SPEC-14 --- Modelar Categoria e ordenação**
15. **SPEC-15 --- Disponibilizar biblioteca inicial de categorias**
16. **SPEC-16 --- Criar, editar e remover categorias personalizadas**
17. **SPEC-17 --- Validar alterações permitidas conforme o estado da
    premiação**

### Fase 05 --- Ciclo de vida da premiação

18. **SPEC-18 --- Definir estados e transições da premiação**
19. **SPEC-19 --- Iniciar premiação**
20. **SPEC-20 --- Abrir votação da categoria atual**
21. **SPEC-21 --- Encerrar votação manualmente**
22. **SPEC-22 --- Avançar categoria**
23. **SPEC-23 --- Finalizar premiação**

### Fase 06 --- Votos

24. **SPEC-24 --- Modelar Votacao e Voto**
25. **SPEC-25 --- Consultar candidatos elegíveis**
26. **SPEC-26 --- Registrar voto com validações de negócio**
27. **SPEC-27 --- Impedir voto duplicado e concorrência**
28. **SPEC-28 --- Consultar progresso sem expor escolhas individuais**

### Fase 07 --- Resultados

29. **SPEC-29 --- Definir regra oficial de empate**
30. **SPEC-30 --- Calcular e persistir resultado por categoria**
31. **SPEC-31 --- Exibir resultado e ranking da categoria**
32. **SPEC-32 --- Definir e implementar pontuação do ranking geral**
33. **SPEC-33 --- Exibir ranking geral ao finalizar**

### Fase 08 --- Tempo real

34. **SPEC-34 --- Configurar WebSocket/STOMP**
35. **SPEC-35 --- Notificar entrada e saída de participantes**
36. **SPEC-36 --- Sincronizar início e encerramento da votação**
37. **SPEC-37 --- Notificar progresso de votos sem revelar escolhas**
38. **SPEC-38 --- Sincronizar resultados e avanço de categoria**
39. **SPEC-39 --- Recuperar estado após reconexão**

### Fase 09 --- Segurança e robustez

40. **SPEC-40 --- Revisar autorização de apresentador e participante**
41. **SPEC-41 --- Revisar exposição de dados e logs**
42. **SPEC-42 --- Testar concorrência e consistência transacional**
43. **SPEC-43 --- Revisar validações, erros e limites de requisição**

### Fase 10 --- Finalização do backend

44. **SPEC-44 --- Documentar API**
45. **SPEC-45 --- Completar testes de integração do fluxo principal**
46. **SPEC-46 --- Preparar Docker da aplicação**
47. **SPEC-47 --- Preparar configuração por ambiente**
48. **SPEC-48 --- Revisar README e instruções de execução**

A lista pode ser ajustada quando uma descoberta técnica justificar a
mudança, mas qualquer alteração deve ser registrada e explicada.

## 8. Modelo de especificação individual

Cada SPEC deve ser tratada como uma unidade de trabalho independente e
pequena. O agente deve respeitar o seguinte formato:

### Cabeçalho

-   Identificador e título.
-   Fase.
-   Dependências (SPECs que precisam estar concluídas).
-   Objetivo.
-   Contexto de negócio.

### Requisitos

-   Comportamentos esperados.
-   Regras de negócio.
-   Restrições.
-   Casos de sucesso.
-   Casos de erro.

### Orientações técnicas

-   Arquivos/pacotes que provavelmente serão criados ou alterados.
-   Responsabilidade de cada classe.
-   Contratos REST, quando aplicável.
-   Migração de banco, quando aplicável.
-   Cuidados de segurança e transação.

### Testes e critérios de aceite

-   Cenários de teste unitário.
-   Cenários de integração, quando necessários.
-   Critérios verificáveis para considerar a tarefa concluída.

### Entrega esperada do agente

1.  Explicar brevemente o que será implementado e por quê.
2.  Listar os arquivos que serão criados/alterados e seus caminhos.
3.  Apresentar um plano curto antes do código.
4.  Fornecer os códigos e comandos para o usuário aplicar manualmente.
5.  Explicar as decisões importantes.
6.  Criar ou orientar os testes no padrão Arrange, Act, Assert (AAA).
7.  Executar ou orientar os comandos de validação.
8.  Resumir o que foi concluído e o que ficou pendente.
9.  Não iniciar a próxima SPEC sem autorização do usuário.

## 9. Instruções permanentes para o agente de desenvolvimento

Estas instruções devem ser incluídas ao apresentar este documento a
outro agente.

### 9.1 Forma de trabalho

-   Atuar como mentor técnico, não apenas como gerador de código.
-   Explicar o motivo das decisões e o papel de cada arquivo.
-   Trabalhar uma SPEC por vez, seguindo a ordem do plano.
-   Não editar arquivos diretamente; fornecer trechos e instruções para
    o usuário implementar manualmente.
-   Informar sempre o caminho exato de cada arquivo.
-   Antes de implementar, verificar a estrutura atual do projeto e o que
    já existe.
-   Não pedir ao usuário informações que já estejam documentadas.
-   Não presumir que uma etapa foi concluída sem evidência.
-   Não avançar automaticamente para outra SPEC.
-   Se houver ambiguidade que afete a regra de negócio, fazer uma
    pergunta objetiva antes de codificar.
-   Se identificar melhoria, explicar benefício, custo e impacto antes
    de alterar o plano.

### 9.2 Qualidade de implementação

-   Aplicar boas práticas de Java, Spring Boot, MVC e orientação a
    objetos.
-   Organizar por funcionalidade, mantendo camadas MVC dentro dos
    módulos.
-   Preferir injeção por construtor.
-   Separar Controller, Service, Repository, Entity, DTO e Mapper
    conforme a necessidade.
-   Utilizar tratamento global de exceções quando a fundação de erros
    for implementada.
-   Não expor entidades JPA diretamente.
-   Evitar classes genéricas, abstrações e interfaces sem necessidade
    real.
-   Não duplicar regras de negócio.
-   Não ignorar restrições do banco.
-   Não implementar requisitos futuros antes da SPEC correspondente.
-   Não adicionar dependências sem justificar sua necessidade.

### 9.3 Testes

-   Utilizar JUnit 5.
-   Utilizar Mockito para testes unitários quando fizer sentido.
-   Seguir Arrange, Act, Assert (AAA).
-   Testar cenários positivos, negativos e limites relevantes.
-   Testar regras de negócio no nível adequado.
-   Utilizar testes de integração para validar persistência e fluxo
    entre componentes quando necessário.
-   Considerar Testcontainers para integração real com PostgreSQL em uma
    fase apropriada.
-   Não escrever testes que apenas repetem a implementação; validar
    comportamento observável.

### 9.4 Controle de escopo

-   Uma SPEC deve produzir uma alteração coerente e revisável.
-   Não misturar funcionalidades de fases diferentes.
-   Não criar todos os pacotes e todas as entidades antecipadamente.
-   Não antecipar WebSocket antes de os fluxos REST e regras de negócio
    estarem estáveis.
-   Não antecipar ranking geral antes de a pontuação ser definida.
-   Não implementar empate antes de a regra ser aprovada.
-   Atualizar este documento ou um registro de decisões quando uma regra
    for alterada.

## 10. Decisões em aberto

As decisões abaixo precisam ser fechadas antes das respectivas
implementações:

  -----------------------------------------------------------------------
  Assunto                 Decisão necessária      Quando resolver
  ----------------------- ----------------------- -----------------------
  Nome duplicado          Permitir nomes iguais   SPEC-12
                          na mesma sala?          

  Apresentador vota       Confirmar que o         Antes da SPEC-26
                          apresentador também     
                          vota como participante  

  Reentrada               Como recuperar          SPEC-13
                          participante que perdeu 
                          token ou trocou de      
                          dispositivo?            

  Reabertura              Permitir                SPEC-21
                          reabrir/resetar         
                          votação?                

  Empate                  Declarar empate ou      SPEC-29
                          permitir desempate?     

  Ranking geral           Pontuação por           SPEC-32
                          colocação, vitória ou   
                          outro critério?         

  Categorias padrão       Qual biblioteca inicial SPEC-15
                          será fornecida?         

  Exclusão de             O que fazer se alguém   Antes da SPEC-18
  participante            sair depois do início   
                          da premiação?           

  Limites                 Quantidade máxima de    Antes da validação
                          participantes e         final
                          categorias por sala     

  Expiração               Por quanto tempo sala e Antes da preparação
                          dados ficam             para produção
                          disponíveis?            
  -----------------------------------------------------------------------

Não bloquear a fundação técnica por decisões que só serão necessárias em
fases posteriores. Resolver cada decisão no momento indicado.

## 11. Critérios gerais de conclusão do MVP

O MVP será considerado funcional quando:

1.  O apresentador conseguir criar uma premiação e obter link/código de
    entrada.
2.  Convidados conseguirem entrar e aparecer na sala.
3.  O apresentador conseguir configurar categorias.
4.  O apresentador conseguir iniciar a premiação e abrir votações.
5.  Participantes conseguirem votar uma única vez por categoria, sem
    votar em si mesmos.
6.  O apresentador conseguir encerrar a votação manualmente.
7.  Os votos individuais permanecerem ocultos até a revelação.
8.  O resultado correto for exibido para todos.
9.  O fluxo avançar até a última categoria.
10. A premiação puder ser finalizada e o ranking geral exibido conforme
    regra aprovada.
11. A experiência continuar consistente após reconexão.
12. Os testes automatizados cobrirem as principais regras de negócio.
13. O projeto possuir instruções claras para execução local.

## 12. Primeira execução com outro agente

Ao iniciar uma conversa com outro agente, enviar este documento e
utilizar a instrução:

> Leia o documento completo e considere-o a referência do projeto Prêmio
> da Resenha. Primeiro, apresente um resumo da visão do produto, das
> regras confirmadas, das decisões em aberto, da arquitetura MVC
> organizada por funcionalidade e da ordem das SPECs. Não implemente
> nada ainda. Depois, aguarde minha solicitação para executar a SPEC-01.
> Quando eu solicitar uma SPEC, trabalhe exclusivamente nela, explique
> os arquivos e decisões, forneça o código para eu aplicar manualmente e
> aguarde minha validação antes de avançar.

**Próximo passo planejado:** executar a **SPEC-01 --- Criar projeto
Spring Boot e estrutura Maven**.
