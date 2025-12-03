package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;
import db.DBConnection;
import model.Question;

public class QuizFrame extends JFrame {

    ArrayList<Question> qList;
    int index = 0;
    int score = 0;

    JLabel lblQuestion;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup bg;
    JButton nextBtn;
    int subjectId;

    public QuizFrame(int subjectId) {
        this.subjectId = subjectId;

        setTitle("Quiz");
        setSize(600, 350);
        setLayout(new GridLayout(7, 1));

        lblQuestion = new JLabel("", JLabel.LEFT);
        lblQuestion.setFont(new Font("Arial", Font.PLAIN, 14));
        add(lblQuestion);

        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();

        bg = new ButtonGroup();
        bg.add(opt1);
        bg.add(opt2);
        bg.add(opt3);
        bg.add(opt4);

        add(opt1);
        add(opt2);
        add(opt3);
        add(opt4);

        nextBtn = new JButton("Next");
        add(nextBtn);

        nextBtn.addActionListener(e -> nextQuestion());

        loadQuestionsForSubject(subjectId);

        if (qList == null || qList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No questions available for this subject.");
            new SubjectFrame().setVisible(true);
            dispose();
            return;
        }

        displayQuestion();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    void loadQuestionsForSubject(int subjectId) {
        qList = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement("SELECT * FROM questions WHERE subject_id = ?");
            pst.setInt(1, subjectId);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Question q = new Question();
                q.id = rs.getInt("id");
                q.subjectId = rs.getInt("subject_id");
                q.question = rs.getString("question");
                q.option1 = rs.getString("option1");
                q.option2 = rs.getString("option2");
                q.option3 = rs.getString("option3");
                q.option4 = rs.getString("option4");
                q.correct = rs.getInt("correct_option");
                qList.add(q);
            }

            rs.close();
            pst.close();

            // shuffle questions
            Collections.shuffle(qList);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    void displayQuestion() {
        if (index < 0 || index >= qList.size()) return;
        Question q = qList.get(index);

        lblQuestion.setText("Q" + (index + 1) + ": " + q.question);
        opt1.setText(q.option1);
        opt2.setText(q.option2);
        opt3.setText(q.option3);
        opt4.setText(q.option4);

        bg.clearSelection();
    }

    void nextQuestion() {
        if (index >= qList.size()) return;
        Question q = qList.get(index);

        int selected = 0;
        if (opt1.isSelected()) selected = 1;
        else if (opt2.isSelected()) selected = 2;
        else if (opt3.isSelected()) selected = 3;
        else if (opt4.isSelected()) selected = 4;

        if (selected == q.correct) score++;

        index++;

        if (index >= qList.size()) {
            // show result and (optionally) save to DB
            new ResultFrame(score, qList.size()).setVisible(true);
            dispose();
        } else {
            displayQuestion();
        }
    }
}
