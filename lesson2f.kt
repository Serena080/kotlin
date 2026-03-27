// fun main() {
     
     

//      val number = 0

//      if(number > 0){

//           println("The number is positive")

//      }

//      else if (number == 0){
//           println("The number is zero")
//      }

//      else{
//           println("The number is negative")
//      }
     
// }

fun main() {

     val number = 0

     when (number){

          number > 0 -> println("The number is positive")
          number == 0 -> println("The number is zero")
          else ->  println("The number is negative")  
     }
     
}