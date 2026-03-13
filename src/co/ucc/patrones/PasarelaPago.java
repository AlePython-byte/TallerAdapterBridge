package co.ucc.patrones;

public interface PasarelaPago {
    String getNombre();
    String procesarPago(double monto);
}