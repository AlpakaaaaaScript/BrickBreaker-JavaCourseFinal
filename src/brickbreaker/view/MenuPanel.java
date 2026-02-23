package brickbreaker.view;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URI;
import java.awt.Desktop;
import java.awt.CardLayout;
import java.awt.Container;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Simple start menu with a clickable Start button.
 */
public class MenuPanel extends JPanel {

    public MenuPanel(CardLayout layout, Container parent, GamePanel gamePanel) {
        setLayout(new GridBagLayout());
        setBackground(new java.awt.Color(15, 18, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;

        JLabel title = new JLabel("Brick Breaker");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(java.awt.Color.WHITE);
        gbc.gridy = 0;
        add(title, gbc);

        JLabel subtitle = new JLabel("Press Start to play with power-ups!");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        subtitle.setForeground(new java.awt.Color(200, 200, 220));
        gbc.gridy = 1;
        add(subtitle, gbc);

        JButton startButton = new JButton("Start Game");
        startButton.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridy = 2;
        add(startButton, gbc);

        JButton exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridy = 3;
        add(exitButton, gbc);

        // Developed by: clickable Anmol (with GitHub), plain Avinash
        JLabel devLabel = new JLabel("Developed by: ");
        devLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        devLabel.setForeground(new java.awt.Color(200, 200, 220));

        JLabel anmol = new JLabel("Anmol Sharma (AlpakaaaaaScript)");
        anmol.setFont(new Font("Arial", Font.PLAIN, 12));
        anmol.setForeground(new java.awt.Color(180, 200, 255));
        anmol.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        anmol.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                try { if (Desktop.isDesktopSupported()) Desktop.getDesktop().browse(new URI("https://github.com/AlpakaaaaaScript")); }
                catch (Exception ex) { /* ignore */ }
            }
        });

        JLabel comma = new JLabel(" ", JLabel.LEFT);

        JLabel avinash = new JLabel("Avinash Sharma");
        avinash.setFont(new Font("Arial", Font.PLAIN, 12));
        avinash.setForeground(new java.awt.Color(200, 200, 220));

        java.awt.Panel authors = new java.awt.Panel();
        authors.setBackground(new java.awt.Color(15, 18, 30));
        authors.add(devLabel);
        authors.add(anmol);
        authors.add(comma);
        authors.add(avinash);

        gbc.gridy = 4;
        gbc.insets = new Insets(30, 10, 10, 10);
        add(authors, gbc);

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gamePanel.resetFromMenu();
                layout.show(parent, "game");
                gamePanel.requestFocusInWindow();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }
}

