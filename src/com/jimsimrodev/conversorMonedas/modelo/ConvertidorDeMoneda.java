package com.jimsimrodev.conversorMonedas.modelo;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.logging.Logger;

public class ConvertidorDeMoneda {
    private static final Logger LOGGER = Logger.getLogger(ConvertidorDeMoneda.class.getName());


    public BigDecimal realizarConversion(String in) {
        BigDecimal cantidad = new BigDecimal(in);
        LOGGER.info("Cantidad convertidad de String a BigDecimal: "+ cantidad);
        System.out.println(cantidad);
        return cantidad;
    }

    public BigDecimal realizarConversion(BufferedReader in) throws IOException {
        String cantidad = String.valueOf(in.readLine());
        LOGGER.info("Cantidad convertidad de String a BigDecimal: "+ cantidad);
        BigDecimal cantidadBD = new BigDecimal(cantidad);
        return cantidadBD;
    }
}
