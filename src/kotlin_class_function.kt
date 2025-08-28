class CarTwo(var brand: String, var model: String) {
    fun drive () {
        println("Started Function")
    }

    fun speed(maxSpeed: Int) {
        println("Max Speed is: " + maxSpeed)
    }
}

fun main() {
    val c1 = CarTwo("Something", "Nothing")
    c1.drive()
    c1.speed(200)
}