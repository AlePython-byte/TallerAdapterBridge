package co.ucc.patrones;

public class EfectivoAdapter implements PasarelaPago {
    private final CajaRegistradora caja = new CajaRegistradora();

    @Override
    public String getNombre() {
        return "Efectivo";
    }

    @Override
    public String procesarPago(double monto) {
        boolean aprobado = caja.registrarPagoManual(monto, "Caja principal");

        if (!aprobado) {
            throw new IllegalStateException("No fue posible registrar el pago en efectivo.");
        }

        return "Pago registrado en efectivo en caja.";
    }
}