# Prêmio da Resenha — Plano do Projeto

## Como um agente deve usar este plano
1. Leia este arquivo, a SPEC da vez e `decisions/ARCHITECTURE-DECISIONS.md`.
2. Implemente uma SPEC por vez, respeitando as dependências. Antes, detalhe a SPEC.
3. Não trate itens **Recomendados** ou **Assumidos provisoriamente** como aprovados.
4. Só marque como concluída após testar os critérios de aceite; atualize a SPEC e este catálogo juntos.
5. O desenvolvedor quer participar: explique o que muda, onde, por quê e como validar, de forma didática.

## 1. Visão geral
Aplicação web em que um apresentador conduz uma premiação ao vivo entre amigos.

## 2. Problema
Organizar categorias, coleta de votos e resultados de forma manual é demorado e tira a surpresa.

## 3. Objetivos
- Entrar na sala em poucos segundos, sem conta.
- Sincronizar todas as telas sem recarregar.
- Entregar resultados por categoria e um ranking geral.
- Permitir reutilização em outros grupos e eventos.

## 4. Escopo
**Primeira versão:** sala, convite por link/QR Code, categorias, votação, revelação e ranking.

**Fora da primeira versão (possibilidades futuras):** contas, histórico de premiações, modelos salvos, fotos, categorias de texto livre, temas por evento.

## 5. Funcionalidades
Criar sala; convidar; lobby ao vivo; montar categorias; conduzir votação; votar; revelar; ranking final.

## 6. Requisitos funcionais
| ID | Requisito | Origem |
|---|---|---|
| RF01 | Apresentador cria uma sala | Aprovado |
| RF02 | Convite por link e QR Code | Aprovado |
| RF03 | Convidado entra informando o nome, sem conta | Aprovado |
| RF04 | Premiação com várias categorias | Aprovado |
| RF05 | Participantes votam em pessoas da sala | Aprovado |
| RF06 | Apresentador inicia e encerra votações, revela e avança | Aprovado |
| RF07 | Telas atualizam sozinhas para todos | Aprovado |
| RF08 | Ranking geral ao final | Aprovado |
| RF09 | Apresentador cadastra e ordena categorias | Recomendado |
| RF10 | Reconectar sem perder identidade nem voto | Recomendado |

## 7. Requisitos não funcionais
| ID | Requisito (todos recomendados; metas ainda não aprovadas) |
|---|---|
| RNF01 | Mobile-first |
| RNF02 | Eventos visíveis em até 2 s em rede normal |
| RNF03 | Suportar 50 participantes por sala |
| RNF04 | Servidor valida todas as regras; o front apenas exibe |
| RNF05 | Voto secreto na interface e na API |
| RNF06 | Contraste e navegação acessíveis |
| RNF07 | Código organizado por funcionalidade, com testes |

## 8. Regras de negócio
### Aprovadas
- RN-A01: quem cria a sala conduz a premiação.
- RN-A02: convidados entram só com o nome.
- RN-A03: votos são dados a pessoas da sala.
- RN-A04: todos devem participar das votações.
- RN-A05: o ranking geral considera os resultados das categorias.

### Recomendadas / assumidas provisoriamente
- RN-R01: um voto por pessoa por categoria, alterável até o encerramento.
- RN-R02: nome único na sala, ignorando maiúsculas e espaços nas pontas.
- RN-R03: eleitores e candidatos são fixados ao abrir a categoria; quem chega depois entra na próxima.
- RN-R04: resultados parciais ficam ocultos; aparece só "7 de 10 votaram".
- RN-R05: só totais são revelados, nunca quem votou em quem.
- RN-R06: categoria encerrada não reabre na primeira versão.

## 9. Pendências e suposições
| ID | Pergunta | Suposição provisória |
|---|---|---|
| P-01 | O apresentador também vota e recebe votos? | Ele escolhe ao criar a sala |
| P-02 | Pode votar em si mesmo? | Não |
| P-03 | Voto obrigatório bloqueia o encerramento? | Não; o apresentador vê um aviso e confirma |
| P-04 | Mínimo de participantes? | 3 |
| P-05 | Máximo de participantes? | 50 |
| P-06 | Como tratar empate? | Covencedores |
| P-07 | Como pontuar o ranking? | 1 ponto por categoria vencida; desempate por total de votos; persistindo, dividem a posição |
| P-08 | Por quanto tempo guardar salas? | 30 dias |
| P-09 | Onde hospedar e com qual custo? | Definir antes da SPEC-26 |
| P-10 | Há categorias negativas que não devem somar pontos? | Todas somam igualmente |

## 10. Arquitetura proposta (recomendada)
```mermaid
flowchart LR
  A[Celular do participante] -->|1. comandos REST| API[API Spring Boot]
  H[Tela do apresentador] -->|1. comandos REST| API
  API -->|2. valida e grava| DB[(PostgreSQL)]
  API -->|3. publica evento| WS[WebSocket / STOMP]
  WS -->|4. atualiza telas| A
  WS -->|4. atualiza telas| H
```
Monólito modular. Módulos: `sala`, `participante`, `categoria`, `votacao`, `resultado`, `comum`. Camadas: controller → service → repository, com DTOs.

