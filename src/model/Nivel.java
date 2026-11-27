package model;

public class Nivel {
    private static final int BARCOS_POR_SERIE = 12;
    private static final int MAXIMO_BARCOS_EN_PANTALLA = 3;
    private static final double DEMORA_ENTRE_BARCOS = 90; // ticks
    

    private int barcosPorSalir;
    private double ticksParaProximoBarco;
    private BarcoFactory barcoFactory;

    public Nivel(BarcoFactory barcoFactory) {
        barcosPorSalir = BARCOS_POR_SERIE;
        ticksParaProximoBarco = DEMORA_ENTRE_BARCOS;
        this.barcoFactory = barcoFactory;
    }

    public void avanzar() {
        ticksParaProximoBarco--;
    }

    public boolean puedeSalirBarco(int barcosEnPantalla) {
        return barcosPorSalir > 0
                && barcosEnPantalla < MAXIMO_BARCOS_EN_PANTALLA
                && ticksParaProximoBarco <= 0;
    }

    public Barco crearBarco() {
        barcosPorSalir--;
        ticksParaProximoBarco = DEMORA_ENTRE_BARCOS;
        Barco barco = this.barcoFactory.crearBarco();
        System.out.println("Sale un barco nuevo. Quedan por salir: " + barcosPorSalir);
        return barco;
    }
}