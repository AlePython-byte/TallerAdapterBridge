package co.ucc.patrones;

import java.util.Random;

public class AccesoQR implements MetodoAcceso {
    private final Random random = new Random();

    @Override
    public String getNombre() {
        return "QR";
    }

    @Override
    public String generarCredencial() {
        return "QR-" + (1000 + random.nextInt(9000));
    }
}