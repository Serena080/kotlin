fun main() {

     // The grading system

     val marks = 50

     if (marks < 30 && marks > 0){

          println("You failed")
     }

     else if (marks > 30 && marks <= 50){

          println("Average")
     }

     else if (marks > 50 && marks <= 70 ){

          println("Above average")
     }

     else{
          println("You passed")
     }
     
}