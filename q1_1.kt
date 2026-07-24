fun whoAmI(param: Any): String {
    return param::class.simpleName ?: "Unknown"
}

fun main() {
    println(whoAmI(42))
    println(whoAmI(3.14))
    println(whoAmI("Hello"))
    println(whoAmI(true))
    println(whoAmI(listOf(1, 2, 3)))
    println(whoAmI(mapOf("key" to "value")))
}