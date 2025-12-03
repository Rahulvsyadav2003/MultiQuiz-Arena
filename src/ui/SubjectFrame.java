package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import db.DBConnection;

public class SubjectFrame extends JFrame {

    JComboBox<String> comboBox;
    java.util.List<Integer> subjectIds; // parallel list to hold IDs

    public SubjectFrame() {
        setTitle("Select Subject");
        setSize(350, 150);
        setLayout(new BorderLayout(10,10));

        comboBox = new JComboBox<>();
        subjectIds = new java.util.ArrayList<>();

        // top panel
        JPanel p = new JPanel();
        p.add(new JLabel("Choose subject:"));
        p.add(comboBox);
        add(p, BorderLayout.CENTER);

        JButton startBtn = new JButton("Start Quiz");
        add(startBtn, BorderLayout.SOUTH);

        startBtn.addActionListener(e -> startQuiz());

        loadSubjects();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    void loadSubjects() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement("SELECT id, name FROM subjects");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                subjectIds.add(rs.getInt("id"));
                comboBox.addItem(rs.getString("name"));
            }
            rs.close();
            pst.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void startQuiz() {
        int idx = comboBox.getSelectedIndex();
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Please select a subject.");
            return;
        }
        int subjectId = subjectIds.get(idx);
        // open QuizFrame passing subjectId
        new QuizFrame(subjectId).setVisible(true);
        dispose();
    }
}
