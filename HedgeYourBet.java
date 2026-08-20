/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author themb
 */
package hedgeyourbet;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HedgeYourBet extends JFrame implements ActionListener {



    // Questions
    String[] questions = {
        "Which planet is known as the Red Planet?",
        "Which planet is closest to the Sun?",
        "Which planet is the largest?",
        "Which planet is known for its rings?",
        "Which planet do we live on?"
    };

    // The three possible answers
    String[] answers = {
        "Mars",
        "Earth",
        "Jupiter"
    };

    // Correct answer for each question
    int[] correctAnswers = {0, 1, 2, 2, 1};

    int questionNumber = 0;
    int score = 0;

    JLabel questionLabel;
    JCheckBox answer1;
    JCheckBox answer2;
    JCheckBox answer3;
    JButton submitButton;

    public HedgeYourBet() {

        setTitle("Hedge Your Bet Quiz");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        questionLabel = new JLabel();

        answer1 = new JCheckBox(answers[0]);
        answer2 = new JCheckBox(answers[1]);
        answer3 = new JCheckBox(answers[2]);

        submitButton = new JButton("Submit Answer");

        add(questionLabel);
        add(answer1);
        add(answer2);
        add(answer3);
        add(submitButton);

        submitButton.addActionListener(this);

        showQuestion();

        setVisible(true);
    }

    public void showQuestion() {

        questionLabel.setText(
            "Question " + (questionNumber + 1) + ": "
            + questions[questionNumber]
        );

        answer1.setSelected(false);
        answer2.setSelected(false);
        answer3.setSelected(false);
    }

    public void actionPerformed(ActionEvent e) {

        int numberSelected = 0;

        // Count how many answers were selected
        if (answer1.isSelected()) {
            numberSelected++;
        }

        if (answer2.isSelected()) {
            numberSelected++;
        }

        if (answer3.isSelected()) {
            numberSelected++;
        }

        // Check which answer was selected
        boolean correct = false;

        if (answer1.isSelected() && correctAnswers[questionNumber] == 0) {
            correct = true;
        }

        if (answer2.isSelected() && correctAnswers[questionNumber] == 1) {
            correct = true;
        }

        if (answer3.isSelected() && correctAnswers[questionNumber] == 2) {
            correct = true;
        }

        // Give points
        if (correct) {

            if (numberSelected == 1) {
                score = score + 5;
            }
            else if (numberSelected == 2) {
                score = score + 2;
            }
            else if (numberSelected == 3) {
                score = score + 1;
            }

        }

        questionNumber++;

        // Check if all five questions have been answered
        if (questionNumber == 5) {

            String message;

            if (score > 21) {
                message = "Fantastic!";
            }
            else if (score > 15) {
                message = "Very good!";
            }
            else {
                message = "OK";
            }

            JOptionPane.showMessageDialog(
                this,
                "Your score is: " + score + " out of 25\n" + message
            );

            System.exit(0);

        }
        else {

            showQuestion();
        }
    }

    public static void main(String[] args) {

        new HedgeYourBet();
    }
}

