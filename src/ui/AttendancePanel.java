package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import storage.FileManager;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class AttendancePanel extends JPanel {

    public AttendancePanel() {

        setLayout(null);

        setBackground(
                new Color(15, 23, 42)
        );

        // TITLE
        JLabel title =
                new JLabel(
                        "Attendance Management"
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
                        "Manage and monitor student attendance records"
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
                82,
                500,
                25
        );

        // TABLE COLUMNS
        String[] columns = {
                "Roll No",
                "Name",
                "Branch",
                "Present Classes",
                "Total Classes"
        };

        // LOAD STUDENTS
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

        JTable attendanceTable =
                new JTable(model);

        attendanceTable.setRowHeight(42);

        attendanceTable.setBackground(
                new Color(30, 41, 59)
        );

        attendanceTable.setForeground(
                Color.WHITE
        );

        attendanceTable.setGridColor(
                new Color(71, 85, 105)
        );

        attendanceTable.setSelectionBackground(
                new Color(59, 130, 246)
        );

        attendanceTable.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        attendanceTable.getTableHeader()
                .setBackground(
                        new Color(2, 6, 23)
                );

        attendanceTable.getTableHeader()
                .setForeground(
                        Color.WHITE
                );

        attendanceTable.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                16
                        )
                );

        attendanceTable.getTableHeader()
                .setPreferredSize(
                        new Dimension(
                                0,
                                45
                        )
                );

        // CENTER ALIGN
        DefaultTableCellRenderer center =
                new DefaultTableCellRenderer();

        center.setHorizontalAlignment(
                JLabel.CENTER
        );

        for(int i = 0;
            i < attendanceTable.getColumnCount();
            i++) {

            attendanceTable.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(center);
        }

        // ALTERNATE ROW COLORS
        attendanceTable.setDefaultRenderer(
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
                        attendanceTable
                );

        scrollPane.setBounds(
                40,
                160,
                1120,
                500
        );

        scrollPane.setBorder(
                BorderFactory.createEmptyBorder()
        );

        scrollPane.getViewport()
                .setBackground(
                        new Color(30, 41, 59)
                );

        // BUTTONS
        JButton presentBtn =
                new JButton("Mark Present");

        JButton absentBtn =
                new JButton("Mark Absent");

        JButton exportBtn =
                new JButton("Export Report");

        JButton[] buttons = {
                presentBtn,
                absentBtn,
                exportBtn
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

        presentBtn.setBackground(
                new Color(16, 185, 129)
        );

        absentBtn.setBackground(
                new Color(239, 68, 68)
        );

        exportBtn.setBackground(
                new Color(59, 130, 246)
        );

        presentBtn.setBounds(
                40,
                690,
                180,
                45
        );

        absentBtn.setBounds(
                250,
                690,
                180,
                45
        );

        exportBtn.setBounds(
                460,
                690,
                180,
                45
        );

        // ADD COMPONENTS
        add(title);

        add(subTitle);

        add(scrollPane);

        add(presentBtn);

        add(absentBtn);

        add(exportBtn);

        // PRESENT BUTTON
        presentBtn.addActionListener(e -> {

            int selectedRow =
                    attendanceTable.getSelectedRow();

            if(selectedRow != -1) {

                int presentClasses =
                        Integer.parseInt(
                                model.getValueAt(
                                        selectedRow,
                                        3
                                ).toString()
                        );

                int totalClasses =
                        Integer.parseInt(
                                model.getValueAt(
                                        selectedRow,
                                        4
                                ).toString()
                        );

                presentClasses++;

                totalClasses++;

                model.setValueAt(
                        presentClasses,
                        selectedRow,
                        3
                );

                model.setValueAt(
                        totalClasses,
                        selectedRow,
                        4
                );

                students.set(
                        selectedRow,
                        new String[] {

                                model.getValueAt(
                                        selectedRow,
                                        0
                                ).toString(),

                                model.getValueAt(
                                        selectedRow,
                                        1
                                ).toString(),

                                model.getValueAt(
                                        selectedRow,
                                        2
                                ).toString(),

                                String.valueOf(
                                        presentClasses
                                ),

                                String.valueOf(
                                        totalClasses
                                )
                        }
                );

                FileManager.saveStudents(
                        students
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Attendance Updated"
                );

            }

            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Select a student first"
                );
            }

        });

        // ABSENT BUTTON
        absentBtn.addActionListener(e -> {

            int selectedRow =
                    attendanceTable.getSelectedRow();

            if(selectedRow != -1) {

                int presentClasses =
                        Integer.parseInt(
                                model.getValueAt(
                                        selectedRow,
                                        3
                                ).toString()
                        );

                int totalClasses =
                        Integer.parseInt(
                                model.getValueAt(
                                        selectedRow,
                                        4
                                ).toString()
                        );

                totalClasses++;

                model.setValueAt(
                        totalClasses,
                        selectedRow,
                        4
                );

                students.set(
                        selectedRow,
                        new String[] {

                                model.getValueAt(
                                        selectedRow,
                                        0
                                ).toString(),

                                model.getValueAt(
                                        selectedRow,
                                        1
                                ).toString(),

                                model.getValueAt(
                                        selectedRow,
                                        2
                                ).toString(),

                                String.valueOf(
                                        presentClasses
                                ),

                                String.valueOf(
                                        totalClasses
                                )
                        }
                );

                FileManager.saveStudents(
                        students
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Attendance Updated"
                );

            }

            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Select a student first"
                );
            }

        });

        // EXPORT REPORT
        exportBtn.addActionListener(e -> {

            try {

                BufferedWriter writer =
                        new BufferedWriter(
                                new FileWriter(
                                        "attendance_report.txt"
                                )
                        );

                writer.write(
                        "===== AttendX Attendance Report ====="
                );

                writer.newLine();

                writer.newLine();

                for(int i = 0;
                    i < model.getRowCount();
                    i++) {

                    String rollNo =
                            model.getValueAt(i, 0)
                                    .toString();

                    String name =
                            model.getValueAt(i, 1)
                                    .toString();

                    String branch =
                            model.getValueAt(i, 2)
                                    .toString();

                    String presentClasses =
                            model.getValueAt(i, 3)
                                    .toString();

                    String totalClasses =
                            model.getValueAt(i, 4)
                                    .toString();

                    double percentage = 0;

                    if(Integer.parseInt(
                            totalClasses
                    ) != 0) {

                        percentage =
                                ((double)
                                        Integer.parseInt(
                                                presentClasses
                                        )
                                        /
                                        Integer.parseInt(
                                                totalClasses
                                        )
                                ) * 100;
                    }

                    writer.write(
                            "Roll No : "
                                    + rollNo
                    );

                    writer.newLine();

                    writer.write(
                            "Name : "
                                    + name
                    );

                    writer.newLine();

                    writer.write(
                            "Branch : "
                                    + branch
                    );

                    writer.newLine();

                    writer.write(
                            "Present Classes : "
                                    + presentClasses
                    );

                    writer.newLine();

                    writer.write(
                            "Total Classes : "
                                    + totalClasses
                    );

                    writer.newLine();

                    writer.write(
                            "Attendance : "
                                    + String.format(
                                    "%.0f%%",
                                    percentage
                            )
                    );

                    writer.newLine();

                    writer.write(
                            "--------------------------------"
                    );

                    writer.newLine();
                }

                writer.close();

                JOptionPane.showMessageDialog(
                        this,
                        "Report Exported Successfully"
                );

            }

            catch(IOException ex) {

                ex.printStackTrace();
            }

        });

    }
}