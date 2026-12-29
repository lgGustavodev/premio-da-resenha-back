# SPEC-07 — Autenticação por token de sala

## Status
Planejada.

## Objetivo
Identificar apresentador e participante sem conta.

## Escopo
- Filtro que valida o token.
- Papéis apresentador e participante.
- Token restrito à própria sala.

## Dependências
SPEC-06.

## Resultado esperado
Rotas protegidas por papel.

## Critérios de aceite
- [ ] Sem token retorna 401.
- [ ] Participante em ação de apresentador recebe 403.
- [ ] Token de outra sala é recusado.

## Pendências
Nenhuma identificada até o momento.
