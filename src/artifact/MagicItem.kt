package artifact
 class Rarity {
}
open class MagicItem(
    val name: String,
    val power: Int,
    val rarity: Rarity
) {
    open fun describe() {
        println("Артефакт: $name | Сила: $power | Редкость: ${rarity.name}")
    }
    open fun use(): String {
        return "$name используется, но эффект не определён."
    }
}
