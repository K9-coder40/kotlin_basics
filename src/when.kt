fun main(){
    print("Enter a number to display day of the week: ")
    var num=readln().toIntOrNull() ?:0//elvis operator
   when(num){
   1 -> println("Today is Monday")
   2 ->println("Today is Tuesday")
   3 -> println("Today is Wednesday")
   4 -> println("Today is Thursday")
   5 -> println("Today is Friday")
   6 -> println("Today is Saturday")
   7 -> println("Today is Sunday")
   else -> println("Invalid input,enter a number between 1..7 ")
   }
    println("Enter marks to print grade: ")
    var marks = readln().toInt()
    when{
        marks in 90..100 ->println("Grade A")
        marks in 80..89->println("Grade B")
        marks in 70..79->println("Grade C")
        marks in 60..69->println("Grade D")
        else->println("Failed")
    }
}

fun printIn(string: String) {}
