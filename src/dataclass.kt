//Dataclass-a special class for holding data
data class User(
    val name: String,
    val age: Int,
    val email: String,
    val ID: Int
){
    //method
    fun displayData(){
        println("Name: $name , Age: $age, Email: $email, ID: $ID")
    }
}
fun main(){
    //create an object
    val user1=User(
        ID =22545645,
        name="Jack",
        age=20,
        email="langat@gmail.com"

    )
    val user2=User(
        ID=52528978,
        name="Loreen",
        age=30,
        email="loreen@gmail.com",
    )
    print(user1)
    print(user2)
    //calling the displayData
    user1.displayData()
    user2.displayData()
}