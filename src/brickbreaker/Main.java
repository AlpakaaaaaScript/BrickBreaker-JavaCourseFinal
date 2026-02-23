package brickbreaker;

import java.awt.CardLayout;
import java.awt.Container;

import javax.swing.JFrame;

import brickbreaker.view.GamePanel;
import brickbreaker.view.MenuPanel;

/**
 * Entry point: creates the window and shows a start menu first.
 */
public class Main {
    private static final int WIDTH = 900;
    private static final int HEIGHT = 700;

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setTitle("Brick Breaker");
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        CardLayout layout = new CardLayout();
        Container container = frame.getContentPane();
        container.setLayout(layout);

        GamePanel gamePanel = new GamePanel();
        MenuPanel menuPanel = new MenuPanel(layout, container, gamePanel);

        container.add(menuPanel, "menu");
        container.add(gamePanel, "game");

        layout.show(container, "menu");

        frame.setSize(WIDTH, HEIGHT);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
