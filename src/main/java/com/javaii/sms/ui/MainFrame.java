package com.javaii.sms.ui;
import com.javaii.sms.service.StudentService;

import javax.swing.*;
import java.awt.Font;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import com.javaii.sms.service.StudentService;
import com.javaii.sms.model.Student;

public class MainFrame extends JFrame{

    private DefaultTableModel tableModel;
    private JTable studentTable;
    private final StudentService studentService = new StudentService();


    private void loadStudents(){
        tableModel.setRowCount(0);
        for(Student student : studentService.getAllStudent()){
            Object[] row = {
                    student.getId(),
                    student.getName(),
                    student.getGender(),
                    student.getCourse(),
                    student.getScore()
            };
            tableModel.addRow(row);
        }
    }

    public MainFrame(){

        String[] columns = {
                "Student ID", "Name", "Gender", "Course", "Score"
        };

        setTitle("Student Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        setLayout(null);
        JLabel title = new JLabel(
                "STUDENT-MANAGEMENT-SYSTEM"
        );
        title.setFont(new Font("Arail", Font.BOLD, 20));
        title.setBounds(250, 30,450,40);
        add(title);
        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBounds(30,100,820, 180);
        formPanel.setBorder(
                BorderFactory.createTitledBorder("Student Information")
        );
        add(formPanel);

        JLabel lblId = new JLabel("Student ID:");
        lblId.setBounds(20,30,100,30);
        JTextField txtId = new JTextField();
        txtId.setBounds(120,30,180,30);
        formPanel.add(lblId);
        formPanel.add(txtId);

        JLabel lblName = new JLabel("Student Name:");
        lblName.setBounds(330,30,100,30);
        JTextField txtName = new JTextField();
        txtName.setBounds(440,30,180,30);
        formPanel.add(lblName);
        formPanel.add(txtName);

        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(20, 80,100,30);
        String[] genders = {"Male", "Female", "Gay"};
        JComboBox<String> cboGender = new JComboBox<>(genders);
        cboGender.setBounds(120, 80, 180,30);
        formPanel.add(lblGender);
        formPanel.add(cboGender);

        JLabel lblCourse = new JLabel("Course:");
        lblCourse.setBounds(330,80,100,30);
        String[] courses = {"Network", "Web Development", "Mobile App"};
        JComboBox<String> cboCourse = new JComboBox<>(courses);
        cboCourse.setBounds(440, 80,180,30);
        formPanel.add(lblCourse);
        formPanel.add(cboCourse);

        JLabel lblScore = new JLabel("Score:");
        lblScore.setBounds(20, 130, 100, 30 );
        JTextField txtScore = new JTextField();
        txtScore.setBounds(120,130,180,30);
        formPanel.add(lblScore);
        formPanel.add(txtScore);

        JButton btnAdd = new JButton("Add Student");
        btnAdd.setBounds(30,300,140,35);
        add(btnAdd);

        JButton btnUpdate = new JButton("Update Student");
        btnUpdate.setBounds(190, 300, 140,35 );
        add(btnUpdate);

        JButton btnDelete = new JButton("Delete Student");
        btnDelete.setBounds(360, 300,140,35);
        add(btnDelete);

        JButton btnClear = new JButton("Clear Student");
        btnClear.setBounds(520,300,140,35);
        add(btnClear);

        tableModel = new DefaultTableModel(columns,0);
        studentTable = new JTable(tableModel);
        studentTable.setRowHeight(28);
        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBounds(30,360,820,170);
        add(scrollPane);
        loadStudents();
    }
}
