import kotlin.math.*

fun questao121(n1: Int, n2: Int, n3: Int, n4: Int, n5: Int) {
    if (n1 != n2 && n1 != n3 && n1 != n4 && n1 != n5 &&
        n2 != n3 && n2 != n4 && n2 != n5 &&
        n3 != n4 && n3 != n5 && n4 != n5) {
        
        var maior: Int
        var menor: Int
        if (n1 > n2) { maior = n1; menor = n2 } else { maior = n2; menor = n1 }
        
        if (n3 > maior) maior = n3 else if (n3 < menor) menor = n3
        if (n4 > maior) maior = n4 else if (n4 < menor) menor = n4
        if (n5 > maior) maior = n5 else if (n5 < menor) menor = n5
        
        println("Maior = $maior")
        println("Menor = $menor")
    } else {
        println("Os valores devem ser diferentes")
    }
}

fun questao122(a: Double, b: Double, c: Double) {
    if (a < b + c && b < a + c && c < a + b) {
        println("Podem ser lados de um triangulo")
    } else {
        println("Nao podem ser lados de um triangulo")
    }
}

fun questao123(a: Double, b: Double, c: Double) {
    if (a < b + c && b < a + c && c < a + b) {
        if (a == b && a == c) {
            println("Triangulo equilatero")
        } else if (a == b || a == c || b == c) {
            println("Triangulo isosceles")
        } else {
            println("Triangulo escaleno")
        }
    } else {
        println("As medidas nao formam um triangulo")
    }
}

fun questao124(a: Double, b: Double, c: Double) {
    if (a < b + c && b < a + c && c < a + b) {
        val maior: Double
        val lados: Double
        if (a > b && a > c) {
            maior = a.pow(2.0)
            lados = b.pow(2.0) + c.pow(2.0)
        } else if (b > c) {
            maior = b.pow(2.0)
            lados = a.pow(2.0) + c.pow(2.0)
        } else {
            maior = c.pow(2.0)
            lados = a.pow(2.0) + b.pow(2.0)
        }

        when {
            maior == lados -> println("Triangulo Retangulo")
            maior > lados -> println("Triangulo Obtusangulo")
            else -> println("Triangulo Acutangulo")
        }
    } else {
        println("As medidas nao formam um triangulo")
    }
}

fun questao125(idade: Int) {
    when {
        idade >= 65 -> println("maior de 65")
        idade >= 18 -> println("maior de idade")
        else -> println("menor de idade")
    }
}

fun questao126(x: Double) {
    when {
        x == 5.0 -> println("O numero e o 5")
        x == 200.0 -> println("O numero e o 200")
        x == 400.0 -> println("O numero e o 400")
        x in 500.0..1000.0 -> println("Intervalo 500-1000")
        else -> println("Fora do escopo")
    }
}

fun questao127(nome: String, nota1: Double, nota2: Double) {
    val media = (nota1 + nota2) / 2.0
    val status = when {
        media >= 7.0 -> "AP"
        media < 3.0 -> "RP"
        else -> "PF"
    }
    println("$nome - Nota 1: $nota1 | Nota 2: $nota2 | Media: $media | Situacao: $status")
}

fun questao128(verbo: String) {
    val ultima = verbo.lastOrNull()?.lowercaseChar()
    if (ultima == 'r' && verbo.length >= 2) {
        when (verbo[verbo.length - 2].lowercaseChar()) {
            'a' -> println("1a conjugacao")
            'e', 'o' -> println("2a conjugacao")
            'i' -> println("3a conjugacao")
            else -> println("nao existe verbo com terminacao ur")
        }
    } else {
        println("nao e um verbo no infinitivo")
    }
}

fun questao129(salario: Double) {
    val desconto = when {
        salario <= 600.0 -> 0.0
        salario <= 1200.0 -> salario * 0.20
        salario <= 2000.0 -> salario * 0.25
        else -> salario * 0.30
    }
    println("desconto: $desconto")
}

fun questao130(valor: Double) {
    val venda = if (valor < 20.0) valor * 1.45 else valor * 1.30
    println("Valor de venda: $venda")
}
