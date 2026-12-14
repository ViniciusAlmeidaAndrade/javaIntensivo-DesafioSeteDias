# Java Intensivo — Desafio Sete Dias

Exercícios de Java para praticar fundamentos de orientação a objetos e estruturas de dados por meio de pequenos programas de console.

[![Licença MIT](https://img.shields.io/badge/licen%C3%A7a-MIT-blue.svg)](LICENSE)

**Stack:** Java 21, Maven Wrapper, JUnit 5.

## Funcionalidades

- Simula operações de depósito, saque e consulta de saldo.
- Trabalha com produtos e reserva de estoque.
- Calcula descontos por tipo de cliente.
- Calcula média, maior nota e quantidade de aprovações.
- Modela pedidos com itens e exemplos de notificações polimórficas.
- Cadastra e busca produtos por SKU em um repositório em memória.

## Como rodar

Requisitos: Git e JDK 21. No Windows, abra o PowerShell:

```powershell
git clone https://github.com/ViniciusAlmeidaAndrade/javaIntensivo-DesafioSeteDias.git
cd javaIntensivo-DesafioSeteDias
.\mvnw.cmd test
```

Para compilar e executar um dos exemplos:

```powershell
.\mvnw.cmd package
java -cp target\classes "Dia1.OrientaçãoaObjetosDesdeOPrimeiroPrograma.Main"
```

Outros exemplos podem ser iniciados pelas classes `MainDia`, `MainBoletim`, `MainDia3`, `MainDia3_2` e `MainDia4`, em seus respectivos pacotes `Dia2`, `Dia3` e `Dia4`.

## Variáveis de ambiente

O projeto não utiliza variáveis de ambiente e não possui arquivo `.env.example`.

## Demo e documentação

Este projeto é composto por programas de console; não há demo hospedada, API HTTP ou documentação Swagger. Os exemplos podem ser executados localmente conforme as instruções acima.

## Estrutura e decisões

- `src/main/java/Dia1` a `src/main/java/Dia4`: exercícios organizados por dia e tema.
- `src/test/java`: testes automatizados correspondentes a parte dos exercícios.
- `pom.xml`: configura Java 21, dependência JUnit Jupiter e execução de testes com Surefire.
- `mvnw.cmd` e `.mvn/wrapper`: Maven Wrapper, para executar o build sem instalar Maven separadamente.

A organização por dia mantém cada tópico de estudo em seu próprio pacote. A estrutura padrão do Maven separa código de produção e testes, permitindo compilar e validar os exercícios com os comandos convencionais (`test` e `package`).

## Testes

Execute todos os testes com:

```powershell
.\mvnw.cmd test
```

## Limitações e próximos passos

- O conteúdo é didático e está em construção; não é uma aplicação pronta para produção.
- Os exemplos são independentes e não formam um serviço ou aplicação com interface.
- A cobertura automatizada não abrange todos os exercícios.
- Próximos passos: completar os testes unitários e configurar CI para executar `.\mvnw.cmd test` a cada alteração.

## Licença

Distribuído sob a licença MIT. Consulte [LICENSE](LICENSE).