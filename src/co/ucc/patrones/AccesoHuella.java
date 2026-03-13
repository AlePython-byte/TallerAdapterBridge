package co.ucc.patrones;

public class AccesoHuella implements MetodoAcceso {

    @Override
    public String getNombre() {
        return "Huella";
    }

    @Override
    public String generarCredencial() {
        return "Huella validada correctamente";
    }
}