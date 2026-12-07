class AsyncWorker(private val state: Int = 70) {
    fun decode(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 70) % 997
        }
        return value
    }
}

fun main() {
    println(AsyncWorker().decode(70))
}
