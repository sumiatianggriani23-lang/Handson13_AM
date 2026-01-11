package model

data class Pesanan(
    val id: Int = 0,
    val restoranId: Int,
    val menuId: Int,
    val jumlah: Int,
    val total: Int,
    val status: String
)
