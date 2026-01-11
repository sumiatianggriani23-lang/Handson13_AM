package model

data class Menu(
    val id: Int,
    val restoranId: Int,
    val nama: String,
    val harga: Int
) {
    override fun toString(): String = "$nama - Rp$harga"
}
