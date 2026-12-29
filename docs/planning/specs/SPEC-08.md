# SPEC-08 — API de entrada na sala

## Status
Planejada.

## Objetivo
Permitir entrada informando apenas o nome.

## Escopo
- Consultar sala pelo código.
- Entrar com nome.
- Emitir token.
- Listar participantes.

## Dependências
SPEC-07.

## Resultado esperado
Convidado entra e é identificado.

## Critérios de aceite
- [ ] Nome vazio ou repetido é recusado.
- [ ] Sala inexistente retorna 404.
- [ ] Sala finalizada não aceita entrada.

## Pendências
P-05: limite de participantes.
