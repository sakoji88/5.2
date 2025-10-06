fun main() {
    val point1 = Point(0.0, 3.0)
    val point2 = Point(4.0, 0.0)

    val dist = point1.distance(point2)

    println("Координаты первой точки: x = ${point1.x}, y = ${point1.y}")
    println("Координаты второй точки: x = ${point2.x}, y = ${point2.y}")
    println("Расстояние между точками: $dist")
}