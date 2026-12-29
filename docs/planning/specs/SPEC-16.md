# SPEC-16 — API de votação

## Status
Planejada.

## Objetivo
Registrar votos com segurança.

## Escopo
- Voto por categoria.
- Troca antes do encerramento.
- Restrição única no banco.
- Contador de quem já votou.

## Dependências
SPEC-15.

## Resultado esperado
Votos íntegros.

## Critérios de aceite
- [ ] Um voto válido por pessoa e categoria.
- [ ] Voto após encerramento é recusado.
- [ ] Voto em inelegível é recusado.
- [ ] Teste de concorrência passa.

## Pendências
P-02: autovoto.
