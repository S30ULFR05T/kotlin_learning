class car {
    var brand = ""
    var model = ""
    var year = 0;
}

// Car is an object
// Car has properties like brand, model, and year


fun main() {
    val c1 = car()
    c1.brand = "BMW"
    c1.model = "Mustang"
    c1.year = 2024

    val c2 = car()
    c2.brand = "Nothing"
    c2.model = "Something"
    c2.year = 2021

    println(c1.brand)
    println(c1.model)
    println(c1.year)
    
    println(c2.brand)
    println(c2.model)
    println(c2.year)
}