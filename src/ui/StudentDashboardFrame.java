package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class StudentDashboardFrame extends JFrame {

    public StudentDashboardFrame(
            String name,
            String rollNo,
            String branch,
            int presentClasses,
            int totalClasses
    ) {

        setTitle("AttendX - Student Portal");

        setSize(1400, 850);

        setMinimumSize(
                new Dimension(1400, 850)
        );

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setLayout(null);

        double attendancePercentage = 0;

        if(totalClasses != 0) {

            attendancePercentage =
                    ((double) presentClasses
                            / totalClasses) * 100;
        }

        String attendance =
                String.format(
                        "%.0f%%",
                        attendancePercentage
                );

        getContentPane().setBackground(
                new Color(17, 24, 39)
        );

        // TITLE
        JLabel title = new JLabel(
                "Student Attendance Portal"
        );

        title.setForeground(
                new Color(96, 165, 250)
        );

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        42
                )
        );

        title.setBounds(
                60,
                35,
                600,
                50
        );

        add(title);

        // SUBTITLE
        JLabel subtitle =
                new JLabel(
                        "Track your academic attendance records"
                );

        subtitle.setForeground(
                new Color(148, 163, 184)
        );

        subtitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        subtitle.setBounds(
                62,
                85,
                500,
                25
        );

        add(subtitle);

        // LOGOUT BUTTON
        JButton logoutBtn =
                new JButton("Logout");

        logoutBtn.setBounds(
                1220,
                40,
                130,
                45
        );

        logoutBtn.setBackground(
                new Color(239, 68, 68)
        );

        logoutBtn.setForeground(
                Color.WHITE
        );

        logoutBtn.setFocusPainted(false);

        logoutBtn.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        16
                )
        );

        logoutBtn.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        logoutBtn.addActionListener(e -> {

            LoginFrame loginFrame =
                    new LoginFrame();

            loginFrame.setVisible(true);

            dispose();

        });

        add(logoutBtn);

        // MAIN CARD
        RoundedPanel profileCard =
                new RoundedPanel(
                        new Color(30, 41, 59)
                );

        profileCard.setBounds(
                50,
                140,
                1300,
                580
        );

        profileCard.setLayout(null);

        add(profileCard);

        // PROFILE TITLE
        JLabel profileTitle =
                new JLabel(
                        "Student Information"
                );

        profileTitle.setForeground(
                Color.WHITE
        );

        profileTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        profileTitle.setBounds(
                40,
                30,
                400,
                40
        );

        profileCard.add(profileTitle);

        // NAME
        JLabel nameLabel = new JLabel(
                "Name : " + name
        );

        nameLabel.setForeground(
                Color.WHITE
        );

        nameLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        24
                )
        );

        nameLabel.setBounds(
                50,
                110,
                400,
                40
        );

        profileCard.add(nameLabel);

        // ROLL NO
        JLabel rollLabel = new JLabel(
                "Roll No : " + rollNo
        );

        rollLabel.setForeground(
                Color.WHITE
        );

        rollLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        24
                )
        );

        rollLabel.setBounds(
                50,
                180,
                400,
                40
        );

        profileCard.add(rollLabel);

        // BRANCH
        JLabel branchLabel = new JLabel(
                "Branch : " + branch
        );

        branchLabel.setForeground(
                Color.WHITE
        );

        branchLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        24
                )
        );

        branchLabel.setBounds(
                50,
                250,
                400,
                40
        );

        profileCard.add(branchLabel);

        // ATTENDANCE LABEL
        JLabel attendanceLabel = new JLabel(
                "Attendance : " + attendance
        );

        if(attendancePercentage >= 85) {

            attendanceLabel.setForeground(
                    new Color(16, 185, 129)
            );

        }

        else if(attendancePercentage >= 75) {

            attendanceLabel.setForeground(
                    new Color(234, 179, 8)
            );

        }

        else {

            attendanceLabel.setForeground(
                    new Color(239, 68, 68)
            );
        }

        attendanceLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        34
                )
        );

        attendanceLabel.setBounds(
                50,
                340,
                450,
                50
        );

        profileCard.add(attendanceLabel);

        // SUMMARY BOXES
        RoundedPanel attendedCard =
                new RoundedPanel(
                        new Color(16, 185, 129)
                );

        attendedCard.setBounds(
                50,
                430,
                260,
                100
        );

        attendedCard.setLayout(null);

        JLabel attendedText =
                new JLabel(
                        "Classes Attended"
                );

        attendedText.setForeground(
                Color.WHITE
        );

        attendedText.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        attendedText.setBounds(
                20,
                15,
                200,
                25
        );

        JLabel attendedValue =
                new JLabel(
                        String.valueOf(
                                presentClasses
                        )
                );

        attendedValue.setForeground(
                Color.WHITE
        );

        attendedValue.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        36
                )
        );

        attendedValue.setBounds(
                20,
                45,
                120,
                40
        );

        attendedCard.add(attendedText);
        attendedCard.add(attendedValue);

        profileCard.add(attendedCard);

        int missedClasses =
                totalClasses - presentClasses;

        RoundedPanel missedCard =
                new RoundedPanel(
                        new Color(239, 68, 68)
                );

        missedCard.setBounds(
                340,
                430,
                260,
                100
        );

        missedCard.setLayout(null);

        JLabel missedText =
                new JLabel(
                        "Classes Missed"
                );

        missedText.setForeground(
                Color.WHITE
        );

        missedText.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        missedText.setBounds(
                20,
                15,
                200,
                25
        );

        JLabel missedValue =
                new JLabel(
                        String.valueOf(
                                missedClasses
                        )
                );

        missedValue.setForeground(
                Color.WHITE
        );

        missedValue.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        36
                )
        );

        missedValue.setBounds(
                20,
                45,
                120,
                40
        );

        missedCard.add(missedText);
        missedCard.add(missedValue);

        profileCard.add(missedCard);

        // SUBJECT TABLE
        String[] columns = {
                "Subject",
                "Attended",
                "Total",
                "Percentage"
        };

        int baseAttendance =
                (int) attendancePercentage;

        Object[][] data = {

                {
                        "DM",
                        Math.max(baseAttendance - 3, 60),
                        100,
                        Math.max(baseAttendance - 3, 60) + "%"
                },

                {
                        "JAVA",
                        Math.min(baseAttendance + 2, 98),
                        100,
                        Math.min(baseAttendance + 2, 98) + "%"
                },

                {
                        "DBMS",
                        Math.max(baseAttendance - 5, 55),
                        100,
                        Math.max(baseAttendance - 5, 55) + "%"
                },

                {
                        "ATCD",
                        Math.min(baseAttendance + 4, 99),
                        100,
                        Math.min(baseAttendance + 4, 99) + "%"
                },

                {
                        "IAI",
                        baseAttendance,
                        100,
                        baseAttendance + "%"
                }
        };

        JTable subjectTable =
                new JTable(data, columns);

        subjectTable.setRowHeight(45);

        subjectTable.setBackground(
                new Color(51, 65, 85)
        );

        subjectTable.setForeground(
                Color.WHITE
        );

        subjectTable.setGridColor(
                new Color(71, 85, 105)
        );

        subjectTable.setSelectionBackground(
                new Color(59, 130, 246)
        );

        subjectTable.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        16
                )
        );

        subjectTable.getTableHeader()
                .setBackground(
                        new Color(15, 23, 42)
                );

        subjectTable.getTableHeader()
                .setForeground(
                        Color.WHITE
                );

        subjectTable.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                16
                        )
                );

        subjectTable.getTableHeader()
                .setPreferredSize(
                        new Dimension(0, 45)
                );

        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(
                JLabel.CENTER
        );

        for(int i = 0;
            i < subjectTable.getColumnCount();
            i++) {

            subjectTable.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(centerRenderer);
        }

        JScrollPane tableScroll =
                new JScrollPane(subjectTable);

        tableScroll.setBounds(
                680,
                70,
                560,
                460
        );

        tableScroll.getViewport().setBackground(
                new Color(51, 65, 85)
        );

        profileCard.add(tableScroll);
    }
}