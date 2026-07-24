interface Shape {
    fun setup()
    fun draw()
}

class Circle : Shape {
    private var radius: Double = 0.0

    override fun setup() {
        radius = 5.0
        println("Circle setup with radius: $radius")
    }

    override fun draw() {
        println("Drawing a circle with radius $radius")
    }
}

class Rectangle : Shape {
    private var width: Double = 0.0
    private var height: Double = 0.0

    override fun setup() {
        width = 10.0
        height = 5.0
        println("Rectangle setup with width: $width, height: $height")
    }

    override fun draw() {
        println("Drawing a rectangle with width $width and height $height")
    }
}

class Triangle : Shape {
    private var sideLength: Double = 0.0

    override fun setup() {
        sideLength = 7.0
        println("Triangle setup with side length: $sideLength")
    }

    override fun draw() {
        println("Drawing an equilateral triangle with side length $sideLength")
    }
}

fun main() {
    val shapes: List<Shape> = listOf(Circle(), Rectangle(), Triangle())
    
    for (shape in shapes) {
        shape.setup()
        shape.draw()
        println()
    }
}