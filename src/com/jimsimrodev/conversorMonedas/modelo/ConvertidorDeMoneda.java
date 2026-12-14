

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;

public class ConvertidorDeMoneda {

    public Double realizarConversion(String in) {
        double cantidad = Double.parseDouble(in);
        System.out.println(cantidad);
        return cantidad;
    }

    public BigDecimal realizarConversion(BufferedReader in) throws IOException {
        String cantidad = String.valueOf(in.readLine());
        BigDecimal cantidadBD = new BigDecimal(cantidad);
        return cantidadBD;
    }
}
