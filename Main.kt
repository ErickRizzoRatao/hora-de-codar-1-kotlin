//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val nome_do_carro = "Civic"
    println("Nome do carro é: $nome_do_carro")

    println("Digite seu nome:")
    val nome = readLine()

    println("Olá, $nome")

    println("Digite sua idade:")
    val idade = readLine()

    println("Olá, seu nome é $nome, sua idade é $idade")


    // Retângulo
    println("Descubra a base do retângulo:")
    val baseRetangulo = readLine()!!.toDouble()

    println("Digite a altura:")
    val alturaRetangulo = readLine()!!.toDouble()

    val areaRetangulo = baseRetangulo * alturaRetangulo
    println("Área do retângulo: $areaRetangulo")


    // Quadrado
    println("Descubra o lado do quadrado:")
    val lado = readLine()!!.toDouble()

    val areaQuadrado = lado * lado
    println("Área do quadrado: $areaQuadrado")


    // Losango
    println("Digite a diagonal maior:")
    val dMaior = readLine()!!.toDouble()

    println("Digite a diagonal menor:")
    val dMenor = readLine()!!.toDouble()

    val areaLosango = (dMaior * dMenor) / 2
    println("Área do losango: $areaLosango")


    // Triângulo
    println("Digite a base do triângulo:")
    val baseTriangulo = readLine()!!.toDouble()

    println("Digite a altura do triângulo:")
    val alturaTriangulo = readLine()!!.toDouble()

    val areaTriangulo = (baseTriangulo * alturaTriangulo) / 2
    println("Área do triângulo: $areaTriangulo")


    // Círculo
    println("Digite o raio:")
    val raio = readLine()!!.toDouble()

    val areaCirculo = Math.PI * raio * raio
    println("Área do círculo: $areaCirculo")
}