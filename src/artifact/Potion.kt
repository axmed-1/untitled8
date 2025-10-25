package artifact

class Potion(
    name: String,
    power: Int,
    rarity: Rarity,
    val effectDuration: Int,
    var isConsumable: Boolean
) : MagicItem(name, power, rarity) {

    override fun describe() {
        println("Зелье: $name | Сила: $power | Редкость: ${rarity.name} | Длительность: ${effectDuration}s | Одноразовое: $isConsumable")
    }

    override fun use(): String {
        return if (isConsumable) {
            // при использовании одноразового зелья пометим его как использованное
            isConsumable = false
            "$name выпито: даёт эффект силой $power на $effectDuration секунд. Зелье расходуется."
        } else {
            "$name использовано: даёт эффект силой $power на $effectDuration секунд. Зелье можно использовать снова."
        }
    }
}
