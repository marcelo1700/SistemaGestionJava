package sistemagestion;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {
        setTitle("Dashboard");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel titulo = new JLabel("Panel Principal", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        JButton productos = new JButton("Ver Productos");
        productos.addActionListener(e -> mostrarProductos());

        setLayout(new BorderLayout());
        add(titulo, BorderLayout.NORTH);
        add(productos, BorderLayout.CENTER);
    }

    private void mostrarProductos() {
        ProductoService service = new ProductoService();
        JOptionPane.showMessageDialog(this, service.listarProductos());
    }
}
