package Study

fun main() {
    println("Длина")
    val num1: Int = readlnOrNull()?. toInt() ?: 0
    println("Ширина")
    val num2: Int = readlnOrNull()?. toInt() ?: 0
    val perimetr = ((num1 + num2)*2)
    println("Периметр $perimetr")
    val square = (num1 * num2)
    println("Площадь $square")

}
fun main() {
    println("Количество")
    val number: Int? = readlnOrNull()?.toInt() ?: 0

    val score = when (number) {
        in 90..100 -> "A"
        in 75..89 -> "B"
        in 50..74 -> "C"
        in 30..49 -> "D"
        in 0..29 -> "E"
        else -> println("неверное значение")
    }
    println(score)
}
fun main() {
    print("Введите число: ")
    val num: Int = readln().toInt()
    for (i in 1..9)
        println("$i × $num = ${i * num}")
}
