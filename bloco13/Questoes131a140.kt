import kotlin.math.*

fun questao131(nome: String) {
    val inicial = nome.firstOrNull()?.uppercaseChar()
    when (inicial) {
        in 'A'..'K' -> println("$nome - sala: 101")
        in 'L'..'N' -> println("$nome - sala: 102")
        in 'O'..'Z' -> println("$nome - sala: 103")
        else -> println("NOME INVALIDO")
    }
}

fun questao132(reais: Double, moeda: String, cotacao: Double) {
    when (moeda.lowercase()) {
        "f" -> println("Total de francos suicos: ${reais / cotacao}")
        "l" -> println("Total de libras esterlinas: ${reais / cotacao}")
        "d" -> println("Total de dolares: ${reais / cotacao}")
        "m" -> println("Total de marcos alemaes: ${reais / cotacao}")
        else -> println("moeda desconhecida")
    }
}

fun questao133(h: Double, sexo: String) {
    val peso = if (sexo.equals("M", ignoreCase = true)) {
        (72.7 * h) - 58.0
    } else {
        (62.1 * h) - 44.7
    }
    println("seu peso ideal: $peso")
}

fun questao134(idade: Int) {
    when {
        idade < 5 -> println("nao existe categoria para essa idade")
        idade <= 7 -> println("categoria Infantil A")
        idade <= 10 -> println("categoria Infantil B")
        idade <= 13 -> println("categoria Juvenil A")
        idade <= 17 -> println("categoria Juvenil B")
        else -> println("categoria Senior")
    }
}

fun questao135(idade: Int) {
    when {
        idade < 16 -> println("Nao eleitor")
        idade > 65 || idade in 16..17 -> println("Eleitor facultativo")
        else -> println("Eleitor obrigatorio")
    }
}

fun questao136(nome: String, idade: Int) {
    val valor = when {
        idade <= 10 -> "R$ 30,00"
        idade <= 29 -> "R$ 60,00"
        idade <= 45 -> "R$ 120,00"
        idade <= 59 -> "R$ 150,00"
        idade <= 65 -> "R$ 250,00"
        else -> "R$ 400,00"
    }
    println("$nome pagara $valor")
}

fun questao137(a: Double, b: Double, c: Double) {
    if (a == 0.0) {
        println("Nao e equacao do 2 grau")
    } else {
        val delta = b.pow(2.0) - 4 * a * c
        if (delta >= 0.0) {
            val raizDelta = sqrt(delta)
            val x1 = (-b + raizDelta) / (2 * a)
            val x2 = (-b - raizDelta) / (2 * a)
            println("X1 = $x1\t\tX2 = $x2")
        } else {
            println("Nao ha raizes reais")
        }
    }
}

fun questao138(num: Int) {
    val meses = listOf(
        "janeiro", "fevereiro", "marco", "abril", "maio", "junho",
        "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"
    )
    if (num in 1..12) {
        println(meses[num - 1])
    } else {
        println("nao existe mes correspondente")
    }
}

fun questao139(nome: String, eleitoresAptos: Int, votosMaisVotado: Int) {
    if (eleitoresAptos > 20000 && votosMaisVotado <= eleitoresAptos / 2) {
        println("$nome tera segundo turno")
    } else {
        println("$nome nao tera segundo turno")
    }
}

fun questao140(nome: String, valorConta: Double) {
    val inicial = nome.firstOrNull()?.uppercaseChar()
    if (inicial in listOf('A', 'D', 'M', 'S')) {
        println("$nome valor da conta com desconto: R$ " + String.format("%.2f", valorConta * 0.7))
    } else {
        println("Que pena. Nesta semana o desconto nao e para seu nome; mas continue nos prestigiando que sua vez chegara")
    }
}
