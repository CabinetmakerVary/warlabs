class AsyncCache(private val state: Int = 73) {
    fun encode(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 73) % 997
        }
        return total
    }
}

fun main() {
    println(AsyncCache().encode(73))
}
