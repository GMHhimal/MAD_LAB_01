fun greetings(name: String, age: Int) {
    println("Hello, $name!")
    
    if (age >= 18) {
        println("$name, you are eligible to apply for a driving license.")
    } else {
        println("$name, you are not eligible to apply for a driving license yet. You need to be at least 18 years old.")
    }
}

fun main() {
    greetings("John", 20)
    greetings("Sarah", 16)
}