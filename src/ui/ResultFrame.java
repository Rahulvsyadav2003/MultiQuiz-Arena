package ui;

import javax.swing.*;
import java.awt.*;

public class ResultFrame extends JFrame {

    public ResultFrame(int score, int total) {

        setTitle("Quiz Result");
        setSize(300, 200);
        setLayout(new GridLayout(3, 1));

        JLabel lbl1 = new JLabel("Quiz Completed!", JLabel.CENTER);
        lbl1.setFont(new Font("Arial", Font.BOLD, 16));
        add(lbl1);

        JLabel lblScore = new JLabel("Your Score: " + score + " / " + total, JLabel.CENTER);
        lblScore.setFont(new Font("Arial", Font.PLAIN, 14));
        add(lblScore);

        JButton exitBtn = new JButton("Exit");
        exitBtn.addActionListener(e -> System.exit(0));
        add(exitBtn);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
}
