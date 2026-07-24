abstract class Employee {
    abstract val name: String
    abstract val id: Int
    abstract fun calculateSalary(): Double
    abstract fun displayInfo()
}

class TemporaryStaff(
    override val name: String,
    override val id: Int,
    val hourlyRate: Double,
    val hoursWorked: Double
) : Employee() {
    override fun calculateSalary(): Double = hourlyRate * hoursWorked
    
    override fun displayInfo() {
        println("TemporaryStaff: $name (ID: $id)")
        println("Hourly Rate: $hourlyRate")
        println("Hours Worked: $hoursWorked")
        println("Salary: ${calculateSalary()}\n")
    }
    
    fun getContractEndDate(): String = "Contract ends in 3 months"
}

class PermanentStaff(
    override val name: String,
    override val id: Int,
    val baseSalary: Double,
    val department: String
) : Employee() {
    override fun calculateSalary(): Double = baseSalary * 1.1 // 10% bonus
    
    override fun displayInfo() {
        println("PermanentStaff: $name (ID: $id)")
        println("Department: $department")
        println("Base Salary: $baseSalary")
        println("Salary with bonus: ${calculateSalary()}\n")
    }
    
    fun getLeaveBalance(): Int = 20
}

fun main() {
    val tempStaff = TemporaryStaff("John Doe", 101, 25.0, 160.0)
    val permStaff = PermanentStaff("Jane Smith", 102, 5000.0, "Engineering")
    
    tempStaff.displayInfo()
    println("${tempStaff.getContractEndDate()}\n")
    
    permStaff.displayInfo()
    println("Leave Balance: ${permStaff.getLeaveBalance()} days")
}