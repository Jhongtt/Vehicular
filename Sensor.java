class Sensor {
    private String tipo;       // Ej: "Velocidad", "Temperatura", "Presión"
    private double valor;      // Lectura actual
    private String unidad;     // Ej: "km/h", "°C", "bar"
    private boolean activo;    // Estado del sensor

    // Constructor
    public Sensor(String tipo, String unidad) {
        this.tipo = tipo;
        this.unidad = unidad;
        this.valor = 0.0;
        this.activo = true;
    }

    // Métodos
    public void actualizarValor(double nuevoValor) {
        if (activo) {
            this.valor = nuevoValor;
        }
    }

    public void desactivar() { this.activo = false; }
    public void activar() { this.activo = true; }

    public void mostrarInfo() {
        System.out.println("Sensor: " + tipo);
        System.out.println("Valor: " + valor + " " + unidad);
        System.out.println("Estado: " + (activo ? "Activo" : "Inactivo"));
    }

    // Ejemplo de uso
    public static void main(String[] args) {
        Sensor velocidad = new Sensor("Velocidad", "km/h");
        velocidad.actualizarValor(85.5);

        Sensor temperatura = new Sensor("Temperatura", "°C");
        temperatura.actualizarValor(92.3);

        velocidad.mostrarInfo();
        temperatura.mostrarInfo();
    }
}
