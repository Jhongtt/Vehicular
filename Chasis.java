public class Chasis {
    private String tipo;       // Monocasco, Body-on-Frame, Tubular, Space Frame
    private double longitud;   // en metros
    private double anchura;    // en metros
    private double altura;     // en metros
    private double peso;       // en kilogramos

    // Constructor
    public Chasis(String tipo, double longitud, double anchura, double altura, double peso) {
        this.tipo = tipo;
        this.longitud = longitud;
        this.anchura = anchura;
        this.altura = altura;
        this.peso = peso;
    }

    // Métodos getters
    public String getTipo() { return tipo; }
    public double getLongitud() { return longitud; }
    public double getAnchura() { return anchura; }
    public double getAltura() { return altura; }
    public double getPeso() { return peso; }

    // Método para mostrar información
    public void mostrarInfo() {
        System.out.println("Chasis: " + tipo +
                           " | Dimensiones (LxAxH): " + longitud + "m x " + anchura + "m x " + altura + "m" +
                           " | Peso: " + peso + " kg");
    }
}
