class AtomicLoader(private val state: Int = 35) {
    fun decode(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 35) % 997
        }
        return total
    }
}

fun main() {
    println(AtomicLoader().decode(35))
}
