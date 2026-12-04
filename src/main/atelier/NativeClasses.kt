package atelier

import java.nio.charset.StandardCharsets

class Projectile(val element: String, val x: Int = 0, val y: Int = 0, val z: Int = 0){

    override fun toString(): String {
        return "<Type: Projectile, Element: $element>"
    }
    fun cast(){
        val castMessage = "casted Projectile of element $element at $x, $y, $z, relative to caster"
        System.out.write("$castMessage\n".toByteArray(StandardCharsets.UTF_8))
    }
}