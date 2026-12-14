
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

//Panel de monedas
public class CurrencySelectionPanel extends JPanel {

  private SourceCurrencyPanel sourceCurrencyPanel;
  private TargetCurrencyPanel targetCurrencyPanel;

  public CurrencySelectionPanel(Moneda moneda) {

    setMaximumSize(new Dimension(600, 100));
    setBackground(new Color(206, 207, 208));
    setLayout(new BoxLayout(this, BoxLayout.LINE_AXIS));
    setAlignmentX(Component.CENTER_ALIGNMENT);

    sourceCurrencyPanel = new SourceCurrencyPanel(moneda);
    targetCurrencyPanel = new TargetCurrencyPanel(moneda);

    add(sourceCurrencyPanel);
    add(Box.createHorizontalStrut(50));
    add(targetCurrencyPanel);
  }

  public SourceCurrencyPanel getSourceCurrencyPanel() {
    return sourceCurrencyPanel;
  }

  public TargetCurrencyPanel getTargetCurrencyPanel() {
    return targetCurrencyPanel;
  }

}
