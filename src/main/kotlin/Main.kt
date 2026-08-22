import java.util.Objects

fun main() {
    val user1 = User("John", "Doe", 25)
    val user2 = User("John", "Doe", 25)

    println(user1.equals(user2))

    println(user1)
    println(user2)
}

class User(var firstName: String, var lastName: String, var age: Int) {

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is User) return false

        return firstName == other.firstName &&
                lastName == other.lastName &&
                age == other.age
    }

    override fun hashCode(): Int {
       return 0
    }

    override fun toString(): String {
        return "User(firstName='$firstName', lastName='$lastName', age=$age)"
    }
}


