package co.ucc.patrones;

public class TarjetaAdapter implements PasarelaPago {
    private final DatafonoAntiguo datafono = new DatafonoAntiguo();

    @Override
    public String getNombre() {
        return "Tarjeta";
    }

    @Override
    public String procesarPago(double monto) {
        String referencia = "TX-" + System.currentTimeMillis();
        boolean aprobado = datafono.realizarCobroTarjeta(referencia, monto);

        if (!aprobado) {
            throw new IllegalStateException("Pago rechazado por tarjeta.");
        }

        return "Pago aprobado con tarjeta. Referencia: " + referencia;
    }
}