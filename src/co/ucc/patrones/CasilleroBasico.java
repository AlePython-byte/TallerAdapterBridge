package co.ucc.patrones;

public class CasilleroBasico extends Casillero {

    public CasilleroBasico(String usuario, int horas, MetodoAcceso metodoAcceso) {
        super(usuario, horas, metodoAcceso);
    }

    @Override
    public String getTipo() {
        return "Básico";
    }

    @Override
    public double getTarifaBase() {
        return 2000;
    }
}