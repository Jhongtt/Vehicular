import java.time.LocalDate;

class RegistroVehicular {
    private String matricula;
    private String propietario;
    private LocalDate fechaRegistro;

    // Constructor
    public RegistroVehicular(String matricula, String propietario, LocalDate fechaRegistro) {
        this.matricula = matricula;
        this.propietario = propietario;
        this.fechaRegistro = fechaRegistro;
    }

    // Métodos getters
    public String getMatricula() { return matricula; }
    public String getPropietario() { return propietario; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }

    // Método para mostrar información
    public void mostrarInfo() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Propietario: " + propietario);
        System.out.println("Fecha de registro: " + fechaRegistro);
    }

    // Ejemplo de uso
    public static void main(String[] args) {
        RegistroVehicular registro = new RegistroVehicular(
            "ABC-123", 
            "Juan Pérez", 
            LocalDate.of(2023, 5, 10)
        );
        registro.mostrarInfo();
    }
}

