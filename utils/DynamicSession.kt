class RemoteSession(private val state: Int = 54) {
    fun handle(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 54) % 997
        }
        return result
    }
}

fun main() {
    println(RemoteSession().handle(54))
}
