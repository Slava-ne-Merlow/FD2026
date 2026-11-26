package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    init {
        require(capacity > 0) { "Объём должен быть положительным" }
    }

    private var portions = capacity

    fun pour(): Unit {
        if (portions == 0) throw EmptyWateringCanException()
        portions--
    }

    fun refill() {
        portions = capacity
    }
}