package view;

import dao.UsuarioDAO;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    private final JTextField txtUser = new JTextField(16);
    private final JPasswordField txtPass = new JPasswordField(16);

    public LoginView() {
        setTitle("Tiendas Mass - Login");
        setSize(420, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout(10,10));
        root.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));

        JLabel title = new JLabel("Sistema Tiendas Mass", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));
        root.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.anchor = GridBagConstraints.WEST;

        c.gridx=0; c.gridy=0;
        form.add(new JLabel("Usuario:"), c);
        c.gridx=1;
        form.add(txtUser, c);

        c.gridx=0; c.gridy=1;
        form.add(new JLabel("Contraseña:"), c);
        c.gridx=1;
        form.add(txtPass, c);

        JButton btn = new JButton("Ingresar");
        btn.addActionListener(e -> doLogin());

        c.gridx=1; c.gridy=2; c.anchor = GridBagConstraints.EAST;
        form.add(btn, c);

        root.add(form, BorderLayout.CENTER);

        JLabel hint = new JLabel("Demo: admin / Admin123");
        hint.setForeground(Color.DARK_GRAY);
        root.add(hint, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private void doLogin() {
        String u = txtUser.getText().trim();
        String p = new String(txtPass.getPassword());

        if (u.isEmpty() || p.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete usuario y contraseña.");
            return;
        }

        UsuarioDAO dao = new UsuarioDAO();
        UsuarioDAO.LoginResult r = dao.login(u, p);

        if (!r.ok) {
            JOptionPane.showMessageDialog(this, r.mensaje);
            return;
        }

        new MenuView(r.idUsuario, r.usuario, r.rol).setVisible(true);
        dispose();
    }
}
