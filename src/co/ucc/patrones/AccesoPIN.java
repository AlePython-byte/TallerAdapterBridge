package co.ucc.patrones;

import java.util.Random;

public class AccesoPIN implements MetodoAcceso {
    private final Random random = new Random();

    @Override
    public String getNombre() {
        return "PIN";
    }

    @Override
    public String generarCredencial() {
        return String.valueOf(1000 + random.nextInt(9000));
    }
}