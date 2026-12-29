# SPEC-15 — Máquina de estados da premiação

## Status
Planejada.

## Objetivo
Controlar o andamento.

## Escopo
- Iniciar premiação.
- Abrir e encerrar votação.
- Avançar.
- Finalizar.
- Lista de elegíveis fixada na abertura.
- Eventos.

## Dependências
SPEC-11, SPEC-14.

## Resultado esperado
Transições válidas e sincronizadas.

## Critérios de aceite
- [ ] Transição inválida retorna 409.
- [ ] Só uma categoria ativa por vez.
- [ ] Início exige mínimo de participantes e 1 categoria.

## Pendências
P-04: mínimo de participantes.
