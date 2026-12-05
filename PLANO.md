# Plano de estudo: Java Completo (Udemy), seção 15 até os projetos

## Meta e disponibilidade

- Sexta, 04/12/2026: sessão curta de preparação e revisão.
- A partir de sábado, 05/12: tentar concluir as seções 15 a 22 em 3 a 4 dias, até segunda (07/12) ou terça (08/12), conforme os outros compromissos.
- O plano original estima cerca de 13h30 de vídeo a 1,5× para S15 a S22, além da prática. Para tópicos já conhecidos, começar com 10 a 20 minutos de revisão e avançar quando conseguir explicar e aplicar o conceito.
- S23 (xadrez) é opcional após S22. S24 (MongoDB) e S25 (JavaFX legado) ficam para depois. Confirmar o status das aulas pendentes de S11 e S14 no checklist.

## Cronograma proposto

| Dia | Foco | Prática |
|---|---|---|
| Sex 04/12 | Revisar cadastro e preparar o treino de Git | Conferir o estado do projeto e escolher uma correção pequena para a primeira branch. |
| Sáb 05/12 | S15 a S19, com foco em lógica, estruturas de dados e Git | Corrigir e testar um fluxo do console. Praticar listas ou mapas e integrar a primeira branch. |
| Dom 06/12 | S20: SQL, MySQL e JDBC | Criar a tabela de titulares, consultar por CPF e tentar salvar e buscar um titular pelo Java. |
| Seg 07/12 | S21 e início de S22: JPA/Hibernate e Spring Boot | Mapear o titular para uma tabela e acompanhar uma operação da API até o banco. |
| Ter 08/12 | Concluir S22 ou retomar o ponto que ficou pendente | Testar uma rota de cadastro ou consulta e conferir o resultado no banco. |

Se o tempo apertar, priorizar um fluxo verificável do console ao MySQL e depois uma operação da API. Usar o checklist para registrar onde a revisão parou.

## Como estudar

A rotina de cada seção está em [../CLAUDE.md](../CLAUDE.md), na seção “Rotina por módulo”. Ao concluir uma aula ou funcionalidade, responder em voz alta a uma pergunta sobre o que estudou.

## Git e GitHub desde a primeira correção

O aluno digita os comandos e confere a saída. Antes de cada comando novo, explica o efeito esperado. Usar uma branch por correção ou funcionalidade, como cadastro de titular, abertura de conta ou transações.

1. Conferir a branch e as alterações com git status. Se o projeto ainda não tiver repositório, preparar primeiro o histórico local com uma branch main. Conferir quais arquivos entram no primeiro commit.
2. Voltar à main com git switch main. Quando a main já rastrear a branch remota no GitHub, atualizar com git pull --ff-only.
3. Criar uma branch a partir da main com git switch -c fix/cadastro-titular. Fazer a mudança, testar, revisar com git diff e criar um commit pequeno com git add e git commit.
4. Praticar a integração local voltando à main e usando git merge com o nome da branch. Na rodada pelo GitHub, publicar a branch, abrir um pull request, revisar as diferenças, fazer o merge no GitHub e atualizar a main local.
5. Conferir com git status e git log --oneline --graph --all. Explicar a diferença entre trazer mudanças da main remota e integrar a branch da funcionalidade.

## Checklist por seção

- [ ] S15 Trabalhando com arquivos
- [ ] S16 Interfaces
- [ ] S17 Generics, Set, Map
- [ ] S18 Programação funcional e lambda
- [ ] S19 Git e GitHub
- [ ] S20 JDBC
- [ ] S21 JPA / Hibernate
- [ ] S22 Spring Boot e JPA (projeto)
- [ ] S11 e S14 pendências (2 aulas cada)
- [ ] S23 Projeto xadrez (opcional)
