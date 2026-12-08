import kotlin.String

//class is a blueprint for creating objects
class Car(
    val brand:String,
    val color:String,
    val model:String,
    val year: Int
){
    //methods
    fun display_info(){
        println("The car is a $color, $year, $brand, $model")
    }
}
fun main(){
    //create an object
    val car1=Car(
        brand = "Nissan",
        color = "Blue",
        model = "Note",
        year = 2016
    )
    val car2=Car(
        brand = "Tesla",
        color = "Blue",
        model = "Roadster",
        year = 2027
    )
    //calling the display_info()
    car1.display_info()
    car2.display_info()
    //accessing properties
    println()

}