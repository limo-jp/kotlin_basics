//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    // 1.Printing
    println("=== KOTLIN BASICS ===")

    // 2.Variables (val= read-only/constant, var= mutable/changeable) & Data Types
    val institution: String = "eMobilis"
    val cohortYear: Int = 2026
    val passMark: Double = 50.0
    val isEnrolled: Boolean = true
    val gradeLetter: Char = 'A'
    println("Institution: $institution | Year: $cohortYear | Enrolled: $isEnrolled")

    // 3. Operators (Arithmetic,  Comparison, Logical)
    val catScore = 24
    val examScore = 58
    val totalScore = catScore + examScore          // Addition (+)
    val averageScore = totalScore / 2.0           // Division (/)
    val bonusPoints = totalScore % 5             //  Modulus/Remainder (%)

    val passed = totalScore >= passMark && isEnrolled // Comparison (>=) & Logical AND (&&)

    println("Total: $totalScore | Average: $averageScore | Remainder: $bonusPoints")
    println("Passed ($gradeLetter): $passed")
}