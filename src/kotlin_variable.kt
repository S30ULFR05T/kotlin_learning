// To create a variable, we use var or val, and assign values to it with the (=) sign.

// syntax:
// var variableName = value
// val variableName = value

// variables declared with the var keyword can be changed and modified.
// variable declared with the val keyword can't be changed and modified (just like const).

fun main() {
    var name = "Suraj"
    val birthYear = 2000

    println(name)
    println(birthYear)

    name = "Sandeep"    // name value is changed here
    println(name)

//    birthYear = 2003  // error: val can't be reassigned
//    println(birthYear)
}