import java.awt.*
import javax.swing.*

class FoodOrderApp : JFrame("Aplikasi Pemesanan Makanan Online") {

    private val lokasiField = JTextField()
    private val qtyField = JTextField()
    private val hasilArea = JTextArea()

    private val restoranCombo = JComboBox(
        arrayOf("Pilih Restoran", "Restoran Nusantara", "Ayam Geprek Joss", "Bakso Mantap")
    )

    private val menuCombo = JComboBox<String>()

    // DATA MENU & HARGA
    private val menuData = mapOf(
        "Restoran Nusantara" to mapOf(
            "Nasi Goreng" to 15000,
            "Mie Goreng" to 14000
        ),
        "Ayam Geprek Joss" to mapOf(
            "Ayam Geprek Original" to 18000,
            "Ayam Geprek Keju" to 22000
        ),
        "Bakso Mantap" to mapOf(
            "Bakso Urat" to 15000,
            "Bakso Jumbo" to 20000
        )
    )

    init {
        setSize(480, 550)
        defaultCloseOperation = EXIT_ON_CLOSE
        layout = BorderLayout()

        val panel = JPanel(GridLayout(7, 2, 8, 8))
        panel.border = BorderFactory.createEmptyBorder(10, 10, 10, 10)

        panel.add(JLabel("Pilih Restoran:"))
        panel.add(restoranCombo)

        panel.add(JLabel("Pilih Menu:"))
        panel.add(menuCombo)

        panel.add(JLabel("Jumlah Pesan:"))
        panel.add(qtyField)

        panel.add(JLabel("Lokasi Pengiriman:"))
        panel.add(lokasiField)

        val btnPesan = JButton("Pesan")
        val btnReset = JButton("Reset")

        panel.add(btnPesan)
        panel.add(btnReset)

        hasilArea.isEditable = false
        hasilArea.border = BorderFactory.createTitledBorder("Struk Pesanan")

        add(panel, BorderLayout.NORTH)
        add(JScrollPane(hasilArea), BorderLayout.CENTER)

        // EVENT PILIH RESTORAN
        restoranCombo.addActionListener {
            updateMenu()
        }

        btnPesan.addActionListener {
            konfirmasiPesanan()
        }

        btnReset.addActionListener {
            resetForm()
        }
    }

    // 🔁 UPDATE MENU SESUAI RESTORAN
    private fun updateMenu() {
        menuCombo.removeAllItems()
        val restoran =  restoranCombo.selectedItem.toString()

        menuData[restoran]?.forEach { (menu, harga) ->
            menuCombo.addItem("$menu - Rp $harga")
        }
    }

    // 🔔 KONFIRMASI PESANAN
    private fun konfirmasiPesanan() {
        val confirm = JOptionPane.showConfirmDialog(
            this,
            "Apakah Anda yakin ingin memesan?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        )

        if (confirm == JOptionPane.YES_OPTION) {
            prosesPesanan()
            JOptionPane.showMessageDialog(
                this,
                "✅ Pesanan Berhasil!",
                "Sukses",
                JOptionPane.INFORMATION_MESSAGE
            )
        }
    }

    private fun prosesPesanan() {
        try {
            val restoran = restoranCombo.selectedItem.toString()
            val menuText = menuCombo.selectedItem.toString()
            val jumlah = qtyField.text.toInt()
            val lokasi = lokasiField.text

            val harga = Regex("\\d+").find(menuText)!!.value.toInt()
            val total = harga * jumlah

            hasilArea.text = """
                ===== STRUK PEMESANAN =====
                Status     : BERHASIL ✅
                --------------------------
                Restoran   : $restoran
                Menu       : $menuText
                Jumlah     : $jumlah
                Lokasi     : $lokasi
                Harga      : Rp $harga
                --------------------------
                TOTAL BAYAR: Rp $total
            """.trimIndent()

        } catch (e: Exception) {
            JOptionPane.showMessageDialog(
                this,
                "Lengkapi data dengan benar!",
                "Error",
                JOptionPane.ERROR_MESSAGE
            )
        }
    }

    private fun resetForm() {
        restoranCombo.selectedIndex = 0
        menuCombo.removeAllItems()
        qtyField.text = ""
        lokasiField.text = ""
        hasilArea.text = ""
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            FoodOrderApp().isVisible = true
        }
    }
}
