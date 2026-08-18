//
//fun main() {
//    val lexAccount = Account("Lex's Account")
//    lexAccount.deposit(1000)
//    lexAccount.withdraw(50)
//    lexAccount.withdraw(-30)
//    lexAccount.withdraw(-100)
//// Attempt to withdraw more than the balance
//    val result = lexAccount.withdraw(2000)
//    println("Final balance: ${lexAccount.calculateBalance()}")
//
//
//
//}
//class Account (val accountName: String){
//    var balance = 0
//    val transactions = mutableListOf<Int>()
//
//    fun deposit(amount: Int){
//        if (amount > 0){
//            transactions.add(amount)
//            balance += amount
//            println("Deposited $amount. New balance: $balance")
//        } else{
//            println("Deposit amount must be positive.")
//        }
//    }
//    fun withdraw(amount: Int){
//        if (amount > 0){
//            if (amount <= balance){
//                transactions.add(-amount)
//                balance -= amount
//                println("Withdrew $amount. New balance: $balance")
//            } else{
//                println("Insufficient funds. Current balance: $balance")
//            }
//        } else{
//            println("Withdrawal amount must be positive.")
//        }
//
//    }
//    fun calculateBalance(): Int {
//        this.balance = 0
//        for (transaction in transactions){
//            this.balance += transaction
//        }
//        return this.balance
//    }
//}
