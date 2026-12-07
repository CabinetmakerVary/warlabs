class RemoteController(private val state: Int = 74) {
    fun resolve(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 74) % 997
        }
        return value
    }
}

fun main() {
    println(RemoteController().resolve(74))
}
