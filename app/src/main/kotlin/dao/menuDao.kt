package dao

import db.DatabaseConnection
import model.Menu

class MenuDao {
    fun getByRestoran(restoranId: Int): List<Menu> {
        val list = mutableListOf<Menu>()
        val sql = "SELECT * FROM menu WHERE restoran_id = ?"

        val conn = DatabaseConnection.getConnection()
        val ps = conn.prepareStatement(sql)
        ps.setInt(1, restoranId)

        val rs = ps.executeQuery()
        while (rs.next()) {
            list.add(
                Menu(
                    rs.getInt("id"),
                    rs.getInt("restoran_id"),
                    rs.getString("nama_menu"),
                    rs.getInt("harga")
                )
            )
        }
        conn.close()
        return list
    }
}
