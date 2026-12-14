
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ResultPanel extends JPanel {

  private JLabel lblResultValue;

  public ResultPanel() {
    setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
    setBackground(new Color(206, 207, 208));

    JLabel lblResultTitle = new JLabel("Resultado:", JLabel.CENTER);
    lblResultTitle.setFont(new Font("Segoe UI Emoji", Font.BOLD, 18));
    lblResultTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

    lblResultValue = new JLabel("", JLabel.CENTER);
    lblResultValue.setFont(new Font("Segoe UI Emoji", Font.BOLD, 26));
    lblResultValue.setAlignmentX(Component.CENTER_ALIGNMENT);

    add(lblResultTitle);
    add(Box.createVerticalStrut(20));
    add(lblResultValue);
  }

  public void setResult(String result) {
    lblResultValue.setText(result);
  }

}
