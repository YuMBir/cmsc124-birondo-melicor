package atelier

import java.nio.charset.StandardCharsets

class Projectile(val element: String, var coords: Coords = Coords()) {

    override fun toString(): String {
        return "<Type: Projectile, Element: $element, Coords: $coords>"
    }
    fun cast(){
        val castMessage = "created Projectile of element $element at $coords relative to caster"
        System.out.write("$castMessage\n".toByteArray(StandardCharsets.UTF_8))
    }
    fun move(xInc: Double, yInc: Double, zInc: Double) {
        coords.modifyCoords(xInc, yInc, zInc)
        val castMessage = "moved Projectile of element $element by $coords"
        System.out.write("$castMessage\n".toByteArray(StandardCharsets.UTF_8))
    }
}

class Coords(var x: Double = 0.0, var y: Double = 0.0, var z: Double = 0.0){
    override fun toString(): String {
        return "<Coords x:$x, y:$y, z:$z>"
    }
    fun modifyCoords(xInc: Double = 0.0, yInc: Double = 0.0, zInc: Double = 0.0) {
        this.x += xInc
        this.y += yInc
        this.z += zInc
    }
}