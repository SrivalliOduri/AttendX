package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import storage.FileManager;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("AttendX Dashboard");

        setSize(1400, 850);

        setMinimumSize(
                new Dimension(1400, 850)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setLayout(new BorderLayout());

        Color sidebarColor =
                new Color(7, 12, 24);

        Color mainColor =
                new Color(15, 23, 42);

        Color buttonColor =
                new Color(30, 41, 59);

        Color hoverColor =
                new Color(51, 65, 85);

        // SIDEBAR
        JPanel sidebar = new JPanel();

        sidebar.setPreferredSize(
                new Dimension(250, 850)
        );

        sidebar.setBackground(sidebarColor);

        sidebar.setLayout(null);

        JLabel logo =
                new JLabel("AttendX");

        logo.setForeground(
                new Color(96, 165, 250)
        );

        logo.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        38
                )
        );

        logo.setBounds(
                35,
                40,
                220,
                50
        );

        // ICONS
        ImageIcon dashboardIcon =
                new ImageIcon(
                        new ImageIcon(
                                "assets/icons/dashboard.png"
                        ).getImage().getScaledInstance(
                                22,
                                22,
                                Image.SCALE_SMOOTH
                        )
                );

        ImageIcon studentsIcon =
                new ImageIcon(
                        new ImageIcon(
                                "assets/icons/students.png"
                        ).getImage().getScaledInstance(
                                22,
                                22,
                                Image.SCALE_SMOOTH
                        )
                );

        ImageIcon attendanceIcon =
                new ImageIcon(
                        new ImageIcon(
                                "assets/icons/attendance.png"
                        ).getImage().getScaledInstance(
                                22,
                                22,
                                Image.SCALE_SMOOTH
                        )
                );

        ImageIcon logoutIcon =
                new ImageIcon(
                        new ImageIcon(
                                "assets/icons/logout.png"
                        ).getImage().getScaledInstance(
                                22,
                                22,
                                Image.SCALE_SMOOTH
                        )
                );

        JButton dashboardBtn =
                new JButton(
                        "Dashboard",
                        dashboardIcon
                );

        JButton studentsBtn =
                new JButton(
                        "Students",
                        studentsIcon
                );

        JButton attendanceBtn =
                new JButton(
                        "Attendance",
                        attendanceIcon
                );

        JButton logoutBtn =
                new JButton(
                        "Logout",
                        logoutIcon
                );

        JButton[] buttons = {
                dashboardBtn,
                studentsBtn,
                attendanceBtn,
                logoutBtn
        };

        int y = 150;

        for(JButton button : buttons) {

            button.setFocusPainted(false);

            button.setBackground(buttonColor);

            button.setForeground(Color.WHITE);

            button.setBorderPainted(false);

            button.setCursor(
                    new Cursor(Cursor.HAND_CURSOR)
            );

            button.setBounds(
                    20,
                    y,
                    210,
                    55
            );

            button.setHorizontalAlignment(
                    SwingConstants.LEFT
            );

            button.setIconTextGap(15);

            button.setFont(
                    new Font(
                            "Segoe UI",
                            Font.BOLD,
                            17
                    )
            );

            button.addMouseListener(
                    new MouseAdapter() {

                        @Override
                        public void mouseEntered(
                                MouseEvent e
                        ) {

                            button.setBackground(
                                    hoverColor
                            );
                        }

                        @Override
                        public void mouseExited(
                                MouseEvent e
                        ) {

                            button.setBackground(
                                    buttonColor
                            );
                        }
                    }
            );

            y += 78;
        }

        logoutBtn.setBounds(
                20,
                700,
                210,
                55
        );

        sidebar.add(logo);
        sidebar.add(dashboardBtn);
        sidebar.add(studentsBtn);
        sidebar.add(attendanceBtn);
        sidebar.add(logoutBtn);

        // MAIN PANEL
        JPanel mainPanel =
                new JPanel();

        CardLayout cardLayout =
                new CardLayout();

        mainPanel.setLayout(cardLayout);

        // DASHBOARD PANEL
        JPanel dashboardPanel =
                new JPanel();

        dashboardPanel.setBackground(mainColor);

        dashboardPanel.setLayout(null);

        JLabel heading =
                new JLabel("Dashboard");

        heading.setForeground(Color.WHITE);

        heading.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        48
                )
        );

        heading.setBounds(
                50,
                40,
                400,
                60
        );

        JLabel subHeading =
                new JLabel(
                        "Manage student attendance efficiently"
                );

        subHeading.setForeground(
                new Color(148, 163, 184)
        );

        subHeading.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        20
                )
        );

        subHeading.setBounds(
                52,
                95,
                500,
                30
        );

        dashboardPanel.add(heading);
        dashboardPanel.add(subHeading);

        // LOAD STUDENTS
        ArrayList<String[]> students =
                FileManager.loadStudents();

        double totalPercentage = 0;

        int lowAttendanceCount = 0;

        for(String[] student : students) {

            int presentClasses =
                    Integer.parseInt(student[3]);

            int totalClasses =
                    Integer.parseInt(student[4]);

            double percentage = 0;

            if(totalClasses != 0) {

                percentage =
                        ((double)
                                presentClasses
                                / totalClasses) * 100;
            }

            totalPercentage += percentage;

            if(percentage < 75) {

                lowAttendanceCount++;
            }
        }

        double averageAttendance = 0;

        if(students.size() != 0) {

            averageAttendance =
                    totalPercentage
                            / students.size();
        }

        // CARD POSITIONS
        int cardWidth = 280;
        int cardHeight = 170;
        int gap = 35;
        int startX = 50;
        int yPos = 170;

        // CARD 1
        RoundedPanel card1 =
                createCard(
                        "Total Students",
                        String.valueOf(students.size()),
                        new Color(59, 130, 246)
                );

        card1.setBounds(
                startX,
                yPos,
                cardWidth,
                cardHeight
        );

        // CARD 2
        RoundedPanel card2 =
                createCard(
                        "Attendance Rate",
                        String.format(
                                "%.0f%%",
                                averageAttendance
                        ),
                        new Color(16, 185, 129)
                );

        card2.setBounds(
                startX + cardWidth + gap,
                yPos,
                cardWidth,
                cardHeight
        );

        // CARD 3
        RoundedPanel card3 =
                createCard(
                        "Below 75%",
                        String.valueOf(lowAttendanceCount),
                        new Color(239, 68, 68)
                );

        card3.setBounds(
                startX + (cardWidth + gap) * 2,
                yPos,
                cardWidth,
                cardHeight
        );

        dashboardPanel.add(card1);
        dashboardPanel.add(card2);
        dashboardPanel.add(card3);

        // QUICK INFO PANEL
        RoundedPanel infoPanel =
                new RoundedPanel(
                        new Color(30, 41, 59)
                );

        infoPanel.setBounds(
                50,
                390,
                910,
                230
        );

        infoPanel.setLayout(null);

        JLabel infoTitle =
                new JLabel("Overview");

        infoTitle.setForeground(Color.WHITE);

        infoTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        infoTitle.setBounds(
                30,
                20,
                300,
                40
        );

        JLabel line1 =
                new JLabel(
                        "• Total registered students : "
                                + students.size()
                );

        JLabel line2 =
                new JLabel(
                        "• Students below attendance criteria : "
                                + lowAttendanceCount
                );

        JLabel line3 =
                new JLabel(
                        "• Average attendance across all students : "
                                + String.format(
                                "%.0f%%",
                                averageAttendance
                        )
                );

        JLabel line4 =
                new JLabel(
                        "• System status : Active"
                );

        JLabel[] infoLabels = {
                line1,
                line2,
                line3,
                line4
        };

        int labelY = 80;

        for(JLabel label : infoLabels) {

            label.setForeground(
                    new Color(226, 232, 240)
            );

            label.setFont(
                    new Font(
                            "Segoe UI",
                            Font.PLAIN,
                            20
                    )
            );

            label.setBounds(
                    40,
                    labelY,
                    700,
                    30
            );

            labelY += 38;

            infoPanel.add(label);
        }

        infoPanel.add(infoTitle);

        dashboardPanel.add(infoPanel);

        // FOOTER
        JLabel footer =
                new JLabel(
                        "AttendX © 2026"
                );

        footer.setForeground(
                new Color(100, 116, 139)
        );

        footer.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        footer.setBounds(
                50,
                760,
                200,
                20
        );

        dashboardPanel.add(footer);

        // OTHER PANELS
        StudentsPanel studentsPanel =
                new StudentsPanel();

        AttendancePanel attendancePanel =
                new AttendancePanel();

        mainPanel.add(
                dashboardPanel,
                "Dashboard"
        );

        mainPanel.add(
                studentsPanel,
                "Students"
        );

        mainPanel.add(
                attendancePanel,
                "Attendance"
        );

        // BUTTON ACTIONS
        dashboardBtn.addActionListener(
                e -> cardLayout.show(
                        mainPanel,
                        "Dashboard"
                )
        );

        studentsBtn.addActionListener(
                e -> cardLayout.show(
                        mainPanel,
                        "Students"
                )
        );

        attendanceBtn.addActionListener(
                e -> cardLayout.show(
                        mainPanel,
                        "Attendance"
                )
        );

        logoutBtn.addActionListener(e -> {

            LoginFrame loginFrame =
                    new LoginFrame();

            loginFrame.setVisible(true);

            dispose();

        });

        add(sidebar, BorderLayout.WEST);

        add(mainPanel, BorderLayout.CENTER);
    }

    // CARD METHOD
    private RoundedPanel createCard(
            String title,
            String value,
            Color color
    ) {

        RoundedPanel card =
                new RoundedPanel(color);

        card.setLayout(null);

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setForeground(
                Color.WHITE
        );

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        24
                )
        );

        titleLabel.setBounds(
                25,
                25,
                220,
                30
        );

        JLabel valueLabel =
                new JLabel(value);

        valueLabel.setForeground(
                Color.WHITE
        );

        valueLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        54
                )
        );

        valueLabel.setBounds(
                25,
                75,
                200,
                60
        );

        card.add(titleLabel);

        card.add(valueLabel);

        return card;
    }
}