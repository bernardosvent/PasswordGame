// 1. Definição da Data Class
data class Requisito(
    val mensagemErro: String,
    val validacao: (String) -> Boolean
)

// Função auxiliar matemática para a Regra 11
fun isPrimo(numero: Int): Boolean {
    if (numero <= 1) return false
    for (i in 2 until numero) {
        if (numero % i == 0) return false
    }
    return true
}

fun main() {
    val listaDeRegras = listOf(
        // --- REGRAS DE BASE ---
        Requisito("Regra 1: A senha deve OBRIGATORIAMENTE começar com o nome da bola da Copa de 2010.") {
            it.lowercase().startsWith("jabulani")
        },
        Requisito("Regra 2: A sua senha deve conter o país pentacampeão mundial.") {
            it.contains("brasil", ignoreCase = true)
        },
        Requisito("Regra 3: Inclua o ano em que o Brasil ganhou o Penta.") {
            it.contains("2002")
        },
        Requisito("Regra 4: A Copa de 2026 terá mais seleções. Inclua o número de participantes.") {
            it.contains("48")
        },
        Requisito("Regra 5: Inclua o sobrenome do maior artilheiro da história das Copas masculinas.") {
            it.contains("klose", ignoreCase = true)
        },
        Requisito("Regra 6: Inclua o nome do mascote da Copa de 2014, mas escrito de trás para frente.") {
            it.contains("oceluf", ignoreCase = true)
        },
        Requisito("Regra 7: A sua senha não pode conter nenhum espaço em branco.") {
            !it.contains(" ")
        },

        // --- NOVAS REGRAS DE ALTA COMPLEXIDADE ---

        Requisito("Regra 8: A sigla da tecnologia de vídeo 'VAR' deve estar presente (em MAIÚSCULAS), e o caractere imediatamente a seguir tem de ser um número ÍMPAR.") {
            // Usa Expressão Regular para encontrar "VAR" seguido de 1, 3, 5, 7 ou 9
            Regex("VAR[13579]").containsMatchIn(it)
        },
        Requisito("Regra 9: Inclua o número de títulos mundiais da Argentina em algarismos romanos maiúsculos.") {
            it.contains("III")
        },
        Requisito("Regra 10: A letra 'A' (maiúscula ou minúscula) deve aparecer EXATAMENTE 4 vezes na senha inteira.") {
            // Conta quantas vezes a letra 'a' aparece na string
            it.count { char -> char.equals('a', ignoreCase = true) } == 4
        },
        Requisito("Regra 11: A soma de TODOS os algarismos numéricos presentes na senha deve ser exatamente 17 (idade com que Pelé ganhou a sua primeira Copa).") {
            // Soma todos os dígitos encontrados na string
            it.filter { char -> char.isDigit() }.sumOf { char -> char.digitToInt() } == 17
        },
        Requisito("Desafio Final: O tamanho total da sua senha (número de caracteres) deve ser um número PRIMO.") {
            isPrimo(it.length)
        }
    )

    var senhaAprovada = false

    println("⚽ BEM-VINDO AO QUIZ DA COPA DO MUNDO: MODO HARDCORE ⚽")
    println("Construa a senha definitiva respondendo aos desafios. Cuidado com o Efeito Borboleta!")

    do {
        println("\nDigite sua senha:")
        val entrada = readlnOrNull() ?: ""

        var erroEncontrado: String? = null

        for (regra in listaDeRegras) {
            if (!regra.validacao(entrada)) {
                erroEncontrado = regra.mensagemErro
                break
            }
        }

        if (erroEncontrado != null) {
            println("❌ FALTA(U): $erroEncontrado \n[Tamanho atual: ${entrada.length} | Soma dos dígitos: ${entrada.filter { it.isDigit() }.sumOf { it.digitToInt() }} | Letras 'A': ${entrada.count { it.equals('a', ignoreCase = true) }}]")
        } else {
            println("🏆 GOOOOOL ABSOLUTO! Você hackeou a Copa do Mundo!")
            senhaAprovada = true
        }
    } while (!senhaAprovada)
}