# Registro de decisões arquiteturais

## DEC-001 — Monólito modular

**Status:** Recomendada

**Contexto:** Projeto pequeno, um desenvolvedor.

**Decisão:** Uma API organizada por módulos.

**Justificativa:** Simples de rodar e publicar.

**Consequências:** Escala horizontal exigirá revisão.

## DEC-002 — Stack principal

**Status:** Recomendada

**Contexto:** Precisa de API, web e banco.

**Decisão:** Spring Boot, Angular e PostgreSQL.

**Justificativa:** Tecnologias que o desenvolvedor já usa.

**Consequências:** Hospedar Java costuma consumir mais memória.

## DEC-003 — Tempo real com WebSocket/STOMP

**Status:** Recomendada

**Contexto:** Todos devem ver mudanças ao mesmo tempo.

**Decisão:** Comandos por REST; eventos do servidor por WebSocket com broker simples em memória. Alternativas: SSE (só servidor → cliente, mais simples) e polling (mais atraso e requisições).

**Justificativa:** Integração nativa no Spring e tópicos por sala.

**Consequências:** Exige reconexão e autorização de assinatura; o broker em memória limita a uma instância.

## DEC-004 — Identidade sem conta

**Status:** Recomendada

**Contexto:** Convidados não criam conta.

**Decisão:** Token aleatório opaco por participante e apresentador, guardado no navegador; banco salva só o hash. Alternativa: JWT.

**Justificativa:** Simples de revogar ao remover alguém.

**Consequências:** Limpar o navegador perde a identidade.

## DEC-005 — Servidor como fonte da verdade

**Status:** Recomendada

**Contexto:** Eventos podem se perder.

**Decisão:** Ao conectar ou reconectar, o cliente busca o estado completo; eventos apenas sinalizam mudanças.

**Justificativa:** Telas consistentes.

**Consequências:** Algumas requisições extras.

## DEC-006 — Base para reutilização

**Status:** Recomendada

**Contexto:** Outros eventos no futuro.

**Decisão:** Categorias são dados da sala, nunca fixas no código.

**Justificativa:** Permite modelos de premiação depois.

**Consequências:** Modelos salvos ficam fora da primeira versão.

## DEC-007 — Hospedagem

**Status:** Pendente

**Contexto:** Precisa suportar Java, PostgreSQL e WebSocket.

**Decisão:** A definir antes da SPEC-26.

**Justificativa:** Evita escolher sem conhecer o orçamento.

**Consequências:** Planos gratuitos podem hibernar e derrubar conexões.

