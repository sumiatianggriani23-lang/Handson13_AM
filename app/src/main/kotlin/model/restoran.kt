package model

data class Restoran(
    val id: Int,
    val nama: String
) {
    override fun toString(): String = nama
}
