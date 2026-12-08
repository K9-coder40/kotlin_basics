fun main(){
    //arrays-are used to store multiple elements within a single variable
    val cars=arrayOf("Toyota","Hyundai","Nissan","Benz","BMW")
    println(cars.contentToString())
    //indexing[]
    //accessing elements in an array
    println(cars [0])
    println(cars[1])
    println(cars[2])
    println(cars[3])
    println(cars[4])
    //array size
    println(cars.size)
    //update an element
    cars[0]="BMW"
    println(cars.contentToString())
    //loop through an array
    for (car in cars){
        println(car)
    }
}