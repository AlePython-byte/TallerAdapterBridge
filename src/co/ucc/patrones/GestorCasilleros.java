package co.ucc.patrones;

public class GestorCasilleros {
    private final int maxBasicos = 4;
    private final int maxPremium = 3;

    private int disponiblesBasicos = 4;
    private int disponiblesPremium = 3;

    public boolean hayDisponibilidad(String tipo) {
        if ("Básico".equals(tipo)) {
            return disponiblesBasicos > 0;
        }
        return disponiblesPremium > 0;
    }

    public boolean ocupar(String tipo) {
        if (!hayDisponibilidad(tipo)) {
            return false;
        }

        if ("Básico".equals(tipo)) {
            disponiblesBasicos--;
        } else {
            disponiblesPremium--;
        }

        return true;
    }

    public boolean liberar(String tipo) {
        if ("Básico".equals(tipo)) {
            if (disponiblesBasicos < maxBasicos) {
                disponiblesBasicos++;
                return true;
            }
            return false;
        } else {
            if (disponiblesPremium < maxPremium) {
                disponiblesPremium++;
                return true;
            }
            return false;
        }
    }

    public String getResumen() {
        return "Básicos disponibles: " + disponiblesBasicos
                + " | Premium disponibles: " + disponiblesPremium;
    }
}