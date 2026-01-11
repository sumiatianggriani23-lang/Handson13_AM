package ui

import javax.swing.*

class MainFrame : JFrame("Pemesanan Makanan Online") {
    init {
        setSize(300, 200)
        defaultCloseOperation = EXIT_ON_CLOSE
        setLocationRelativeTo(null)

        val btn = JButton("Pesan Makanan")
        btn.addActionListener {
            CheckoutFrame().isVisible = true
        }

        add(btn)
    }
}
