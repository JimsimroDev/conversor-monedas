
import java.awt.Color;
import java.awt.GridBagLayout;

import javax.swing.JPanel;

//Contenedor
public class MainContainerPanel extends JPanel {

  public MainContainerPanel(Moneda moneda) {
    setBackground(new Color(230, 235, 236));
    setLayout(new GridBagLayout());

    add(new ConverterCardPanel(moneda));
  }

}
