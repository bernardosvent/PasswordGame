# 🏆 Copa do Mundo: Password Game (Kotlin)

Um motor de validação de senhas dinâmico e interativo no terminal, inspirado no caos e na lógica do clássico [The Password Game](https://neal.fun/password-game/), mas com uma temática totalmente voltada para a **Copa do Mundo**.

O utilizador é desafiado a criar uma "senha absoluta" que atenda a requisitos históricos, matemáticos e de formatação que entram em conflito entre si (o famoso "Efeito Borboleta").

## 🎯 Objetivo do Projeto
Demonstrar a aplicação prática de conceitos fundamentais e avançados de Kotlin:
* **Orientação a Objetos (POO):** Encapsulamento de regras utilizando `data class`.
* **Programação Funcional:** Uso intensivo de Lambdas e Higher-Order Functions (`filter`, `sumOf`, `count`).
* **Manipulação de Strings & Regex:** Validações complexas de padrões de texto e contagem de caracteres.
* **Lógica Algorítmica:** Implementação de funções matemáticas auxiliares (ex: validação de números primos).

## 🚀 Como Executar

### Pré-requisitos
* [JDK (Java Development Kit)](https://www.oracle.com/java/technologies/downloads/) instalado (versão 8 ou superior).
* IDE recomendada: [IntelliJ IDEA](https://www.jetbrains.com/idea/) (Community ou Ultimate).

### Passos
1. Clone este repositório:
   ```bash
   git clone [https://github.com/SEU_USUARIO/nome-do-repositorio.git](https://github.com/SEU_USUARIO/nome-do-repositorio.git)
Abra o projeto no IntelliJ IDEA.

Navegue até o ficheiro principal (src/Main.kt).

Clique no ícone de "Play" (Run) ao lado da função main, ou execute o atalho Shift + F10.

Interaja com o jogo diretamente no console da IDE.

🧩 Mecânica do Jogo
O sistema processa uma lista centralizada de objetos Requisito. A validação ocorre de forma sequencial:

O jogo analisa a senha inserida.

O processamento é interrompido no primeiro erro encontrado (foco na experiência do utilizador).

O jogador recebe feedback sobre o que falhou, além de um painel de "debug" contendo o tamanho atual da senha, a soma dos dígitos numéricos e a contagem de letras específicas para auxiliar nos desafios matemáticos.

⚠️ Alerta de Spoiler: Algumas das Regras
Conhecimento histórico de Copas (Bolas, Artilheiros, Mascotes).

A soma de todos os algarismos numéricos da string deve resultar em um valor exato.

Limitações estritas de caracteres específicos (ex: a letra 'A' só pode aparecer exatamente 4 vezes).

O tamanho total da string final deve ser obrigatoriamente um número Primo.

🛠 Tecnologias Utilizadas
Linguagem: Kotlin

Paradigma: Funcional / Orientado a Objetos

Desenvolvido com ⚽ e ☕.
