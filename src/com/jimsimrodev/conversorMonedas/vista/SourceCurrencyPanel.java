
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

//Panel de origen
public class SourceCurrencyPanel extends JPanel {

  private JComboBox<String> cmbSourceCurrency;

  public SourceCurrencyPanel(Moneda codeMoneda) {

    setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
    setBackground(new Color(206, 207, 208));

    JLabel lblSourceCurrency = new JLabel("Mondeda origen", JLabel.CENTER);
    lblSourceCurrency.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 12));
    lblSourceCurrency.setAlignmentX(Component.LEFT_ALIGNMENT);

    Dimension comboSize = new Dimension(250, 40);
    cmbSourceCurrency = new JComboBox<>();
    cmbSourceCurrency.setBackground(new Color(206, 207, 208));
    cmbSourceCurrency.setMaximumSize(comboSize);
    cmbSourceCurrency.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 14));
    cmbSourceCurrency.setBackground(Color.WHITE);

    List<String> curreList = codeMoneda.supportedCodes();
    for (String codes : curreList) {
      cmbSourceCurrency.addItem(codes);
    }

    cmbSourceCurrency.setAlignmentX(Component.LEFT_ALIGNMENT);
    cmbSourceCurrency.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1, true),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));
    cmbSourceCurrency.setBackground(new Color(206, 207, 208));

    add(lblSourceCurrency);
    add(Box.createVerticalStrut(8));
    add(cmbSourceCurrency);
  }

  public String getSelectedCurrency() {
    return (String) cmbSourceCurrency.getSelectedItem();
  }

}
