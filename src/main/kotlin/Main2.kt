//fun main() {
//    val car = Car("Toyota", "Red", 1, 4)
//    car.move()
//    car.stop()
//
//    val truck = Truck("Ford", "Blue", 2, 2)
//    truck.move()
//    truck.stop()
//
//}
//open class Vehicle(val name: String, val color: String) {
//   open fun move() {
//        println("$name is moving.")
//    }
//
//   open fun stop() {
//        println("$name is stopping.")
//    }
//}
//
//class Car(name: String, color: String, val engines: Int, val doors: Int) : Vehicle(name, color) {
//
//}
//
//class Truck(name: String, color: String, val engines: Int, val doors: Int) : Vehicle(name, color) {
//    override fun move() {
//        drive()
//        super.move()
//    }
//    fun drive() {
//        println("The truck is driving.")
//    }
//}