class CarOne(var brand: String, var model: String, var year: Int)

fun main() {
    val c1 = CarOne("Honda", "Civi", 2021)
    println(c1.brand)
    println(c1.model)
    println(c1.year)

    val c2 = CarOne("BMW", "M5", 2021)
    val c3 = CarOne("Nothing", "Something", 2053)
    println(c2)
    println(c3)
}