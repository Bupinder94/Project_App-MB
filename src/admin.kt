// COM534 - Member B
// Author: [Your Name]
// Role: Admin features (view, add, edit destinations, change prices)

package ticketmachine

data class Station(
    var name: String,
    var singlePrice: Double,
    var returnPrice: Double,
    var sales: Int = 0
)

class TicketMachine {
    private val stations = mutableListOf(
        Station("Southampton Central", 20.0, 35.0),
        Station("London Waterloo", 45.0, 75.0),
        Station("Bournemouth", 25.0, 40.0)
    )

    fun getStations(): List<Station> = stations

    fun addStation(name: String, single: Double, ret: Double) {
        stations.add(Station(name, single, ret))
    }

    fun editStation(oldName: String, newName: String, newSingle: Double, newReturn: Double): Boolean {
        val station = stations.find { it.name.equals(oldName, ignoreCase = true) }
        return if (station != null) {
            station.name = newName
            station.singlePrice = newSingle
            station.returnPrice = newReturn
            true
        } else false
    }

    fun changeAllPrices(factor: Double) {
        for (st in stations) {
            st.singlePrice = (st.singlePrice * factor * 100).toInt() / 100.0
            st.returnPrice = (st.returnPrice * factor * 100).toInt() / 100.0
        }
    }
}

class Admin(private val machine: TicketMachine) {

    fun displayAdminMenu() {
        while (true) {
            println("\n--- ADMIN MENU ---")
            println("1. View all destinations")
            println("2. Add new destination")
            println("3. Edit destination")
            println("4. Change all prices (by factor)")
            println("5. Exit Admin Menu")
            print("Select option: ")

            when (readlnOrNull()?.trim()) {
                "1" -> viewAllDestinations()
                "2" -> addDestination()
                "3" -> editDestination()
                "4" -> changeAllPrices()
                "5" -> {
                    println("Exiting Admin menu...")
                    break
                }
                else -> println("Invalid choice.")
            }
        }
    }

    private fun viewAllDestinations() {
        println("\n--- Station List ---")
        machine.getStations().forEach {
            println("Name: ${it.name} | Single: £${it.singlePrice} | Return: £${it.returnPrice} | Sales: ${it.sales}")
        }
    }

    private fun addDestination() {
        print("Enter station name: ")
        val name = readlnOrNull()?.trim().orEmpty()
        print("Enter single price: ")
        val single = readlnOrNull()?.toDoubleOrNull() ?: 0.0
        print("Enter return price: ")
        val ret = readlnOrNull()?.toDoubleOrNull() ?: 0.0

    }
}
// Quick test harness for Member B


fun main() {
    val machine = TicketMachine()
    val admin = Admin(machine)

    println("Starting Admin console...")
    admin.displayAdminMenu()
}
