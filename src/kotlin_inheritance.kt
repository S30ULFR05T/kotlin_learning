// Superclass
// Superclass is made using open keyword in front of class keyword
open class Grandfather {
    var propertySize = 200
}

// Subclass
class Father: Grandfather() {
    fun myFunction() {
        println(propertySize)   // accessing value of super class
        propertySize = 500
        println(propertySize)   // accessing modified value
    }
}

// Object of Subclass and call myFunction
fun main() {
    val myObject = Father()
    myObject.myFunction()
}
