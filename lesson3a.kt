fun main() {

     // FOR loop -> It is used to execute a block of code /statement a number of times until a condition is met

     for(number in 1..10){
          println("The count is: $number")
     }

     println("++++++++++++++++++++++++++++++++++++++++++++++++++++")


     // Create a for loop that is able to print from 50 to 65

     for(number in 50..65){
          println("The count is :$number")
     }

     println("++++++++++++++++++++++++++++++++++++++++++++++++++++")


     // research on how to increment on the for loop by use of steps

     
    for (x in 20..40 step 2) {
        println(x)
    }

     println("++++++++++++++++++++++++++++++++++++++++++++++++++++")




     //     Below we define the odd numbers in the above range

      for (x in 20..40 ) {

          if (x % 2 == 0) {
        println("$x -Even")
       } 
       else {
        println("$x -Odd")
     }
        
    }

     println("++++++++++++++++++++++++++++++++++++++++++++++++++++")

     // By use of a for loop,generate the multiplication table for 5 from 1 to 5

     

     for(y in 1..5){
          val mult = y * 5
          println("5 * $y = $mult")
          
     }

     println("++++++++++++++++++++++++++++++++++++++++++++++++++++")



     // Create a program that is able to find the factorial of number 5 

     
      val y = 5
    var factorial = 1
    for (i in 1..5) {
        factorial * i

        println("$factorial")
    }
    println("Factorial of $y is $factorial")

     





     
}