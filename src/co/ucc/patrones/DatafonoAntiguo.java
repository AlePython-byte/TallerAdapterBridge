package co.ucc.patrones;

public class DatafonoAntiguo {

    public boolean realizarCobroTarjeta(String referencia, double monto) {
        return referencia != null && !referencia.isBlank() && monto > 0;
    }
}