### Estados
```mermaid
stateDiagram-v2
  state "Sala" as S {
    [*] --> LOBBY
    LOBBY --> EM_ANDAMENTO: iniciar
    EM_ANDAMENTO --> FINALIZADA: finalizar
  }
  state "Categoria" as C {
    [*] --> PENDENTE
    PENDENTE --> VOTANDO: abrir
    VOTANDO --> ENCERRADA: encerrar
    ENCERRADA --> REVELADA: revelar
  }
```

### Entidades iniciais
| Entidade | Guarda |
|---|---|
| Sala | código, nome, estado, hash do token do apresentador, datas |
| Participante | sala, nome, hash do token |
| Categoria | sala, título, ordem, estado |
| Elegível | categoria, participante |
| Voto | categoria, eleitor, escolhido (único por categoria + eleitor) |

## 11. Tecnologias (recomendadas)
Java 21, Spring Boot, Spring Security, Spring Data JPA, Flyway, PostgreSQL, Angular com Signals, STOMP, JUnit, Docker Compose.

## 12. Organização do repositório
```
premio-da-resenha/
├── backend/
├── frontend/
├── docs/planning/
└── docker-compose.yml
```

## 13 a 15. Fases, catálogo de SPECs e dependências
Marco jogável: ao fim da Fase 05, uma premiação completa funciona localmente.

### Fase 01 — Fundação

- [ ] **SPEC-01 — Configuração do back-end** (depende de: Nenhuma)
- [ ] **SPEC-02 — Configuração do front-end** (depende de: Nenhuma)
- [ ] **SPEC-03 — Banco de dados e migrações** (depende de: SPEC-01)
- [ ] **SPEC-04 — Padrão de erros e CORS** (depende de: SPEC-01, SPEC-02)

### Fase 02 — Sala e participantes

- [ ] **SPEC-05 — Modelo de sala e participante** (depende de: SPEC-03)
- [ ] **SPEC-06 — API de criação de sala** (depende de: SPEC-04, SPEC-05)
- [ ] **SPEC-07 — Autenticação por token de sala** (depende de: SPEC-06)
- [ ] **SPEC-08 — API de entrada na sala** (depende de: SPEC-07)
- [ ] **SPEC-09 — Telas de criar e entrar** (depende de: SPEC-02, SPEC-08)
- [ ] **SPEC-10 — Compartilhamento por link e QR Code** (depende de: SPEC-09)

### Fase 03 — Tempo real

- [ ] **SPEC-11 — Infraestrutura de tempo real** (depende de: SPEC-07)
- [ ] **SPEC-12 — Lobby em tempo real** (depende de: SPEC-09, SPEC-11)
- [ ] **SPEC-13 — Snapshot e reconexão** (depende de: SPEC-12)

### Fase 04 — Categorias e votação

- [ ] **SPEC-14 — Gestão de categorias** (depende de: SPEC-07, SPEC-09)
- [ ] **SPEC-15 — Máquina de estados da premiação** (depende de: SPEC-11, SPEC-14)
- [ ] **SPEC-16 — API de votação** (depende de: SPEC-15)
- [ ] **SPEC-17 — Tela de votação** (depende de: SPEC-13, SPEC-16)
- [ ] **SPEC-18 — Painel do apresentador** (depende de: SPEC-15, SPEC-16)

### Fase 05 — Resultados e ranking

- [ ] **SPEC-19 — Apuração e revelação** (depende de: SPEC-16)
- [ ] **SPEC-20 — Tela de revelação** (depende de: SPEC-13, SPEC-19)
- [ ] **SPEC-21 — Cálculo do ranking geral** (depende de: SPEC-19)
- [ ] **SPEC-22 — Tela de ranking final** (depende de: SPEC-20, SPEC-21)

### Fase 06 — Qualidade e entrega

- [ ] **SPEC-23 — Acabamento visual e acessibilidade** (depende de: SPEC-22)
- [ ] **SPEC-24 — Segurança e ciclo de vida** (depende de: SPEC-13, SPEC-22)
- [ ] **SPEC-25 — Testes ponta a ponta** (depende de: SPEC-23, SPEC-24)
- [ ] **SPEC-26 — Deploy e documentação** (depende de: SPEC-25)

## 16. Critérios gerais de conclusão
- [ ] Uma premiação completa funciona com apresentador e participantes em celulares diferentes.
- [ ] Todas as telas sincronizam e se recuperam após queda de conexão.
- [ ] Regras de voto são garantidas no servidor.
- [ ] Testes aplicáveis passam.
- [ ] Aplicação publicada com HTTPS e documentada.
