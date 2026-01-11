package dao

import db.DatabaseConnection
import model.Pesanan

class PesananDao {
    fun insert(p: Pesanan) {
        val sql = """
            INSERT INTO pesanan 
            (restoran_id, menu_id, jumlah, total_harga, status)
            VALUES (?, ?, ?, ?, ?)
        """

        val conn = DatabaseConnection.getConnection()
        val ps = conn.prepareStatement(sql)
        ps.setInt(1, p.restoranId)
        ps.setInt(2, p.menuId)
        ps.setInt(3, p.jumlah)
        ps.setInt(4, p.total)
        ps.setString(5, p.status)
        ps.executeUpdate()
        conn.close()
    }
}
