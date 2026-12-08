fun main(){
    /*
    lambda expression is an anonymous function-function without a name
    enclose it within {} body->
     */
    //body code follows->
    val addTwoNumbers={a:Int,b:Int->a+b}
    //calling
    println(addTwoNumbers(20,35))
    //lambda expression that displays hello kotlin
    val greet={println("Hello Kotlin!")}
    //calling
    greet()
}
