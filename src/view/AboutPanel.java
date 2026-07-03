package view;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class AboutPanel extends JPanel {

    public AboutPanel() {

        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("ABOUT US", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));

        add(titleLabel, BorderLayout.NORTH);

        JPanel memberPanel = new JPanel(new GridLayout(1, 2, 20, 0));

        memberPanel.add(createMemberPanel(
                "/assets/adrian.jpeg",
                "I Kadek Adrian Dwi Suwahyu",
                "250030542"));

        memberPanel.add(createMemberPanel(
                "/assets/candra.jpeg",
                "I Putu Candra Pradipta",
                "250030543"));

        add(memberPanel, BorderLayout.CENTER);
    }

    private JPanel createMemberPanel(String imagePath, String name, String nim) {

        JPanel panel = new JPanel(new BorderLayout());

        ImageIcon icon = new ImageIcon(getClass().getResource(imagePath));

        Image image = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);

        JLabel imageLabel = new JLabel(new ImageIcon(image));
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel infoLabel = new JLabel(
                "<html><center>"
                        + "Nama : " + name + "<br>"
                        + "NIM : " + nim
                        + "</center></html>",
                SwingConstants.CENTER);

        panel.add(imageLabel, BorderLayout.CENTER);
        panel.add(infoLabel, BorderLayout.SOUTH);

        return panel;
    }
}