
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

public class ConverterCardPanel extends JPanel {

  public ConverterCardPanel(Moneda moneda) {

    AmountPanel amountPanel = new AmountPanel();
    ResultPanel resultPanel = new ResultPanel();

    CurrencySelectionPanel currencyPanel = new CurrencySelectionPanel(moneda);

    ConvertButtonPanel convertButtonPanel = new ConvertButtonPanel(
        amountPanel,
        resultPanel,
        currencyPanel.getSourceCurrencyPanel(),
        currencyPanel.getTargetCurrencyPanel());

    setPreferredSize(new Dimension(930, 630));

    setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
    setBackground(new Color(206, 207, 208));
    setBorder(
        BorderFactory.createCompoundBorder(
            new LineBorder(new Color(56, 131, 129), 2, true),
            BorderFactory.createEmptyBorder(30, 60, 30, 60)));

    add(Box.createVerticalStrut(30));
    add(new TitlePanel());
    add(Box.createVerticalStrut(30));
    add(amountPanel); // Cantidad
    add(Box.createVerticalStrut(30));
    add(currencyPanel); // Monedeas
    add(Box.createVerticalStrut(40));
    add(convertButtonPanel); // Convertir
    add(Box.createVerticalStrut(40));
    add(resultPanel);
  }
}
