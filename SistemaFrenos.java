enum TipoFreno { TAMBOR, DISCO }
enum TipoDisco { SOLIDO, VENTILADO }

class Disco {
    TipoDisco tipo;
    double grosorActual, grosorMinimo;
    Disco(TipoDisco tipo, double actual, double minimo) {
        this.tipo = tipo; this.grosorActual = actual; this.grosorMinimo = minimo;
    }
    boolean necesitaCambio() { return grosorActual < grosorMinimo; }
}

class ABS {
    boolean presente, testigoEncendido;
    ABS(boolean presente, boolean testigoEncendido) {
        this.presente = presente; this.testigoEncendido = testigoEncendido;
    }
    boolean enFallo() { return presente && testigoEncendido; }
}

public class SistemaFrenos {
    public static void main(String[] args) {
        Disco disco = new Disco(TipoDisco.VENTILADO, 21.5, 22.0);
        ABS abs = new ABS(true, false);

        if (disco.necesitaCambio()) System.out.println(" Cambiar disco de freno.");
        else System.out.println(" Disco en buen estado.");

        if (abs.enFallo()) System.out.println(" Revisar sistema ABS.");
        else System.out.println(" ABS funcionando correctamente.");
    }
}
