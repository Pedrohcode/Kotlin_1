//EX-1Escreva um programa que crie uma variável chamada "nome_do_carro" e atribua-a um valor "Fusca". Exiba-a ao usuário.fun main() {
    
val nome_do_carro = "Fusca"
    println("O nome do seu carro é:" + nome_do_carro)
}

-----------------------------------------------------------------------------------------------------------------------------

EX-2//Escreva um programa em que o usuário informe o seu nome e exiba a mensagem "Olá, [NomeDoUsuario]"
fun main() {
val name  = "Mario"
    println("Olá tudo bem com você " + name + "?")
}
------------------------------------------------------------------------------------------------------------------------------

EX-3//Escreva um programa em que o usuário informe o seu nome e em seguida o programa perguntará a idade do usuário.

// Agora o programa deve exibir a mensagem "Olá, [NomeDoUsuario], sua idade é [idade]".

fun main() {

println("Qual é o seu nome?")

    val nome = readLine()!!

    println("Olá, $nome!")

    println("Qual é sua idade?")

    val idade = readLine()!!.toInt()

    println("Você tem, $idade" + " anos ")

}
 
EX-1fun main() {

    val nome_do_carro = "Fusca"

    println("O nome do seu carro é:" + nome_do_carro)

}

------------------------------------------------------------------------------------------------------------------------------


fun main() {
    /*Considerando a figura abaixo, escreva um programa para
    cada forma que calcule e exiba em tela cada uma de suas
    respectivas áreas. O usuário irá informar os valores de cada variável.*/

    var opcao = ""

    println("CALCULE ÁREA!")
    println("Digite o número correspondente a área da figura geométrica:")
    println("1- Retângulo")
    println("2- Quadrado")
    println("3- Losango")
    println("4- Trapézio")
    println("5- Paralelograma")
    println("6- Triângulo")
    println("7- Círculo")
    opcao = readLine()!!


    if (opcao == "1"){
        //variaveis
        var base : Int
        var altura : Int
        var resultado : Int

        println("Digite a base:")
        base = readLine()!!.toInt()

        println("Digite a altura:")
        altura = readLine()!!.toInt()

        resultado = base * altura

        println("A área do seu retâgulo é $resultado")
    }

    else if (opcao == "2"){
        //variaveis
        var ladoA : Int
        var ladoB : Int
        var resultado : Int

        println("Digite um lado:")
        ladoA = readLine()!!.toInt()

        println("Digite outro lado:")
        ladoB = readLine()!!.toInt()

        resultado = ladoA * ladoB

        println("A área do seu quadrado é $resultado ²")
    }

    else if (opcao == "3"){
        //variaveis
        var diagonalM : Int
        var diagonalm : Int
        var resultado : Int

        print("Digite a diagonal Maior:")
        diagonalM = readLine()!!.toInt()

        print("Digite a diagonal menor:")
        diagonalm = readLine()!!.toInt()

        resultado = diagonalM * diagonalm / 2

        println("A área do seu losango é $resultado")
    }

    else if (opcao == "4"){
        //variaveis
        var baseM : Int
        var basem : Int
        var altura : Int
        var resultado : Int

        print("Digite a base maior:")
        baseM = readLine()!!.toInt()

        print("Digite a base menor:")
        basem = readLine()!!.toInt()

        print("Digite a altura:")
        altura = readLine()!!.toInt()

        resultado = baseM + basem * altura / 2

        println("A área do seu trapézio é $resultado")
    }

    else if (opcao == "5"){
        //variavies
        var base : Int
        var altura : Int
        var resultado : Int

        print("Digite a base:")
        base = readLine()!!.toInt()

        print("Digite a altura:")
        altura = readLine()!!.toInt()

        resultado = base * altura

        println("A área do seu paralelograma é $resultado")
    }

    else if (opcao == "6"){
        //variaveis
        var base : Int
        var altura : Int
        var resultado : Int

        print("Digite a base:")
        base = readLine()!!.toInt()

        print("Digite a altura:")
        altura = readLine()!!.toInt()

        resultado = base * altura / 2

        println("A área do seu triângulo é $resultado")
    }
    else if (opcao == "7"){
        var raio : Double
        var resultado : Double
        val pi = 3.14

        print("Digite a raio:")
        raio = readLine()!!.toDouble()

        resultado = (pi * (raio * raio))

        print("A área do seu circulo é $resultado")
    }
    //ERROR
    else{
        println("Número inválido! Tente novamente mais tarde!")
    }

}
 
