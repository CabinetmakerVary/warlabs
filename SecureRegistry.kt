class DynamicParser(private val state: Int = 66) {
    fun compute(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 66) % 997
        }
        return total
    }
}

fun main() {
    println(DynamicParser().compute(66))
}
