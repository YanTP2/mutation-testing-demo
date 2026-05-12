# Teste de Mutação com PITest

Projeto desenvolvido para a disciplina de Verificação e Validação de Software (PUCRS 2026/1).

O objetivo é demonstrar como o **teste de mutação** funciona na prática usando a ferramenta **PITest** com Java e JUnit 5.

## O que é teste de mutação?

Teste de mutação é uma técnica que avalia a **qualidade dos testes** que já existem no projeto. A ideia é simples: a ferramenta faz pequenas alterações no código (chamadas de mutações), como trocar um `>=` por `>` ou um `+` por `-`, e depois roda os testes pra ver se eles detectam essas mudanças.

- Se o teste **falha** com a mudança → o mutante foi **morto** (os testes são bons)
- Se o teste **passa** mesmo com a mudança → o mutante **sobreviveu** (os testes têm uma falha)

No final, o PITest calcula o **Mutation Score**: a porcentagem de mutantes que foram mortos. Quanto maior, melhor a suíte de testes.

## Estrutura do projeto

```
mutation-testing-demo/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/exemplo/
    │   └── GerenciadorDeNotas.java      ← código de produção
    └── test/java/com/exemplo/
        └── GerenciadorDeNotasTest.java   ← testes unitários
```

O `GerenciadorDeNotas.java` tem métodos para classificar notas, calcular média ponderada, verificar aprovação e gerar estatísticas de uma turma.

## Pré-requisitos

- Java 17 ou superior
- Maven 3.8 ou superior

## Como executar

**Rodar os testes unitários:**
```bash
mvn test
```

**Rodar o teste de mutação com PITest:**
```bash
mvn test-compile org.pitest:pitest-maven:mutationCoverage
```

O relatório HTML é gerado em `target/pit-reports/index.html`. Basta abrir no navegador pra ver os resultados detalhados.

## Resultados

O projeto foi feito em duas fases pra mostrar a diferença entre testes fracos e testes fortes:

| | Fase 1 (testes fracos) | Fase 2 (testes fortes) |
|---|---|---|
| Quantidade de testes | 12 | 42 |
| Mutantes gerados | 56 | 56 |
| Mutantes mortos | 43 | 56 |
| Mutation Score | 77% | 100% |

Na Fase 1, os testes tinham boa cobertura de linha mas não testavam valores limite. Por exemplo, testavam `classificar(9.5)` mas não `classificar(9.0)`. Isso fazia com que mutantes que trocam `>=` por `>` sobrevivessem.

Na Fase 2, adicionamos testes nos valores exatos dos limites e o mutation score subiu para 100%.

## Referências

DEMILLO, R. A.; LIPTON, R. J.; SAYWARD, F. G. Hints on Test Data Selection: Help for the Practicing Programmer. **Computer**, v. 11, n. 4, p. 34-41, 1978. Disponível em: https://ieeexplore.ieee.org/document/1646911.

PITEST. PIT Mutation Testing. Disponível em: https://pitest.org/.

ANICHE, M. **Effective Software Testing**: a developer's guide. Shelter Island: Manning, 2022.
