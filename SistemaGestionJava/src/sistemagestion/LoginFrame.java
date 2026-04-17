package sistemagestion;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usuario;
    private JPasswordField password;
    private JButton ingresar;

    public LoginFrame() {
        setTitle("Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        panel.add(new JLabel("Usuario:"));
        usuario = new JTextField();
        panel.add(usuario);

        panel.add(new JLabel("Contraseña:"));
        password = new JPasswordField();
        panel.add(password);

        ingresar = new JButton("Ingresar");
        ingresar.addActionListener(e -> login());

        panel.add(new JLabel());
        panel.add(ingresar);

        add(panel);
    }

    private void login() {
        String user = usuario.getText();
        String pass = new String(password.getPassword());

        if(user.equals("admin") && pass.equals("1234")) {
            JOptionPane.showMessageDialog(this, "Bienvenido");
            new DashboardFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas");
        }
    }
}
