package com.jimsimrodev.conversorMonedas.vista;

import com.jimsimrodev.conversorMonedas.modelo.Moneda;

import javax.swing.*;
import java.awt.*;

//Contenedor
public class MainContainerPanel extends JPanel {

  public MainContainerPanel(Moneda moneda) {
    setBackground(new Color(230, 235, 236));
    setLayout(new GridBagLayout());

    add(new ConverterCardPanel(moneda));
  }

}
