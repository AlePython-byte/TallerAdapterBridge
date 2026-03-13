package co.ucc.patrones;

import java.text.DecimalFormat;

public abstract class Casillero {
    protected String usuario;
    protected int horas;
    protected MetodoAcceso metodoAcceso;
    private String credencial;

    public Casillero(String usuario, int horas, MetodoAcceso metodoAcceso) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException("El nombre del usuario es obligatorio.");
        }
        if (horas <= 0) {
            throw new IllegalArgumentException("Las horas deben ser mayores a 0.");
        }
        if (metodoAcceso == null) {
            throw new IllegalArgumentException("El método de acceso es obligatorio.");
        }

        this.usuario = usuario;
        this.horas = horas;
        this.metodoAcceso = metodoAcceso;
    }

    public abstract String getTipo();

    public abstract double getTarifaBase();

    public double calcularCosto() {
        return getTarifaBase() * horas;
    }

    public String obtenerCredencial() {
        if (credencial == null) {
            credencial = metodoAcceso.generarCredencial();
        }
        return credencial;
    }

    public String generarTicket() {
        DecimalFormat df = new DecimalFormat("#,##0.00");

        return "===== RESERVA EXITOSA =====\n"
                + "Usuario: " + usuario + "\n"
                + "Tipo de casillero: " + getTipo() + "\n"
                + "Horas reservadas: " + horas + "\n"
                + "Método de acceso: " + metodoAcceso.getNombre() + "\n"
                + "Credencial generada: " + obtenerCredencial() + "\n"
                + "Total a pagar: $" + df.format(calcularCosto()) + "\n";
    }
}