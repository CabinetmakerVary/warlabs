class CoreProcessor(private val state: Int = 62) {
    fun resolve(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 62) % 997
        }
        return total
    }
}

fun main() {
    println(CoreProcessor().resolve(62))
}
