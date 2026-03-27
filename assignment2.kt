// 1. Using if statements or when statement, create a program to find if given year is leap or not

// fun main() {
//     print("Enter year: ")
//     val year = readLine()!!.toInt()

//     if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
//         println("Leap Year")
//     } else {
//         println("Not Leap Year")
//     }
// }


fun main() {
    val year = 2023

    when {
        (year % 400 == 0) -> println("$year is a Leap Year")
        (year % 4 == 0 && year % 100 != 0) -> println("$year is a Leap Year")
        else -> println("$year is Not a Leap Year")
    }
}


// 2. Using if statements check if a given number is ODD or Even

// fun main() {
//     print("Enter a number: ")
//     val number = readLine()!!.toInt()

//     if (number % 2 == 0) {
//         println("Even")
//     } else {
//         println("Odd")
//     }
// }