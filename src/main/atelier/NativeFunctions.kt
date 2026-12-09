package atelier

import java.nio.charset.StandardCharsets

class TimeRune: Callable{

    override fun arity(): Int {
        return 1
    }

    override fun call(callToken: Token, evaluator: Evaluator, args: List<Any?>): Any?{
        val timeInSecs = args[0]
        if (timeInSecs is Double) {
            if (timeInSecs < 0){
                throw RuntimeError(callToken, "timeRune: argument cannot be a negative value")
            }
            val time: Long = (timeInSecs * 1000).toLong()
            Thread.sleep(time)
            System.out.write("Waited for $timeInSecs seconds\n".toByteArray(StandardCharsets.UTF_8))
        }else{
            throw RuntimeError(callToken,"timeRune: expected number of seconds but got $timeInSecs")
        }
        return null
    }

}

class ProjectileRune: Callable{
    override fun arity(): Int {
        return 1
    }

    override fun call(callToken: Token, evaluator: Evaluator, args: List<Any?>): Projectile? {
        val element = args[0]
        if (element is String) {
            val projectile = Projectile(element)
            projectile.cast()
            return projectile
        }else{
            throw RuntimeError(callToken,"projectileRune: expected string, got $element")
        }
    }
}

class MoveRune: Callable{
    override fun arity(): Int {
        return 4
    }
    override fun call(callToken: Token, evaluator: Evaluator, args: List<Any?>): Any? {
        val projectile = args[0] as? Projectile
            ?: throw RuntimeError(callToken,"moveRune: argument 1 must be a projectile.")
        val xInc = args[1] as? Double
            ?: throw RuntimeError(callToken,"moveRune: argument 2 must be a number.")
        val yInc = args[2] as? Double
            ?: throw RuntimeError(callToken,"moveRune: argument 3 must be a number.")
        val zInc = args[3] as? Double
            ?: throw RuntimeError(callToken,"moveRune: argument 4 must be a number.")

        projectile.move(xInc, yInc, zInc)
        return null
    }
}

class SizeRune: Callable{
    override fun arity(): Int {
        return 2
    }
    override fun call(callToken: Token, evaluator: Evaluator, args: List<Any?>): Any? {
        val projectile = args[0] as? Projectile
            ?: throw RuntimeError(callToken,"sizeRune: argument 1 must be a projectile.")
        val degrees = args[1] as? Double
            ?: throw RuntimeError(callToken,"sizeRune: argument 2 must be a number.")
        if (degrees < 1){
            throw RuntimeError(callToken,"sizeRune: degrees must be a positive non-zero number.")
        }
        projectile.scale(degrees)
        return null
    }
}

class DuplicateRune: Callable{
    override fun arity(): Int {
        return 2
    }
    override fun call(callToken: Token, evaluator: Evaluator, args: List<Any?>): Any? {
        val projectile = args[0] as? Projectile
        ?: throw RuntimeError(callToken,"duplicateRune: must be a projectile.")
        val number = args[1] as? Double
        ?: throw RuntimeError(callToken,"duplicateRune: must be a number.")
        if (number < 1){
            throw RuntimeError(callToken,"duplicateRune: number must be a positive non-zero.")
        }
        return projectile.duplicate(number)
    }
}

class ReshapingRune: Callable{
    override fun arity(): Int {
        return 1
    }
    override fun call(callToken: Token, evaluator: Evaluator, args: List<Any?>): Any? {
        val projectile = args[0] as? Projectile
        ?: throw RuntimeError(callToken,"reshapingRune: argument 1 must be a projectile.")
        val shape = args[1] as? String
        ?: throw RuntimeError(callToken,"reshapingRune: argument 2 must be a string.")
        projectile.reshape(shape)
        return null
    }
}