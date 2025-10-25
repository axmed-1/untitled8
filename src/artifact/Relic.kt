package artifact

class Relic(
    name: String,
    power: Int,
    rarity: Rarity,
    val origin: String,
    var charges: Int
) : MagicItem(name, power, rarity) {
    override fun describe() {
        println("Реликвия: $name | Сила: $power | Редкость: ${rarity.name} | Происхождение: $origin | Заряды: $charges")
    }

    override fun use(): String {
        return if (charges > 0) {
            charges -= 1
            "$name активирована: мощность $power. Осталось зарядов: $charges."
        } else {
            "$name не имеет зарядов и не может быть использована."
        }
    }
}
