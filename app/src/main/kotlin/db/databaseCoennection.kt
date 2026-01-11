package db

import java.sql.Connection
import java.sql.DriverManager

object DatabaseConnection {
    private const val URL = "jdbc:sqlite:database/pemesanan_makanan.db"

    fun getConnection(): Connection {
        return DriverManager.getConnection(URL)
    }
}
