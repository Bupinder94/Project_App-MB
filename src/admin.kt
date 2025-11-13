package ticketmachine

data class Station(
    var name: String,
    var singlePrice: Double,
    var returnPrice: Double,
    var sales: Int = 0
)

class TicketMachine {
    private val stations = mutableListOf(
        Station("Southampto", 20.0, 35.0),
        Station("Manchester", 45.0, 75.0),
        Station("Reading", 25.0, 40.0),
        Station("london", 50.0, 30.0),
        Ststion("winchester", 29.0, 50,0)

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
            st.singlePrice = ((st.singlePrice * factor) * 100).toInt() / 100.0
            st.returnPrice = ((st.returnPrice * factor) * 100).toInt() / 100.0
        }
    }
}

class Admin(private val machine: TicketMachine) {

    fun displayAdminMenu() {
        while (true) {
            println("\n===== ADMIN MENU =====")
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
                    println("\nExiting Admin menu... ")
                    break
                }
                else -> println("Invalid choice. Please try again.")
            }
        }
    }

    private fun viewAllDestinations() {
        println("\n--- Station List ---")
        machine.getStations().forEach {
            println("Name: ${it.name} | Single: £${"%.2f".format(it.singlePrice)} | Return: £${"%.2f".format(it.returnPrice)} | Sales: ${it.sales}")
        }
    }

    private fun addDestination() {
        print("\nEnter station name: ")
        val name = readlnOrNull()?.trim().orEmpty()
        print("Enter single price: ")
        val single = readlnOrNull()?.toDoubleOrNull() ?: 0.0
        print("Enter return price: ")
        val ret = readlnOrNull()?.toDoubleOrNull() ?: 0.0

        if (name.isNotEmpty() && single > 0 && ret > 0) {
            machine.addStation(name, single, ret)
            println(" Station '$name' added successfully.")
        } else {
            println(" Invalid details, station not added.")
        }
    }

    private fun editDestination() {
        print("\nEnter existing station name to edit: ")
        val oldName = readlnOrNull()?.trim().orEmpty()
        print("Enter new station name: ")
        val newName = readlnOrNull()?.trim().orEmpty()
        print("Enter new single price: ")
        val newSingle = readlnOrNull()?.toDoubleOrNull() ?: 0.0
        print("Enter new return price: ")
        val newReturn = readlnOrNull()?.toDoubleOrNull() ?: 0.0

        if (newName.isNotEmpty() && newSingle > 0 && newReturn > 0) {
            val ok = machine.editStation(oldName, newName, newSingle, newReturn)
            if (ok) println(" Station '$oldName' updated successfully.")
            else println(" Station not found.")
        } else {
            println(" Invalid input, please try again.")
        }
    }

    private fun changeAllPrices() {
        print("\nEnter multiplier (e.g. 1.1 = +10%, 0.9 = -10%): ")
        val factor = readlnOrNull()?.toDoubleOrNull() ?: 1.0
        machine.changeAllPrices(factor)
        println(" All prices updated by factor $factor.")
    }
}

fun main() {
    val machine = TicketMachine()
    val admin = Admin(machine)

    println(" Starting Admin Console for Ticket Machine...")
    admin.displayAdminMenu()
}
