public class Neumatico {
    private String marca;     // Ej: Michelin, Pirelli, Goodyear
    private String tamano;    // Ej: 225/45 R17
    private double presion;   // en PSI (libras por pulgada cuadrada)

    // Constructor
    public Neumatico(String marca, String tamano, double presion) {
        this.marca = marca;
        this.tamano = tamano;
        this.presion = presion;
    }

    // Métodos getters
    public String getMarca() {
        return marca;
    }

    public String getTamano() {
        return tamano;
    }

    public double getPresion() {
        return presion;
    }

    // Métodos setters (para ajustar presión, por ejemplo)
    public void setPresion(double presion) {
        this.presion = presion;
    }

    // Método para mostrar información
    public void mostrarInfo() {
        System.out.println("Neumático: " + marca +
                           " | Tamaño: " + tamano +
                           " | Presión: " + presion + " PSI");
    }
}
