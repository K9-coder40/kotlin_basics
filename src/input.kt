fun main() {
    //readln-gets user input as a string
    print("What is your name? ")
    var user_name=readln()
    println("Welcome $user_name")
    //a program that asks user to enter two
    //numbers and prints sum
    print("Enter first number: ")
    var num1=readln().toInt()
    print("Enter second number: ")
    var num2=readln().toInt()
    var sum=num1+num2
    println("The sum is $sum")
}