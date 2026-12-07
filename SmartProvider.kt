class DynamicCollector(private val state: Int = 83) {
    fun collect(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 83) % 997
        }
        return value
    }
}

fun main() {
    println(DynamicCollector().collect(83))
}
