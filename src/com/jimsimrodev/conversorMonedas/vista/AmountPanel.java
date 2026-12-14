
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

//Panel para cantidad
public class AmountPanel extends JPanel {

  private JTextField txtAmount;

  public AmountPanel() {

    setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
    setBackground(new Color(206, 207, 208));
    setAlignmentX(Component.CENTER_ALIGNMENT);

    // Texto de catindad
    JLabel lblAmount = new JLabel("cantidad", JLabel.LEFT);
    lblAmount.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
    lblAmount.setAlignmentX(Component.CENTER_ALIGNMENT);

    txtAmount = new JTextField();
    txtAmount.setAlignmentX(Component.CENTER_ALIGNMENT);
    txtAmount.setMaximumSize(new Dimension(584, 90));
    txtAmount.setBackground(new Color(206, 207, 208));
    txtAmount.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
    txtAmount.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(120, 170, 170), 2, true),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)));

    add(lblAmount);
    add(Box.createVerticalStrut(8));
    add(txtAmount);
  }

  public String getAmount() {
    return txtAmount.getText();
  }

  public void setAmount(String text) {
    this.txtAmount.setText(text);
  }

}
