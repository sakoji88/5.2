import kotlin.math.sqrt
import kotlin.math.pow

class Point(var x: Double, var y: Double) {

    fun distance(other: Point): Double {
        val dx = other.x - this.x
        val dy = other.y - this.y
        val result = sqrt(dx.pow(2) + dy.pow(2))
        return result
    }
}