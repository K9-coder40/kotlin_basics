fun main() {
  /*
  for loop-iterates through a collection,range,string
    for(item in collection){
        code to execute on each item
    }
   */
    val courses=listOf("python", "Kotlin", "CSS")
    println(courses)
    for (course in courses) {
        println(course)
    }
    //loop through a range start ..stop 10-17
    for (x in 10..17) {
        println(x)
    }
    //loop through a range with step 1..10 step 2
    for (y in 1..10 step 2) {
        if (y==7)break //terminate
        println(y)
    }
}

