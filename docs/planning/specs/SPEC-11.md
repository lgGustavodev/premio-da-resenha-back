# SPEC-11 — Infraestrutura de tempo real

## Status
Planejada.

## Objetivo
Criar o canal de eventos.

## Escopo
- WebSocket com STOMP.
- Autenticação na conexão.
- Tópico por sala.
- Formato de evento.
- Serviço no angular.

## Dependências
SPEC-07.

## Resultado esperado
Cliente autenticado recebe eventos só da sua sala.

## Critérios de aceite
- [ ] Conexão sem token é recusada.
- [ ] Assinar outra sala é recusado.
- [ ] Clientes não publicam eventos nos tópicos.

## Pendências
Confirmar DEC-003.
