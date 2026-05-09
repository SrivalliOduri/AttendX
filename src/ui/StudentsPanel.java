package ui;

import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;
import storage.FileManager;
import java.util.ArrayList;

public class StudentsPanel extends JPanel {

    public StudentsPanel() {

        setLayout(null);

        setBackground(
                new Color(15, 23, 42)
        );

        // TITLE
        JLabel title =
                new JLabel(
                        "Student Management"
                );

        title.setForeground(
                Color.WHITE
        );

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        42
                )
        );

        title.setBounds(
                40,
                30,
                500,
                50
        );

        // SUBTITLE
        JLabel subTitle =
                new JLabel(
                        "Manage student records and attendance details"
                );

        subTitle.setForeground(
                new Color(148, 163, 184)
        );

        subTitle.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        18
                )
        );

        subTitle.setBounds(
                42,
                80,
                500,
                25
        );

        // BUTTONS
        JButton addStudentBtn =
                new JButton("Add Student");

        JButton deleteStudentBtn =
                new JButton("Delete Student");

        JButton searchBtn =
                new JButton("Search");

        JButton[] buttons = {
                addStudentBtn,
                deleteStudentBtn,
                searchBtn
        };

        for(JButton button : buttons) {

            button.setFocusPainted(false);

            button.setForeground(
                    Color.WHITE
            );

            button.setFont(
                    new Font(
                            "Segoe UI",
                            Font.BOLD,
                            15
                    )
            );

            button.setCursor(
                    new Cursor(
                            Cursor.HAND_CURSOR
                    )
            );

            button.setBorderPainted(false);
        }

        addStudentBtn.setBackground(
                new Color(59, 130, 246)
        );

        deleteStudentBtn.setBackground(
                new Color(239, 68, 68)
        );

        searchBtn.setBackground(
                new Color(16, 185, 129)
        );

        addStudentBtn.setBounds(
                40,
                140,
                170,
                45
        );

        deleteStudentBtn.setBounds(
                230,
                140,
                170,
                45
        );

        // SEARCH FIELD
        JTextField searchField =
                new JTextField();

        searchField.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        16
                )
        );

        searchField.setBackground(
                new Color(51, 65, 85)
        );

        searchField.setForeground(
                Color.WHITE
        );

        searchField.setCaretColor(
                Color.WHITE
        );

        searchField.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        15,
                        5,
                        15
                )
        );

        searchField.setBounds(
                760,
                140,
                240,
                45
        );

        searchBtn.setBounds(
                1020,
                140,
                120,
                45
        );

        // TABLE
        String[] columns = {
                "Roll No",
                "Name",
                "Branch",
                "Attendance"
        };

        ArrayList<String[]> students =
                FileManager.loadStudents();

        Object[][] data =
                students.toArray(
                        new Object[0][]
                );

        DefaultTableModel model =
                new DefaultTableModel(
                        data,
                        columns
                );

        JTable studentTable =
                new JTable(model);

        studentTable.setRowHeight(42);

        studentTable.setBackground(
                new Color(30, 41, 59)
        );

        studentTable.setForeground(
                Color.WHITE
        );

        studentTable.setGridColor(
                new Color(71, 85, 105)
        );

        studentTable.setSelectionBackground(
                new Color(59, 130, 246)
        );

        studentTable.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        studentTable.getTableHeader()
                .setBackground(
                        new Color(2, 6, 23)
                );

        studentTable.getTableHeader()
                .setForeground(
                        Color.WHITE
                );

        studentTable.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                16
                        )
                );

        studentTable.getTableHeader()
                .setPreferredSize(
                        new Dimension(
                                0,
                                45
                        )
                );

        // CENTER ALIGN TABLE
        DefaultTableCellRenderer center =
                new DefaultTableCellRenderer();

        center.setHorizontalAlignment(
                JLabel.CENTER
        );

        for(int i = 0;
            i < studentTable.getColumnCount();
            i++) {

            studentTable.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(center);
        }

        // ALTERNATE ROW COLORS
        studentTable.setDefaultRenderer(
                Object.class,

                new DefaultTableCellRenderer() {

                    @Override
                    public Component getTableCellRendererComponent(
                            JTable table,
                            Object value,
                            boolean isSelected,
                            boolean hasFocus,
                            int row,
                            int column
                    ) {

                        Component c =
                                super.getTableCellRendererComponent(
                                        table,
                                        value,
                                        isSelected,
                                        hasFocus,
                                        row,
                                        column
                                );

                        if(!isSelected) {

                            if(row % 2 == 0) {

                                c.setBackground(
                                        new Color(51, 65, 85)
                                );

                            }

                            else {

                                c.setBackground(
                                        new Color(41, 55, 75)
                                );
                            }

                            c.setForeground(
                                    Color.WHITE
                            );
                        }

                        return c;
                    }
                }
        );

        JScrollPane scrollPane =
                new JScrollPane(
                        studentTable
                );

        scrollPane.setBounds(
                40,
                220,
                1100,
                500
        );

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder()
        );

        scrollPane.getViewport()
                .setBackground(
                        new Color(30, 41, 59)
                );

        // ADD COMPONENTS
        add(title);

        add(subTitle);

        add(addStudentBtn);

        add(deleteStudentBtn);

        add(searchField);

        add(searchBtn);

        add(scrollPane);

        // ADD STUDENT
        addStudentBtn.addActionListener(e -> {

            String rollNo =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter Roll Number"
                    );

            String name =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter Student Name"
                    );

            String branch =
                    JOptionPane.showInputDialog(
                            this,
                            "Enter Branch"
                    );

            if(rollNo != null
                    && name != null
                    && branch != null
            ) {

                model.addRow(
                        new Object[] {
                                rollNo,
                                name,
                                branch,
                                "0%"
                        }
                );

                students.add(
                        new String[] {
                                rollNo,
                                name,
                                branch,
                                "0%"
                        }
                );

                FileManager.saveStudents(
                        students
                );
            }

        });

        // DELETE STUDENT
        deleteStudentBtn.addActionListener(e -> {

            int selectedRow =
                    studentTable.getSelectedRow();

            if(selectedRow != -1) {

                model.removeRow(selectedRow);

                students.remove(selectedRow);

                FileManager.saveStudents(
                        students
                );

            }

            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a student to delete"
                );
            }

        });

        // SEARCH
        searchBtn.addActionListener(e -> {

            String searchText =
                    searchField.getText()
                            .toLowerCase();

            boolean found = false;

            for(int i = 0;
                i < model.getRowCount();
                i++) {

                String rollNo =
                        model.getValueAt(i, 0)
                                .toString()
                                .toLowerCase();

                String name =
                        model.getValueAt(i, 1)
                                .toString()
                                .toLowerCase();

                if(rollNo.contains(searchText)
                        || name.contains(searchText)) {

                    studentTable.setRowSelectionInterval(
                            i,
                            i
                    );

                    studentTable.scrollRectToVisible(
                            studentTable.getCellRect(
                                    i,
                                    0,
                                    true
                            )
                    );

                    found = true;

                    break;
                }
            }

            if(!found) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student not found"
                );
            }

        });
    }
}