fun main() {
    println("This is kotlin syntax file")
    valVariable()   //mandatory to call the function to run
}

// This fun keyword is used to declare a function in Kotlin. A function is a reusable block of code that performs a specific task.
// In above code, main() is the name of the function. The main function is the entry point of a Kotlin program, where the execution starts.
// The parentheses () after the function name indicate that this function does not take any parameters.
// The curly braces {} enclose the body of the function, which contains the code that will be executed when the function is called.
// In this case, the body of the main function contains a single statement: println("This is kotlin syntax file").
// The println function is a built-in function in Kotlin that prints the specified message to the standard output (usually the console) followed by a new line.
// The message being printed in this case is "This is kotlin syntax file".

fun valVariable() {
    val name: String = "Suraj"
    println("Hello" + name)
    println("Hello, $name!")
}

// If the comment the main(), the code will not run. and other functions will be not readable by compiler.

// When you "run" a program, the Kotlin Native runtime needs to know where to start executing.
// Unlike a script, compiled programs can have thousands of classes and functions --  so the runtime needs a single, well-defined entry point.
// That's why Kotlin defines main() as the entry function.