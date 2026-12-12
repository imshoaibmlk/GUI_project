package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class MyGUI implements ActionListener {
    JFrame frame;
    JLabel titleLabel, scoreLabel, resultLabel;
    JButton headsButton, tailsButton, resetButton;

    int wins = 0;
    int losses = 0;
    Random random = new Random();

    public MyGUI() {
        frame = new JFrame("Coin Toss Game");

        titleLabel = new JLabel("Coin Toss Game");
        titleLabel.setBounds(125, 20, 200, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);

        scoreLabel = new JLabel("Wins: 0  |  Losses: 0");
        scoreLabel.setBounds(135, 60, 200, 25);
        scoreLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        scoreLabel.setForeground(Color.LIGHT_GRAY);

        headsButton = new JButton("Heads");
        headsButton.setBounds(50, 105, 100, 40);
        headsButton.addActionListener(this);

        tailsButton = new JButton("Tails");
        tailsButton.setBounds(165, 105, 100, 40);
        tailsButton.addActionListener(this);

        resetButton = new JButton("Reset");
        resetButton.setBounds(280, 105, 90, 40);
        resetButton.addActionListener(this);

        resultLabel = new JLabel("Pick Heads or Tails to toss the coin!");
        resultLabel.setBounds(50, 170, 330, 30);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        resultLabel.setForeground(Color.YELLOW);

        frame.add(titleLabel);
        frame.add(scoreLabel);
        frame.add(headsButton);
        frame.add(tailsButton);
        frame.add(resetButton);
        frame.add(resultLabel);

        frame.setSize(430, 270);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.BLUE);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == resetButton) {
            wins = 0;
            losses = 0;
            scoreLabel.setText("Wins: 0  |  Losses: 0");
            resultLabel.setForeground(Color.YELLOW);
            resultLabel.setText("Game reset! Pick Heads or Tails.");
            return;
        }

        String playerChoice = (e.getSource() == headsButton) ? "Heads" : "Tails";
        String coinResult = random.nextBoolean() ? "Heads" : "Tails";

        if (playerChoice.equals(coinResult)) {
            wins++;
            resultLabel.setForeground(Color.GREEN);
            resultLabel.setText("Coin landed on " + coinResult + "! You Win!");
        } else {
            losses++;
            resultLabel.setForeground(Color.RED);
            resultLabel.setText("Coin landed on " + coinResult + "! You Lose!");
        }

        scoreLabel.setText("Wins: " + wins + "  |  Losses: " + losses);
    }

    public static void main(String[] args) {
        new MyGUI();
    }
}