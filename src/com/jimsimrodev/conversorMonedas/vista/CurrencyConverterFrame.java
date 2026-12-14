
import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class CurrencyConverterFrame extends JFrame {

  public static CurrencyConverterFrame newInstance() {

    CurrencyConverterFrame frame = new CurrencyConverterFrame();
    frame.setTitle("Conversor de Divisas");
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    frame.setMinimumSize(new Dimension(980, 700));
    frame.setMaximumSize(new Dimension(980, 700));

    frame.setLocationRelativeTo(null);

    ImageIcon imagen = new ImageIcon(frame.getClass().getResource("/image/money-flow.png"));

    frame.setIconImage(imagen.getImage());

    frame.setLayout(new BorderLayout());

    return frame;
  }

  void main() {
    ApiConversonMoneda api = new ApiConversonMoneda();
    Moneda moneda = api.mostrarCodigosAdminitod();

    try {
      UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
    } catch (ClassNotFoundException | InstantiationException | IllegalAccessException
        | UnsupportedLookAndFeelException e) {
      System.out.println("Look and feel error: " + e);
      e.printStackTrace();
    }

    SwingUtilities.invokeLater(new Runnable() {
      @Override
      public void run() {
        CurrencyConverterFrame frame = CurrencyConverterFrame.newInstance();

        frame.add(new MainContainerPanel(moneda), BorderLayout.CENTER);

        frame.setVisible(true);
      }
    });
  }
}
