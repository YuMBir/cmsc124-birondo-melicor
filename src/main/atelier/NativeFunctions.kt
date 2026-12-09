package atelier

import java.nio.charset.StandardCharsets

class TimeRune: Callable{

    override fun arity(): Int {
        return 1
    }

    override fun call(evaluator: Evaluator, args: List<Any?>): Any?{
        if (args.isEmpty()) return null
        if (args[0] is Double) {
            val timeInSecs = args[0] as Double
            val time: Long = (timeInSecs * 1000).toLong()
            Thread.sleep(time)
            System.out.write("Waited for $timeInSecs seconds\n".toByteArray(StandardCharsets.UTF_8))
        }else{
            throw RuntimeException("Invalid arguments.")
        }
    }

}

class ProjectileRune: Callable{
    override fun arity(): Int {
        return 1
    }

    override fun call(evaluator: Evaluator, args: List<Any?>): Projectile? {
        if (args.isEmpty()) return null
        if (args[0] is String) {
            val element = args[0] as String
            val projectile = Projectile(element)
            projectile.cast()
            return projectile
        }else{
            return null
        }
    }
}

class MoveRune: Callable{
    override fun arity(): Int {
        return 4
    }
    override fun call(evaluator: Evaluator, args: List<Any?>): Any? {
        if (args.isEmpty()) return null
        val projectile = args[0] as Projectile
        val xInc = args[1] as Double
        val yInc = args[2] as Double
        val zInc = args[3] as Double
        projectile.move(xInc, yInc, zInc)
        return null
    }
}

class SizeRune: Callable{
    override fun arity(): Int {
        return 2
    }
    override fun call(evaluator: Evaluator, args: List<Any?>): Any?{
        if (args.isEmpty()) return
        val projectile = args[0] as Projectile
        val degrees = args[1] as Double
        projectile.scale(degrees)
        return null
    }
}