fun main() {

// Kotlin If

//if (condition) {
    // block of code to be executed if the condition is true
//}

    if (20 > 18) {
        println("20 is greater than 18")
    }


// Kotlin Else

//if (condition) {
    // block of code to be executed if the condition is true
//} else {
    // block of code to be executed if the condition is false
//}

    val time = 20
    if (time < 18) {
        println("Good day.")
    } else {
        println("Good evening.")
    }


// Kotlin ElIf

//if (condition1) {
    // block of code to be executed if condition1 is true
//} else if (condition2) {
    // block of code to be executed if the condition1 is false and condition2 is true
//} else {
    // block of code to be executed if the condition1 is false and condition2 is false
//}

    val time2 = 22
    if (time2 < 10) {
        println("Good morning.")
    } else if (time2 < 20) {
        println("Good day.")
    } else {
        println("Good evening.")
    }


// Kotlin If..Else Expressions

    val time3 = 20
    val greeting = if (time3 < 18) {
        "Good day."
    } else {
        "Good evening."
    }
    println(greeting)

}