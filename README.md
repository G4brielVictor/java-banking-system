# Java Banking System

Sistema bancário de estudo em Java. A aplicação começa no console, com cadastro de titulares e armazenamento em memória. O projeto acompanha a prática do curso de Java da Udemy, da seção 15 em diante, e tem como próximos passos persistência em MySQL e uma API HTTP com Spring Boot.

## Estado atual

| Área | O que existe no código |
|---|---|
| Titulares | O serviço cadastra, busca por CPF e atualiza dados de contato. O cadastro tem validação dos campos e verificação de CPF duplicado. |
| Contas | Há modelos de conta corrente e poupança e um repositório em memória com operações para salvar e buscar uma conta pelo número. A abertura de conta pelo console está pendente. |
| Transações | As contas já têm uma lista de movimentações. O modelo de transação e os tipos ainda estão em definição. |
| Banco de dados e API | MySQL, JDBC, JPA e a API Spring Boot estão previstos no plano de estudo. |

Os registros em memória duram apenas enquanto o programa está em execução.

## Como rodar

O projeto usa um JDK 11 ou superior. No VS Code, abra a pasta do projeto com o suporte a Java instalado e execute o método principal em [App.java](src/Revisao/application/App.java).

No PowerShell, a partir da raiz do projeto:

~~~powershell
$sources = Get-ChildItem -Path src -Recurse -Filter *.java -File
javac -encoding UTF-8 -d bin $sources.FullName
if ($LASTEXITCODE -eq 0) {
    java -cp bin Revisao.application.App
}
~~~

**Erro de compilação em aberto.** O compilador para na [validação do nome no cadastro](src/Revisao/application/ConsoleAccount.java#L87), onde uma chamada que retorna `void` aparece como condição de um `if`.

## Estrutura do código

| Pasta | Responsabilidade |
|---|---|
| [application](src/Revisao/application) | Inicialização e interação pelo console |
| [entities](src/Revisao/entities) e [enums](src/Revisao/enums) | Titulares, contas e transações |
| [service](src/Revisao/service) | Regras de cadastro, busca e atualização de titulares |
| [repository](src/Revisao/repository) | Armazenamento e consulta em memória |
| [util/validation](src/Revisao/util/validation) e [exceptions](src/Revisao/exceptions) | Validação de entradas e representação dos erros |

## Próximos passos

1. Corrigir a compilação e testar o cadastro no console com entradas válidas, inválidas e CPF repetido.
2. Integrar a abertura e a busca de contas ao console e definir as regras de conta corrente.
3. Implementar movimentações e consultar o histórico da conta.
4. Persistir titulares no MySQL com JDBC e acompanhar uma operação de cadastro ou consulta em uma API com Spring Boot e JPA.

O plano de estudo (`PLANO.md`, mantido só no computador) detalha as seções do curso, a revisão oral e a prática de Git. Cada correção ou funcionalidade é um exercício de branch, teste, commit e integração à `main`. O [Chiron](https://github.com/xDido/chiron) é uma ferramenta externa de apoio ao estudo.
