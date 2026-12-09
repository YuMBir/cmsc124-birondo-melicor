package atelier

import java.nio.charset.StandardCharsets

class Projectile(val element: String, var shape: String = "SPHERE", var coords: Coords = Coords(), var dimensions: Dimensions = Dimensions()) {

    override fun toString(): String {
        return "<Type: Projectile, Element: $element, Shape: $shape, Coords: $coords, Dimensions: $dimensions>"
    }
    fun cast(){
        val castMessage = "created Projectile of element $element at $coords"
        System.out.write("$castMessage\n".toByteArray(StandardCharsets.UTF_8))
    }
    fun move(xInc: Double, yInc: Double, zInc: Double) {
        coords.modifyCoords(xInc, yInc, zInc)
        val castMessage = "moved Projectile of element $element by $xInc, $yInc, $zInc"
        System.out.write("$castMessage\n".toByteArray(StandardCharsets.UTF_8))
    }
    fun scale(degrees: Double) {
        dimensions.modifyByScale(degrees)
        val castMessage = "scaled Projectile of element $element by $degrees degrees"
        System.out.write("$castMessage\n".toByteArray(StandardCharsets.UTF_8))
    }
    fun duplicate(): Projectile {
        val castMessage = "duplicated Projectile of element $element"
        System.out.write("$castMessage\n".toByteArray(StandardCharsets.UTF_8))
        return Projectile(element, shape, coords.duplicate(), dimensions.duplicate())
    }
    fun reshape(newShape: String){
        this.shape = newShape
        val castMessage = "reshaped Projectile of element $element, to $shape"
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
    fun duplicate(): Coords {
        return Coords(this.x, this.y, this.z)
    }
}

class Dimensions(var length: Double = 1.0, var width: Double = 1.0, var height: Double = 1.0){
    override fun toString(): String {
        return "<Dimensions length:$length, width:$width, height:$height>"
    }
    fun modifyByScale(degrees: Double) {
        this.width *= degrees
        this.height *= degrees
        this.length *= degrees
    }
    fun duplicate(): Dimensions {
        return Dimensions(this.length, this.width, this.height)
    }
}