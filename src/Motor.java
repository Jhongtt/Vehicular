// Run these commands in a terminal, not inside the Java source file
    // Clase Motor
public class Motor {
    // Atributos (estado del motor)
    private int potencia;   // en caballos de fuerza
    private boolean encendido;

    // Constructor
    public Motor(int potencia) {
        this.potencia = potencia;
        this.encendido = false;
    }

    // Métodos (comportamiento del motor)
    public void encender() {
        if (!encendido) {
            encendido = true;
            System.out.println("Motor encendido con " + potencia + " HP.");
        } else {
            System.out.println("El motor ya está encendido.");
        }
    }

    public void apagar() {
        if (encendido) {
            encendido = false;
            System.out.println("Motor apagado.");
        } else {
            System.out.println("El motor ya está apagado.");
        }
    }

    public boolean isEncendido() {
        return encendido;
    }

    public int getPotencia() {
        return potencia;
    }
}

class Vehiculo {
    private String modelo;
    private Motor motor;

    public Vehiculo(String modelo, int potenciaMotor) {
        this.modelo = modelo;
        this.motor = new Motor(potenciaMotor);
    }

    public void arrancar() {
        System.out.println("Arrancando coche " + modelo + "...");
        motor.encender();
    }

    public void detener() {
        System.out.println("Deteniendo coche " + modelo + "...");
        motor.apagar();
    }
}

class Main {
    public static void main(String[] args) {
        Vehiculo coche = new Vehiculo("Toyota Supra", 330);
        coche.arrancar();   // Enciende el motor
        coche.detener();    // Apaga el motor
    }
}

