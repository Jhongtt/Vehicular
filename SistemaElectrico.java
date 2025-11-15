public class SistemaElectrico {
    private String bateria;     // Ej: 12V 70Ah, Litio-ion
    private String luces;       // Ej: Faros LED, luces traseras LED, DRL
    private String sensores;    // Ej: TPMS, ABS, proximidad, luz ambiente

    // Constructor
    public SistemaElectrico(String bateria, String luces, String sensores) {
        this.bateria = bateria;
        this.luces = luces;
        this.sensores = sensores;
    }

    // Métodos getters
    public String getBateria() {
        return bateria;
    }

    public String getLuces() {
        return luces;
    }

    public String getSensores() {
        return sensores;
    }

    // Método para mostrar información
    public void mostrarInfo() {
        System.out.println("Sistema Eléctrico:");
        System.out.println(" - Batería: " + bateria);
        System.out.println(" - Luces: " + luces);
        System.out.println(" - Sensores: " + sensores);
    }
}
