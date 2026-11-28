import kotlin.math.*

fun questao141(n1Init: String, p1Init: Int, n2Init: String, p2Init: Int, n3Init: String, p3Init: Int) {
    var n1 = n1Init; var p1 = p1Init
    var n2 = n2Init; var p2 = p2Init
    var n3 = n3Init; var p3 = p3Init

    if (p1 < p2) {
        val auxP = p1; p1 = p2; p2 = auxP
        val auxN = n1; n1 = n2; n2 = auxN
    }
    if (p1 < p3) {
        val auxP = p1; p1 = p3; p3 = auxP
        val auxN = n1; n1 = n3; n3 = auxN
    }
    if (p2 < p3) {
        val auxP = p2; p2 = p3; p3 = auxP
        val auxN = n2; n2 = n3; n3 = auxN
    }

    println("VENCEDOR: $n1 - $p1 pontos")
    println("SEGUNDO COLOCADO: $n2 - $p2 pontos")
    println("TERCEIRO COLOCADO: $n3 - $p3 pontos")
}

fun questao142(p1Init: Int, p2Init: Int, p3Init: Int) {
    val ordenados = listOf(p1Init, p2Init, p3Init).sortedDescending()
    println("Pontos em ordem decrescente: ${ordenados.joinToString(", ")}")
    val soma = ordenados.sum()
    if (soma > 100) {
        println("Media = " + String.format("%.2f", soma / 3.0))
    } else {
        println("Equipe desclassificada!")
    }
}

fun questao143(pal: String) {
    val tam = pal.length
    if (tam % 2 == 0) {
        val meioDir = tam / 2
        val meioEsq = meioDir - 1
        val digrafo = "${pal[meioEsq]}${pal[meioDir]}"
        if (digrafo == "rr" || digrafo == "ss") {
            println("E rr OU ss")
        } else {
            println("NAO E rr OU ss")
        }
    } else {
        val meio = pal[tam / 2]
        if (meio in listOf('a', 'e', 'i', 'o', 'u')) {
            println("E VOGAL")
        } else {
            println("NAO E VOGAL")
        }
    }
}

fun questao144(saldoMedio: Double) {
    val credito = when {
        saldoMedio <= 500.0 -> 0.0
        saldoMedio <= 1000.0 -> saldoMedio * 0.30
        saldoMedio <= 3000.0 -> saldoMedio * 0.40
        else -> saldoMedio * 0.50
    }
    if (credito != 0.0) {
        println("Como seu saldo era de: $saldoMedio, seu credito sera de: $credito")
    } else {
        println("Como seu saldo era de: $saldoMedio, voce nao tera nenhum credito")
    }
}

fun questao145(livro: String, tipo: String) {
    val dias = when (tipo.lowercase()) {
        "professor" -> 10
        "aluno" -> 3
        else -> 0
    }
    if (dias == 0) {
        println("Tipo de usuario desconhecido")
    } else {
        println("Nome do livro: $livro")
        println("Tipo de usuario: $tipo")
        println("Total de dias: $dias")
    }
}

fun questao146(percurso: Double, tipo: String) {
    val consumo = when (tipo.uppercase()) {
        "C" -> percurso / 12.0
        "B" -> percurso / 9.0
        "A" -> percurso / 8.0
        else -> 0.0
    }
    if (consumo != 0.0) {
        println("Consumo estimado em litros: " + String.format("%.2f", consumo))
    } else {
        println("Modelo inexistente")
    }
}

fun questao147(opPrato: Int, opSobremesa: Int, opBebida: Int) {
    var calorias = 0
    calorias += when (opPrato) { 1 -> 180; 2 -> 230; 3 -> 250; 4 -> 350; else -> 0 }
    calorias += when (opSobremesa) { 1 -> 75; 2 -> 110; 3 -> 170; 4 -> 200; else -> 0 }
    calorias += when (opBebida) { 1 -> 20; 2 -> 70; 3 -> 100; 4 -> 65; else -> 0 }
    println("Total de calorias: $calorias")
}

fun questao148(destino: Int, idaEVolta: Int) {
    val preco = when (destino) {
        1 -> if (idaEVolta == 1) "R$ 500,00" else "R$ 900,00"
        2 -> if (idaEVolta == 1) "R$ 350,00" else "R$ 650,00"
        3 -> if (idaEVolta == 1) "R$ 350,00" else "R$ 600,00"
        4 -> if (idaEVolta == 1) "R$ 300,00" else "R$ 550,00"
        else -> null
    }
    if (preco != null) println("O valor da passagem e: $preco") else println("Opcao Inexistente")
}

fun questao149(nomeProduto: String, valorCompra: Double) {
    val valorVenda = when {
        valorCompra < 10.0 -> valorCompra * 1.70
        valorCompra < 30.0 -> valorCompra * 1.50
        valorCompra < 50.0 -> valorCompra * 1.40
        else -> valorCompra * 1.30
    }
    println("$nomeProduto sera vendido por R$ " + String.format("%.2f", valorVenda))
}

fun questao150(ang: Double) {
    val rang = ang * Math.PI / 180.0
    if ((rang > Math.PI / 2 && rang <= Math.PI) || (rang > 3 * Math.PI / 2 && rang <= 2 * Math.PI)) {
        println("seno: ${sin(rang)}")
    } else {
        println("co-seno: ${cos(rang)}")
    }
}
