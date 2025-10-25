import artifact.*

fun main() {
    val sword = Weapon("Пылающий меч", 45, Rarity.RARE, "огонь", isTwoHanded = false)
    val healingPotion = Potion("Зелье лечения", 25, Rarity.COMMON, effectDuration = 15, isConsumable = true)
    val reusablePotion = Potion("Эликсир стойкости", 15, Rarity.RARE, effectDuration = 50, isConsumable = false)
    val ancientRelic = Relic("Реликвия древних", 80, Rarity.EPIC, origin = "Эльфийское королевство", charges = 3)
    val items: List<MagicItem> = listOf(sword, healingPotion, reusablePotion, ancientRelic)
    for (item in items) {
        item.describe()
        println(item.use())
        println("")
    }

    println("Повторное использование реликвии:")
    println(ancientRelic.use())
    println(ancientRelic.use())
    println(ancientRelic.use())  
}
