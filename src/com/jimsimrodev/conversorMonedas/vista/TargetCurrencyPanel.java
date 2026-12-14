
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

//Panel de distino
public class TargetCurrencyPanel extends JPanel {

  private JComboBox<String> cmbTargetCurrency;

  public TargetCurrencyPanel(Moneda moneda) {

    setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
    setBackground(new Color(206, 207, 208));

    JLabel lblTargetCurrency = new JLabel("Mondeda destino", JLabel.CENTER);
    lblTargetCurrency.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 12));
    lblTargetCurrency.setAlignmentX(Component.LEFT_ALIGNMENT);

    Dimension comboSize = new Dimension(250, 40);
    cmbTargetCurrency = new JComboBox<>();
    cmbTargetCurrency.setMaximumSize(comboSize);
    cmbTargetCurrency.setBackground(Color.WHITE);
    cmbTargetCurrency.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));

    List<String> currenList = moneda.supportedCodes();
    for (String codes : currenList) {
      cmbTargetCurrency.addItem(codes);
    }
    cmbTargetCurrency.setAlignmentX(Component.LEFT_ALIGNMENT);
    cmbTargetCurrency.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));

    add(lblTargetCurrency);
    add(Box.createVerticalStrut(8));
    add(cmbTargetCurrency);
  }

  public String getSelectedCurrency() {
    return (String) cmbTargetCurrency.getSelectedItem();
  }

}
