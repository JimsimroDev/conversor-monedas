package com.jimsimrodev.conversorMonedas.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public record Moneda(
        String base_code,
        String target_code,
        String conversion_rate,
        List<List<String>> supported_codes) {

    public String cantidaMonedas(BigDecimal cantidad) {
        BigDecimal tasaConversion = new BigDecimal(conversion_rate);
        BigDecimal total = cantidad.multiply(tasaConversion).setScale(2, RoundingMode.HALF_UP);
        return "\n¡Hecho! Ahora " + cantidad + " " + base_code + " Equivalen a " + total + " " + target_code;
    }

    public BigDecimal cantidaMonedas1(BigDecimal cantidad) {
        BigDecimal tasaConversion = new BigDecimal(conversion_rate);
        BigDecimal total = cantidad.multiply(tasaConversion).setScale(2,RoundingMode.HALF_UP);
        return total;
    }

    public List<String> supportedCodes() {
        return supported_codes.stream()
                .map(code -> code.get(0))
                .toList();
    }

    public List<String> codes() {
        return supported_codes.stream()
                .map(code -> code.get(0) + " - " + code.get(1))
                .toList();
    }

    @Override
    public String toString() {
        return "Moneda a convertir= [" + base_code + "]" +
                ", Mondeda convertida a= [" + target_code + "]" +
                ", Valore de un = [" + base_code + "] en [" + target_code + "]  es de [" + conversion_rate + "] "
                + target_code;
    }
}
