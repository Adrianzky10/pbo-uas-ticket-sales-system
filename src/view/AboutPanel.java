package view;

import java.awt.BorderLayout;
import java.awt.Font;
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

    ImageIcon icon = new ImageIcon(
            getClass().getResource("/assets/group.jpg"));

            System.out.println(icon.getIconWidth());
System.out.println(icon.getIconHeight());

    Image image = icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);

    JLabel imageLabel = new JLabel(new ImageIcon(image));
    imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

    JLabel infoLabel = new JLabel(
            "<html><center>"
                    + "Nama : I Kadek Adrian Dwi Suwahyu<br>"
                    + "NIM : 250030542<br><br>"

                    + "Nama : I Putu Candra Pradipta<br>"
                    + "NIM : 250030543"
                    + "</center></html>",
            SwingConstants.CENTER);

    JPanel centerPanel = new JPanel();
    centerPanel.setLayout(new BorderLayout());

    centerPanel.add(imageLabel, BorderLayout.NORTH);
    centerPanel.add(infoLabel, BorderLayout.CENTER);

    add(centerPanel, BorderLayout.CENTER);
}

}