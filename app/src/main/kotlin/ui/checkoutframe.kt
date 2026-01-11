package ui

import dao.MenuDao
import dao.PesananDao
import dao.RestoranDao
import model.Pesanan
import javax.swing.*

class CheckoutFrame : JFrame("Checkout") {

    init {
        setSize(400, 300)
        setLocationRelativeTo(null)

        val restoranCombo = JComboBox<Any>()
        val menuCombo = JComboBox<Any>()
        val qtyField = JTextField()
        val btn = JButton("Checkout")

        val restoranDao = RestoranDao()
        restoranDao.getAll().forEach { restoranCombo.addItem(it) }

        restoranCombo.addActionListener {
            menuCombo.removeAllItems()
            val r = restoranCombo.selectedItem ?: return@addActionListener
            MenuDao().getByRestoran((r as model.Restoran).id)
                .forEach { menuCombo.addItem(it) }
        }

        btn.addActionListener {
            val menu = menuCombo.selectedItem as model.Menu
            val qty = qtyField.text.toInt()
            val total = menu.harga * qty

            PesananDao().insert(
                Pesanan(0, menu.restoranId, menu.id, qty, total, "MENUNGGU")
            )
            JOptionPane.showMessageDialog(this, "Pesanan berhasil!")
        }

        layout = BoxLayout(contentPane, BoxLayout.Y_AXIS)
        add(restoranCombo)
        add(menuCombo)
        add(qtyField)
        add(btn)
    }
}
