import java.util.Scanner;


public class Transmision {
    private String tipo;      // Manual, Automatica, CVT, Secuencial
    private int marchas;      // Numero de velocidades
    private String traccion;  // FWD, RWD, AWD, 4x4

    // Constructor
    public Transmision(String tipo, int marchas, String traccion) {
        this.tipo = tipo;
        this.marchas = marchas;
        this.traccion = traccion;
    }

    // Metodos getters
    public String getTipo() {
        return tipo;
    }

    public int getMarchas() {
        return marchas;
    }

    public String getTraccion() {
        return traccion;
    }

    // Metodo para mostrar informacion
    public void mostrarInfo() {
        System.out.println("Transmision: " + tipo + 
                           " | Marchas: " + marchas + 
                           " | Traccion: " + traccion);
    }
}

public class Coche {
    private String modelo;
    private Motor motor;
    private Transmision transmision;

    public Coche(String modelo, int potenciaMotor, String tipoTransmision, int marchas, String traccion) {
        this.modelo = modelo;
        this.motor = new Motor(potenciaMotor);
        this.transmision = new Transmision(tipoTransmision, marchas, traccion);
    }

    public void arrancar() {
        System.out.println("Arrancando coche " + modelo + "...");
        motor.encender();
        transmision.mostrarInfo();
    }

    public void detener() {
        System.out.println("Deteniendo coche " + modelo + "...");
        motor.apagar();
    }
}

