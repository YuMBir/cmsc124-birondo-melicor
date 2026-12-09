package atelier

import java.nio.charset.StandardCharsets

class TimeRune: Callable{

    override fun arity(): Int {
        return 1
    }

    override fun call(evaluator: Evaluator, args: List<Any?>): Any?{
        val timeInSecs = args[0]
        if (timeInSecs is Double) {
            val time: Long = (timeInSecs * 1000).toLong()
            Thread.sleep(time)
            System.out.write("Waited for $timeInSecs seconds\n".toByteArray(StandardCharsets.UTF_8))
        }else{
            throw RuntimeException("timeRune: expected number of seconds but got $timeInSecs")
        }
        return null
    }

}

class ProjectileRune: Callable{
    override fun arity(): Int {
        return 1
    }

    override fun call(evaluator: Evaluator, args: List<Any?>): Projectile? {
        val element = args[0]
        if (element is String) {
            val projectile = Projectile(element)
            projectile.cast()
            return projectile
        }else{
            throw RuntimeException("projectileRune: expected string, got $element")
        }
    }
}

class MoveRune: Callable{
    override fun arity(): Int {
        return 4
    }
    override fun call(evaluator: Evaluator, args: List<Any?>): Any? {
        val projectile = args[0] as? Projectile
            ?: throw RuntimeException("moveRune: argument 1 must be a projectile.")
        val xInc = args[1] as? Double
            ?: throw RuntimeException("moveRune: argument 2 must be a number.")
        val yInc = args[2] as? Double
            ?: throw RuntimeException("moveRune: argument 3 must be a number.")
        val zInc = args[3] as? Double
            ?: throw RuntimeException("moveRune: argument 4 must be a number.")

        projectile.move(xInc, yInc, zInc)
        return null
    }
}

class SizeRune: Callable{
    override fun arity(): Int {
        return 2
    }
    override fun call(evaluator: Evaluator, args: List<Any?>): Any? {
        val projectile = args[0] as? Projectile
            ?: throw RuntimeException("sizeRune: argument 1 must be a projectile.")
        val degrees = args[1] as? Double
            ?: throw RuntimeException("sizeRune: argument 2 must be a number.")

        projectile.scale(degrees)
        return null
    }
}