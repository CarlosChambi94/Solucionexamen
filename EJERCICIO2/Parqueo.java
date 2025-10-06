package SOLUCIONARIO.EJERCICIO2;
public class Parqueo {
    private int nv;
    private double tarifa;
    private String[][] vehiculo;
    private Tiempo[][] tiempo;
    public Parqueo(int nv, double tarifa) {
        this.nv = nv;
        this.tarifa = tarifa;
        vehiculo = new String[nv][2];
        tiempo = new Tiempo[nv][2];
    }

    // Registrar un vehículo con su tiempo
    public void registrarVehiculo(int i, String placa, String conductor, int horaIngreso, int horaSalida) {
        vehiculo[i][0] = placa;
        vehiculo[i][1] = conductor;
        tiempo[i][0] = new Tiempo(horaIngreso, horaSalida);
    }

    // a)
    public void salidaVehiculo(String placa) {
        for (int i = 0; i < nv; i++) {
            if (vehiculo[i][0] != null && vehiculo[i][0].equalsIgnoreCase(placa)) {
                Tiempo t = tiempo[i][0];
                int horas = t.getHorasParqueo();
                double pago = horas * tarifa;

                System.out.println("Vehículo con placa: " + vehiculo[i][0]);
                System.out.println("Conductor: " + vehiculo[i][1]);
                System.out.println("Horas: " + horas);
                System.out.println("Debe pagar: " + pago + " Bs");
                return;
            }
        }
        System.out.println("No se encontró el vehículo con placa " + placa);
    }

    // b1) C
    public double ingresoTotal() {
        double total = 0;
        for (int i = 0; i < nv; i++) {
            if (vehiculo[i][0] != null) {
                total += tiempo[i][0].getHorasParqueo() * tarifa;
            }
        }
        return total;
    }

    // b2) Calcular
    public double ingresoPorHoras(int k) {
        double total = 0;
        for (int i = 0; i < nv; i++) {
            if (vehiculo[i][0] != null && tiempo[i][0].getHorasParqueo() == k) {
                total += tiempo[i][0].getHorasParqueo() * tarifa;
            }
        }
        return total;
    }

    //mostrar
    public void mostrarVehiculos() {
        System.out.println("Placa\tConductor\tEntrada\tSalida");
        for (int i = 0; i < nv; i++) {
            if (vehiculo[i][0] != null) {
                System.out.println(
                        vehiculo[i][0] + "\t" +
                                vehiculo[i][1] + "\t" +
                                tiempo[i][0].getHoraIngreso() + "\t" +
                                tiempo[i][0].getHoraSalida()
                );
            }
        }
    }
}

