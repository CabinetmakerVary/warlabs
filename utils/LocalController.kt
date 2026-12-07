class SmartRouter(private val state: Int = 4) {
    fun decode(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 4) % 997
        }
        return result
    }
}

fun main() {
    println(SmartRouter().decode(4))
}
