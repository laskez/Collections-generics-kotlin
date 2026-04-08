data class User(val id: Int, val name: String, val age: Int)
data class Product(val id: Int, val name: String, val price: Int)
data class Purchase(val userId: Int, val productId: Int, val quantity: Int)

fun <T : Comparable<T>> findMax(list: List<T>): T? {
    if (list.isEmpty()) return null
    var max = list[0]
    for (item in list) {
        if (item > max) {
            max = item
        }
    }
    return max
}

fun main() {
    val users = listOf(
        User(1, "Алексей", 21),
        User(2, "Артем", 22),
        User(3, "Елизавета", 23),
        User(4, "Мария", 24),
        User(5, "Олег", 25)
    )

    val products = listOf(
        Product(101, "Ноутбук", 145000),
        Product(102, "Телефон", 90000),
        Product(103, "Наушники", 25000),
        Product(104, "Клавиатура", 7500),
        Product(105, "Мышь", 6500),
        Product(106, "Камера", 45000)
    )

    val purchases = listOf(
        Purchase(1, 101, 1),
        Purchase(2, 102, 2),
        Purchase(3, 103, 3),
        Purchase(4, 104, 4),
        Purchase(5, 105, 5),
        Purchase(1, 106, 6),
        Purchase(2, 101, 7),
        Purchase(3, 102, 8),
        Purchase(4, 103, 9),
        Purchase(5, 104, 10)
    )

    fun hasUserBought(userId: Int, productId: Int): Boolean {
        return purchases.any { it.userId == userId && it.productId == productId }
    }

    val purchasesByUser = purchases.groupBy { it.userId }

    val purchasesByProduct = purchases.groupBy { it.productId }

    println("\nСписок всех пользователей: ")
    users.forEach { println(" ${it.id}. ${it.name}, ${it.age} лет") }

    val olderThan22 = users.filter { it.age > 22 }
    println("\nПользователи старше 22 лет: ")
    olderThan22.forEach { println(" ${it.name} (${it.age} лет)") }

    val top3 = products.sortedByDescending { it.price }.take(3)
    println("\nТоп-3 дорогих товара: ")
    top3.forEach { println(" ${it.name} - ${it.price} руб") }

    fun userTotalSpent(userId: Int): Int {
        val userPurchases = purchases.filter { it.userId == userId }
        return userPurchases.sumOf { purchase ->
            val product = products.find { it.id == purchase.productId }
            (product?.price ?: 0) * purchase.quantity
        }
    }

    val topBuyer = users.maxByOrNull { userTotalSpent(it.id) }
    println("\nТоп покупатель по трататам:")
    if (topBuyer != null) {
        println("${topBuyer.name} — ${userTotalSpent(topBuyer.id)} руб")
    }

    println("\nСумма трат каждого пользователя: ")
    users.forEach { user ->
        println("${user.name}: ${userTotalSpent(user.id)} руб")
    }

    println("\nGeneric функция findMax: ")

    val maxPrice = findMax(products.map { it.price })
    val maxAge = findMax(users.map { it.age })
    val maxName = findMax(users.map { it.name })
    val maxQuantity = findMax(purchases.map { it.quantity })

    println("Самая высокая цена товара: $maxPrice руб")
    println("Самый старший возраст: $maxAge лет")
    println("Самое длинное имя: $maxName")
    println("Максимальное количество в покупке: $maxQuantity шт")
}