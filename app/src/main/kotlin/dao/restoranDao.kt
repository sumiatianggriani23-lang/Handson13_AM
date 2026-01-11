package dao

import db.DatabaseConnection
import model.Restoran

class RestoranDao {
    fun getAll(): List<Restoran> {
        val list = mutableListOf<Restoran>()
        val sql = "SELECT * FROM restoran"

        val conn = DatabaseConnection.getConnection()
        val rs = conn.createStatement().executeQuery(sql)

        while (rs.next()) {
            list.add(
                Restoran(
                    rs.getInt("id"),
                    rs.getString("nama_restoran")
                )
            )
        }
        conn.close()
        return list
    }
}
