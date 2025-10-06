package SOLUCIONARIO.EJERCICIO2;

public class Vehiculo {
    private String placa;
    private String conductor;

    public Vehiculo(String placa, String conductor) {
        this.placa = placa;
        this.conductor = conductor;
    }

    public String getPlaca() {
        return placa;
    }

    public String getConductor() {
        return conductor;
    }
}