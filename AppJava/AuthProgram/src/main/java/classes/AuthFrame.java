package classes;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.List;

public class AuthFrame extends JFrame {
    private final AppService app;
    private final UserDao userDao;
    private final String dbPath;

    private JTextField loginFieldLogin;
    private JPasswordField passwordFieldLogin;
    private JTextField loginFieldReg;
    private JPasswordField passwordFieldReg;
    private JTextArea usersArea;

    public AuthFrame() {
        super("Auth Program");
        this.dbPath = resolveDbPath();
        this.userDao = new DbUserDaoImpl(dbPath);
        this.app = new AppService(userDao);

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(540, 400);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Login", createLoginPanel());
        tabs.addTab("Register", createRegisterPanel());
        tabs.addTab("Users", createUsersPanel());

        setContentPane(tabs);
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 6, 6, 6);
        gc.fill = GridBagConstraints.HORIZONTAL;

        loginFieldLogin = new JTextField();
        passwordFieldLogin = new JPasswordField();
        JButton loginBtn = new JButton("Login");

        gc.gridx = 0; gc.gridy = 0; panel.add(new JLabel("Login:"), gc);
        gc.gridx = 1; gc.gridy = 0; panel.add(loginFieldLogin, gc);
        gc.gridx = 0; gc.gridy = 1; panel.add(new JLabel("Password:"), gc);
        gc.gridx = 1; gc.gridy = 1; panel.add(passwordFieldLogin, gc);
        gc.gridx = 1; gc.gridy = 2; panel.add(loginBtn, gc);

        loginBtn.addActionListener(e -> {
            String login = loginFieldLogin.getText().trim();
            String pwd = new String(passwordFieldLogin.getPassword());
            if (login.isEmpty() || pwd.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter login and password", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
            boolean ok = app.auth(login, pwd);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Login successful", "Success", JOptionPane.INFORMATION_MESSAGE);
                new RoomsFrame(dbPath).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return panel;
    }

    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 6, 6, 6);
        gc.fill = GridBagConstraints.HORIZONTAL;

        loginFieldReg = new JTextField();
        passwordFieldReg = new JPasswordField();
        JButton regBtn = new JButton("Register");

        gc.gridx = 0; gc.gridy = 0; panel.add(new JLabel("Login:"), gc);
        gc.gridx = 1; gc.gridy = 0; panel.add(loginFieldReg, gc);
        gc.gridx = 0; gc.gridy = 1; panel.add(new JLabel("Password:"), gc);
        gc.gridx = 1; gc.gridy = 1; panel.add(passwordFieldReg, gc);
        gc.gridx = 1; gc.gridy = 2; panel.add(regBtn, gc);

        regBtn.addActionListener(e -> {
            String login = loginFieldReg.getText().trim();
            String pwd = new String(passwordFieldReg.getPassword());
            if (login.isEmpty() || pwd.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter login and password", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
            boolean ok = app.registr(login, pwd);
            JOptionPane.showMessageDialog(this, ok ? "Registration successful" : "User already exists",
                    ok ? "Success" : "Error",
                    ok ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
            if (ok) refreshUsers();
        });

        return panel;
    }

    private JPanel createUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout(6, 6));
        usersArea = new JTextArea();
        usersArea.setEditable(false);
        usersArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshUsers());
        panel.add(new JScrollPane(usersArea), BorderLayout.CENTER);
        panel.add(refreshBtn, BorderLayout.SOUTH);
        refreshUsers();
        return panel;
    }

    private void refreshUsers() {
        List<User> users = userDao.getAll();
        StringBuilder sb = new StringBuilder();
        if (users.isEmpty()) {
            sb.append("No users");
        } else {
            for (User u : users) {
                sb.append(String.format("login=%s, password=%s%n", u.getLogin(), u.getPassword()));
            }
        }
        usersArea.setText(sb.toString());
    }

    private static String resolveDbPath() {
        if (new File("auth.db").exists()) return "auth.db";
        if (new File("AuthProgram/auth.db").exists()) return "AuthProgram/auth.db";
        return "auth.db";
    }
}

