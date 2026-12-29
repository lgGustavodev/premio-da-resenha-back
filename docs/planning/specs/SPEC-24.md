# SPEC-24 — Segurança e ciclo de vida

## Status
Planejada.

## Objetivo
Proteger e limpar os dados.

## Escopo
- Limite de requisições na criação e entrada.
- Revisão de autorização.
- Expiração de salas.

## Dependências
SPEC-13, SPEC-22.

## Resultado esperado
Aplicação protegida contra abuso básico.

## Critérios de aceite
- [ ] Excesso de tentativas retorna 429.
- [ ] Salas expiradas são removidas.

## Pendências
P-08: prazo de retenção.
