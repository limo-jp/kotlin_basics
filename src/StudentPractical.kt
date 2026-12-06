// Function that uses conditional statements (if / else if / else)
fun calculateGrade(marks: Double): String {
    return if (marks >= 80) {
        "A (Distinction)"
    } else if (marks >= 65) {
        "B (Credit)"
    } else if (marks >= 50) {
        "C (Pass)"
    } else {
        "F (Fail)"
    }
}

// Student Class with properties and a member function (method)
class Student(
    val name: String,
    val admissionNo: String,
    val course: String,
    var marks: Double
) {
    fun displayProfile() {
        val grade = calculateGrade(marks)
        println("Name: $name | Adm: $admissionNo | Course: $course | Marks: $marks | Grade: $grade")
    }

    fun hasPassed(): Boolean {
        return marks >= 50.0
    }
}

fun main() {
    println("=== STUDENT PRACTICAL ===")

    // Instantiating Student objects
    val student1 = Student("Purity Limo", "MIT-001", "Mobile Software Development", 86.5)
    val student2 = Student("Brian Kamau", "MIT-002", "Full Stack Development", 68.0)
    val student3 = Student("Faith Wanjiku", "MIT-003", "Cybersecurity", 44.0)

    // Calling methods on the objects
    student1.displayProfile()
    student2.displayProfile()
    student3.displayProfile()

    // Conditional check using an object's method
    if (student1.hasPassed()) {
        println("\nStatus: ${student1.name} is eligible for certification.")
    }
}