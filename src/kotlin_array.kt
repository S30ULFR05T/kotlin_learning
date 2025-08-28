fun main() {
//    var array1 = [1, 2, 3, 4, 5]
    var array2 = arrayOf(1, 2, 3, 4, 5)

//    println(array1)
//    println(array2)
    for (x in array2) {
        println(x)
    }
    println(array2[3])
    println(array2.size)    // length of array

    for (nums in 5..15) {   // .. is called range in kotlin which include starting value and ending value
        println(nums)
    }
}