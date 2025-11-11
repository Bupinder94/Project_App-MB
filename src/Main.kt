
import kotlin.system.exitProcess
data class Station(val name: String, var takings: Double = 0.0)

enum class TicketType(val label: String, val multiplier: Double) {
    SINGLE("Single", 1.0),
    RETURN("Return", 2.0)
}
data class Ticket(
    val origin: Station,
    val destination: Station,
    val type: TicketType,
    val price: Double
) {
    fun printTicket() {
        println("***")
        println(origin.name)
        println("to")
        println(destination.name)
        println("Price: %.2f [%s]".format(price, type.label))
        println("***") }
}
class TicketMachine {
    private val stations = listOf(
        Station("London"),
        Station("Birmingham"),
        Station("Southampton"),
        Station("Cardiff")
    )

    private val basePrices = mapOf(

        "Birmingham" to 20.0,
        "Southampton" to 25.0,
        "Cardiff" to 40.0
    )

    fun start() {
        println("------------------------------------------")
        println("Welcome to the Kotlin Train Ticket Machine!")
        println("-------------------------------------------")

        while (true) {
            println("\nMain Menu:")
            println("1) Search and Buy Ticket")
            println("2) View Station Takings")
            println("0) Exit")
            print("-> ")

            when (readLine()?.trim()) {
                "1" -> buyTicket()
                "2" -> showTakings()
                "0" -> {
                    println("Goodbye!")
                    exitProcess(0)
                }
                else -> println("Invalid. Try again.")
            }
        }
    }

    private fun buyTicket() {
        val origin = stations.find { it.name.equals("London", ignoreCase = true) }!!
        println("\nAvailable destinations:")
        stations.filter { it != origin }.forEachIndexed { i, s -> println("${i + 1}) ${s.name}") }

        print("Enter destination name: ")
        val destName = readLine()?.trim()?.capitalize() ?: ""
        val destination = stations.find { it.name.equals(destName, ignoreCase = true) }

        if (destination == null || destination == origin) {
            println("Invalid destination. Returning to main menu.")
            return
        }

        val basePrice = basePrices[destination.name] ?: 20.0

        val type = selectTicketType() ?: return
        val finalPrice = basePrice * type.multiplier

        println("The ticket price from ${origin.name} to ${destination.name} is £%.2f [%s]"
            .format(finalPrice, type.label))

        if (processPayment(finalPrice)) {
            val ticket = Ticket(origin, destination, type, finalPrice)
            ticket.printTicket()
            destination.takings += finalPrice
            println("Ticket purchased successfully!")
        } else {
            println("Payment cancelled or insufficient funds.")
        }
    }

    private fun selectTicketType(): TicketType? {
        println("\nSelect ticket type:")
        println("1) Single")
        println("2) Return")
        print("> ")

        return when (readLine()?.trim()) {
            "1" -> TicketType.SINGLE
            "2" -> TicketType.RETURN
            else -> {
                println("Invalid choice.")
                null
            }
        }
    }

    private fun processPayment(amountDue: Double): Boolean {
        println("\nPlease insert money (type amount like 10.0). Type 'cancel' to cancel.")
        var totalInserted = 0.0

        while (totalInserted < amountDue) {
            print("Inserted £%.2f / £%.2f > ".format(totalInserted, amountDue))
            val input = readLine()?.trim() ?: continue

            if (input.equals("cancel", ignoreCase = true)) {
                return false
            }

            val inserted = input.toDoubleOrNull()
            if (inserted == null || inserted <= 0) {
                println("Please enter a valid positive amount.")
                continue
            }

            totalInserted += inserted
        }

        val change = totalInserted - amountDue
        if (change > 0) {
            println("Change returned: £%.2f".format(change))
        }
        return true
    }

    private fun showTakings() {
        println("\n--- Station Takings ---")
        stations.forEach {
            println("${it.name}: £%.2f".format(it.takings))
        }
        println("-----------------------")
    }
}
fun main() {
    val machine = TicketMachine()
    machine.start()
}

