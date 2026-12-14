
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

import javax.swing.JLabel;
import javax.swing.JPanel;

public class TitlePanel extends JPanel {

  public TitlePanel() {
    setBackground(new Color(206, 207, 208));

    JLabel lblTitle = new JLabel("Conversor De Moneda", JLabel.CENTER);
    lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
    lblTitle.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));

    add(lblTitle);
  }
}
