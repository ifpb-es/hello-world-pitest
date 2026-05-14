# Pitest - https://pitest.org/

1) Executar o teste de mutação:

```bash
./mvnw test-compile org.pitest:pitest-maven:mutationCoverage
```

2) Visualizar o relatório de mutação gerado em: `~/target/pit-reports/index.html`

# JaCoCo - http://www.eclemma.org/jacoco/

1) Relatório

1.1) Executar os seguintes alvos maven para geração do relatório:
```bash
./mvnw clean jacoco:prepare-agent package jacoco:report
```

1.2) Visualizar o relatório gerado em: `~target/site/jacoco/index.html`

2) Check:

2.1) Executar os seguintes alvos maven para verificação se atende às restrições:

```bash
./mvnw clean jacoco:prepare-agent package jacoco:check
```
