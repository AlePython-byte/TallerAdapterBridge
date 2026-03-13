package co.ucc.patrones;

public class CajaRegistradora {

    public boolean registrarPagoManual(double monto, String cajero) {
        return monto > 0 && cajero != null && !cajero.isBlank();
    }
}