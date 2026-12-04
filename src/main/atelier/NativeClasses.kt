package atelier

import java.nio.charset.StandardCharsets

class Projectile(val element: String, val coords: Coords = Coords()) {

    override fun toString(): String {
        return "<Type: Projectile, Element: $element>"
    }
    fun cast(){
        val castMessage = "casted Projectile of element $element at $coords relative to caster"
        System.out.write("$castMessage\n".toByteArray(StandardCharsets.UTF_8))
    }
}

class Coords(val x: Int = 0, val y: Int = 0, val z: Int = 0){
    override fun toString(): String {
        return "<Coords x:$x, y:$y, z:$z>"
    }
}