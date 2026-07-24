fun greetings(name: String, age: Int) {
    println("Hello, $name!")
    
    if (age >= 18) {
        println("$name, you are eligible to apply for a driving license.")
    } else {
        println("$name, you are not eligible to apply for a driving license yet. You need to be at least 18 years old.")
    }
}

fun main() {
    print("Enter your name: ")
    val name = readln()
    print("Enter your age: ")
    val age = readln().toInt()
    greetings(name, age)
    
}