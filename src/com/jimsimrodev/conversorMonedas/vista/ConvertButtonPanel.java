package com.jimsimrodev.conversorMonedas.vista;

import com.jimsimrodev.conversorMonedas.modelo.ApiConversonMoneda;
import com.jimsimrodev.conversorMonedas.modelo.ConvertidorDeMoneda;
import com.jimsimrodev.conversorMonedas.modelo.Moneda;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class ConvertButtonPanel extends JPanel {

  private JButton btnConvert;
  private AmountPanel amount;
  private ResultPanel resultPanel;
  private SourceCurrencyPanel sourceCurrencyPanel;
  private TargetCurrencyPanel targetCurrencyPanel;

  public ConvertButtonPanel(AmountPanel amount,
      ResultPanel resultPanel,
      SourceCurrencyPanel sourceCurrencyPanel,
      TargetCurrencyPanel targetCurrencyPanel) {

    this.amount = amount;
    this.resultPanel = resultPanel;
    this.sourceCurrencyPanel = sourceCurrencyPanel;
    this.targetCurrencyPanel = targetCurrencyPanel;

    ConvertidorDeMoneda cant = new ConvertidorDeMoneda();
    ApiConversonMoneda api = new ApiConversonMoneda();

    setBackground(new Color(206, 207, 208));

    btnConvert = new JButton("Convertir");
    btnConvert.setAlignmentX(Component.CENTER_ALIGNMENT);

    btnConvert.setBackground(new Color(56, 131, 129));
    btnConvert.setForeground(Color.WHITE);
    btnConvert.setFocusPainted(false);
    btnConvert.setFont(new Font("Segoe UI Emoji", Font.BOLD, 16));
    btnConvert.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(56, 131, 129), 2, true),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)));

            btnConvert.setMaximumSize(new Dimension(50,60));

    btnConvert.addActionListener(e -> {

      String origen = sourceCurrencyPanel.getSelectedCurrency();
      String destino = targetCurrencyPanel.getSelectedCurrency();

      try {
        BigDecimal cantidad = cant.realizarConversion(amount.getAmount());

        Moneda monedaConvertida1 = api.escojerMoneda(origen, destino);

        BigDecimal total = monedaConvertida1.cantidaMonedas1(cantidad);
        resultPanel.setResult("$" + amount.getAmount() + " " + origen + " = " + total + " " + destino);

      } catch (Exception ex) {
        System.out.println("Ingresa un valor entero valido" + ex);
        JOptionPane.showMessageDialog(targetCurrencyPanel, "Ingresa un valor valido entero", "Error", 1);
        ex.printStackTrace();
      }
      amount.setAmount("");
    });

    add(btnConvert);
  }

  public JButton getButton() {
    return btnConvert;
  }
}
