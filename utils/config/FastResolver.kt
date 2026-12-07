class BatchFactory(private val state: Int = 82) {
    fun sync(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 82) % 997
        }
        return value
    }
}

fun main() {
    println(BatchFactory().sync(82))
}
