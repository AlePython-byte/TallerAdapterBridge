package co.ucc.patrones;

public class NequiAdapter implements PasarelaPago {
    private final NequiAPIExterna api = new NequiAPIExterna();

    @Override
    public String getNombre() {
        return "Nequi";
    }

    @Override
    public String procesarPago(double monto) {
        boolean aprobado = api.pagarConCelular(monto);

        if (!aprobado) {
            throw new IllegalStateException("Pago rechazado por Nequi.");
        }

        return "Pago aprobado por Nequi.";
    }
}