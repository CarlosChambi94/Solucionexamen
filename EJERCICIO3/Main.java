package SOLUCIONARIO.EJERCICIO3;

import SOLUCIONARIO.EJERCICIO2.Parqueo;

public class Main {
    public class Principal {
        public static void main(String[] args) {
            Parqueo parqueo = new Parqueo(5, 3);

            parqueo.registrarVehiculo(0, "1245axd", "Luis Jairo", 2, 5);
            parqueo.registrarVehiculo(1, "3456gib", "Marcia Lira", 9, 12);
            parqueo.registrarVehiculo(2, "2576lux", "Pablo Rubio", 10, 12);
            parqueo.registrarVehiculo(3, "3221lip", "Rosa Jux", 10, 13);
            parqueo.registrarVehiculo(4, "3465ikk", "Saul Lopez", 10, 11);

            System.out.println("=== Vehículos registrados ===");
            parqueo.mostrarVehiculos();

            System.out.println("\n=== Salida de vehículo con placa '3456gib' ===");
            parqueo.salidaVehiculo("3456gib");

            System.out.println("\n=== Ingresos Totales ===");
            System.out.println("Ingreso total de todos los vehículos: " + parqueo.ingresoTotal() + " Bs");

            int k = 2;
            System.out.println("Ingreso total de vehículos que estuvieron " + k + " horas: " + parqueo.ingresoPorHoras(k) + " Bs");
        }
    }
    }