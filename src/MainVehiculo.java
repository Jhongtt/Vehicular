
import java.util.Scanner;

class Vehiculo {
         
        private String marca, modelo, identificacion, color, tipo, combustible;
        private int año, kilometros;

        public Vehiculo(String marca, String modelo, String identificacion, String color, String tipo, String combustible, int año, int kilometros) {
            this.marca = marca;
            this.modelo = modelo;
            this.identificacion = identificacion;
            this.color = color;
            this.tipo = tipo;
            this.combustible = combustible;
            this.año = año;
            this.kilometros = kilometros;
        }
         //metodos modifcadores
         public void setMarca(String a) {marca = a;}
            public void setModelo(String m) {modelo = m;}
            public void setIdentificacion(String i) {identificacion = i;}
            public void setColor(String c) {color = c;}
            public void setTipo(String t) {tipo = t;}
            public void setCombustible(String c) {combustible = c;}
            public void setAño(int a) {año = a;}
            public void setKilometros(int k) {kilometros = k;

    }
        //metodos de acceso
        public String getMarca() {return marca;}
            public String getModelo() {return modelo;}
            public String getIdentificacion() {return identificacion;}
            public String getColor() {return color;}
            public String getTipo() {return tipo;}
            public String getCombustible() {return combustible;}
            public int getAño() {return año;}
            public int getKilometros() {return kilometros;}

            public void mostrarVehiculo() {
                System.out.println("\nMarca:" +getMarca());
                System.out.println("\nModelo: " + getModelo());
                System.out.println("\nIdentificación: " + getIdentificacion());
                System.out.println("\nColor: " + getColor());
                System.out.println("\nTipo: " + getTipo());
                System.out.println("\nCombustible: " + getCombustible());
                System.out.println("\nAño: " + getAño());
                System.out.println("\nKilómetros: " + getKilometros());
            }

    }

    public class MainVehiculo {
        
        static Scanner scanner = new Scanner(System.in);
        public static void main(String[] args) {
          String marca, modelo, identificacion, color, tipo, combustible;
          int año, kilometros;
          System.out.println("Ingrese la marca del vehículo:");
            marca = scanner.nextLine();
            System.out.println("Ingrese el modelo del vehículo:");
            modelo = scanner.nextLine();
            System.out.println("Ingrese la identificación del vehículo:");
            identificacion = scanner.nextLine();
            System.out.println("Ingrese el color del vehículo:");
            color = scanner.nextLine();
            System.out.println("Ingrese el tipo del vehículo:");
            tipo = scanner.nextLine();
            System.out.println("Ingrese el combustible del vehículo:");
            combustible = scanner.nextLine();
            System.out.println("Ingrese el año del vehículo:");
            año = scanner.nextInt();
            System.out.println("Ingrese los kilómetros del vehículo:");
            kilometros = scanner.nextInt();
            Vehiculo vehiculo1 = new Vehiculo(marca, modelo, identificacion, color, tipo, combustible, año, kilometros);
            vehiculo1.mostrarVehiculo();

    }
}


