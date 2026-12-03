class Student(
    val name: String,
    val regNumber: String,
    var course: String,
    var gpa: Double
) {
    fun displayInfo() {
        println("Name: $name | Reg: $regNumber | Course: $course | GPA: $gpa")
    }
}

fun main() {
    val student1 = Student(
        name = "Amina Mwangi",
        regNumber = "E11/04512/25",
        course = "Agricultural Education and Extension",
        gpa = 3.75
    )

    val student2 = Student(
        name = "Brian Kiprop",
        regNumber = "E11/03891/25",
        course = "Computer Science",
        gpa = 3.40
    )

    student1.displayInfo()
    student2.displayInfo()

    // Modifying a mutable (`var`) property
    student2.gpa = 3.55
    student2.displayInfo()
}