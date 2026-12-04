package atelier

import java.nio.charset.StandardCharsets

class TimeRune(): Callable{

    override fun arity(): Int {
        return 1
    }

    override fun call(evaluator: Evaluator, args: List<Any?>){
        if (args.isEmpty()) return
        if (args[0] is Double) {
            val timeInSecs = args[0] as Double
            val time: Long = timeInSecs.toLong() * 1000
            Thread.sleep(time)
            System.out.write("Waited for $timeInSecs seconds".toByteArray(StandardCharsets.UTF_8))
        }else{
            throw RuntimeException("Invalid arguments.")
        }
    }

}

class ProjectileRune(): Callable{
    override fun arity(): Int {
        return 1
    }

    override fun call(evaluator: Evaluator, args: List<Any?>){
        if (args.isEmpty()) return
        if (args[0] is String) {
            val element = args[0] as String
            val projectile = Projectile(element)
            projectile.cast()
        }
    }
}