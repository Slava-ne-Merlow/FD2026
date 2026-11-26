






package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private val ripe = mutableListOf<Tomato>()
    private var successfulWaterings = 0

    fun water(can: WateringCan) {
        can.pour()
        successfulWaterings++
        if (successfulWaterings == 3) {
            ripe.add(Tomato(variety))
            successfulWaterings = 0
        }
    }

    fun peek(): Tomato? = ripe.firstOrNull()
    fun harvest(): Tomato = ripe.removeFirstOrNull() ?: noTomato()

    private fun noTomato(): Nothing = throw NoTomatoException()
}