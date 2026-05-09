package ui;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("AttendX - Login");

        setSize(1400, 850);

        setMinimumSize(
                new Dimension(1400, 850)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setLayout(new BorderLayout());

        // LEFT PANEL
        JPanel leftPanel = new JPanel();

        leftPanel.setBackground(
                new Color(2, 6, 23)
        );

        leftPanel.setPreferredSize(
                new Dimension(550, 850)
        );

        leftPanel.setLayout(
                new GridBagLayout()
        );

        JLabel title =
                new JLabel("AttendX");

        title.setForeground(Color.WHITE);

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        60
                )
        );

        JLabel subtitle =
                new JLabel(
                        "Smart Attendance Management System"
                );

        subtitle.setForeground(
                new Color(148, 163, 184)
        );

        subtitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        22
                )
        );

        JPanel textPanel =
                new JPanel();

        textPanel.setBackground(
                new Color(2, 6, 23)
        );

        textPanel.setLayout(
                new BoxLayout(
                        textPanel,
                        BoxLayout.Y_AXIS
                )
        );

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        subtitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        textPanel.add(title);

        textPanel.add(
                Box.createRigidArea(
                        new Dimension(0, 15)
                )
        );

        textPanel.add(subtitle);

        leftPanel.add(textPanel);

        // RIGHT PANEL
        JPanel rightPanel =
                new JPanel();

        rightPanel.setBackground(
                new Color(17, 24, 39)
        );

        rightPanel.setLayout(null);

        // LOGIN CARD
        RoundedPanel loginCard =
                new RoundedPanel(
                        new Color(30, 41, 59)
                );

        loginCard.setBounds(
                180,
                140,
                520,
                480
        );

        loginCard.setLayout(null);

        JLabel loginLabel =
                new JLabel("Login");

        loginLabel.setForeground(
                Color.WHITE
        );

        loginLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        42
                )
        );

        loginLabel.setBounds(
                60,
                50,
                250,
                50
        );

        JLabel welcomeLabel =
                new JLabel("Welcome back!");

        welcomeLabel.setForeground(
                new Color(148, 163, 184)
        );

        welcomeLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        welcomeLabel.setBounds(
                60,
                100,
                250,
                25
        );

        JTextField usernameField =
                new JTextField();

        usernameField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        usernameField.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        15,
                        5,
                        15
                )
        );

        usernameField.setBounds(
                60,
                170,
                390,
                55
        );

        usernameField.setBackground(
                new Color(51, 65, 85)
        );

        usernameField.setForeground(
                Color.WHITE
        );

        usernameField.setCaretColor(
                Color.WHITE
        );

        JPasswordField passwordField =
                new JPasswordField();

        passwordField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        passwordField.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        15,
                        5,
                        15
                )
        );

        passwordField.setBounds(
                60,
                255,
                390,
                55
        );

        passwordField.setBackground(
                new Color(51, 65, 85)
        );

        passwordField.setForeground(
                Color.WHITE
        );

        passwordField.setCaretColor(
                Color.WHITE
        );

        RoundedButton loginButton =
                new RoundedButton("Login");

        loginButton.setBounds(
                60,
                350,
                390,
                55
        );

        loginButton.setBackground(
                new Color(59, 130, 246)
        );

        loginButton.setForeground(
                Color.WHITE
        );

        loginButton.setFocusPainted(false);

        loginButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        loginButton.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        // LOGIN ACTION
        loginButton.addActionListener(e -> {

            String username =
                    usernameField.getText().trim();

            String password =
                    new String(
                            passwordField.getPassword()
                    );

            // ADMIN LOGIN
            if(username.equals("admin")
                    && password.equals("1234")) {

                DashboardFrame dashboard =
                        new DashboardFrame();

                dashboard.setVisible(true);

                dispose();
            }

            // STUDENT LOGIN
            else {

                boolean studentFound = false;

                java.util.ArrayList<String[]> students =
                        storage.FileManager.loadStudents();

                for(String[] student : students) {

                    if(username.equals(student[0])
                            && password.equals("1234")) {

                        StudentDashboardFrame studentFrame =
                                new StudentDashboardFrame(

                                        student[1],

                                        student[0],

                                        student[2],

                                        Integer.parseInt(student[3]),

                                        Integer.parseInt(student[4])
                                );

                        studentFrame.setVisible(true);

                        dispose();

                        studentFound = true;

                        break;
                    }
                }

                if(!studentFound) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid Username or Password"
                    );
                }
            }

        });

        JLabel hintLabel =
                new JLabel(
                );

        hintLabel.setForeground(
                new Color(148, 163, 184)
        );

        hintLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        hintLabel.setBounds(
                60,
                420,
                300,
                40
        );

        loginCard.add(loginLabel);
        loginCard.add(welcomeLabel);
        loginCard.add(usernameField);
        loginCard.add(passwordField);
        loginCard.add(loginButton);
        loginCard.add(hintLabel);

        rightPanel.add(loginCard);

        add(leftPanel, BorderLayout.WEST);

        add(rightPanel, BorderLayout.CENTER);
    }
}