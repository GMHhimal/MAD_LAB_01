fun calculateCircle(radius: Double) {
    val pi = 3.14
    val circumference = 2 * pi * radius
    val area = pi * radius * radius

    println("Circumference = $circumference")
    println("Area = $area")
}


fun main() {
    print("Enter the radius: ")
    val radius = readln().toDouble()

    calculateCircle(radius)
}