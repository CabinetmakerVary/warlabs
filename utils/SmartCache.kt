class SharedController(private val state: Int = 68) {
    fun decode(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 68) % 997
        }
        return acc
    }
}

fun main() {
    println(SharedController().decode(68))
}
