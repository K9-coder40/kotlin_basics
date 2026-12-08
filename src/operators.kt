//Operators are used to perform operations on variables and values.
//The value is called an operand, while the operation (to be performed between the two operands) is defined by an operato
var sum1 = 100 + 50       // 150 (100 + 50)
fun main() {
    //arithmetic operators: +,-,*,/
   //'val'-cannot be modified(immutable-cannot be reassigned)
    val x=20
    println(x)
    //var-can be modified(mutable-can be reassigned)
    var y=50
    println(y)
    //reassign the variable
    y=78
    println(y)
    //explicit type declaration
    var fname:String="Langat"
    println(fname)


   //operators
    //arithmetic operators: +,-,*,/
    var a=50
    var b=10
    println("The sum of $a and $b is ${a+b}")
    //substraction
    println("The difference of $a and $b is ${a-b}")
    //multiplication
    println("The product of $a and $b is ${a*b}")
    //division/
    println(a/b)
    //modulus-the remainder of division %
    println("The remainder of division of $b and $a is ${b%a}")
    //increament ++
    println(++a)
    //decreament --
    println(--a)


    //assigment operators =,+=
    b+=5 //b=b+5
    println(b)
    //comparison operators <,>,==,>=,<=,!=


}