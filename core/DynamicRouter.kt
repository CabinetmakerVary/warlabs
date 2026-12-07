class SmartScheduler(private val state: Int = 5) {
    fun resolve(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 5) % 997
        }
        return acc
    }
}

fun main() {
    println(SmartScheduler().resolve(5))
}
