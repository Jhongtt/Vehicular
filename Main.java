import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class Mantenimiento {
    private String descripcion;
    private LocalDate fecha;
    private boolean realizado;

    public Mantenimiento(String descripcion, LocalDate fecha, boolean realizado) {
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.realizado = realizado;
    }

    public String getDescripcion() { return descripcion; }
    public LocalDate getFecha() { return fecha; }
    public boolean isRealizado() { return realizado; }

    @Override
    public String toString() {
        return (realizado ? "✅ Realizado: " : "📅 Programado: ") +
               descripcion + " en " + fecha;
    }
}

class HistorialMantenimiento {
    private List<Mantenimiento> mantenimientos = new ArrayList<>();

    public void agregarMantenimiento(Mantenimiento m) {
        mantenimientos.add(m);
    }

    public void mostrarHistorial() {
        System.out.println("=== Historial de Mantenimientos ===");
        for (Mantenimiento m : mantenimientos) {
            System.out.println(m);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        HistorialMantenimiento historial = new HistorialMantenimiento();

        // Ejemplos de mantenimientos realizados y programados
        historial.agregarMantenimiento(new Mantenimiento("Cambio de aceite", LocalDate.of(2025, 5, 10), true));
        historial.agregarMantenimiento(new Mantenimiento("Revisión de frenos", LocalDate.of(2025, 11, 20), false));
        historial.agregarMantenimiento(new Mantenimiento("Cambio de llantas", LocalDate.of(2025, 8, 15), true));
        historial.agregarMantenimiento(new Mantenimiento("Alineación y balanceo", LocalDate.of(2025, 12, 5), false));

        // Mostrar historial completo
        historial.mostrarHistorial();
    }
}
