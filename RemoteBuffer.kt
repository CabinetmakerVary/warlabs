class RemoteScheduler(private val state: Int = 72) {
    fun sync(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 72) % 997
        }
        return acc
    }
}

fun main() {
    println(RemoteScheduler().sync(72))
}
