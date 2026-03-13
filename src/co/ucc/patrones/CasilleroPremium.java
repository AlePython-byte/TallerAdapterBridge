package co.ucc.patrones;

public class CasilleroPremium extends Casillero {

    public CasilleroPremium(String usuario, int horas, MetodoAcceso metodoAcceso) {
        super(usuario, horas, metodoAcceso);
    }

    @Override
    public String getTipo() {
        return "Premium";
    }

    @Override
    public double getTarifaBase() {
        return 3500;
    }

    @Override
    public double calcularCosto() {
        return (getTarifaBase() * horas) + 1500;
    }
}