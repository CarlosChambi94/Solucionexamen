package SOLUCIONARIO.EJERCICIO2;

public class Tiempo {
    private int horaIngreso;
    private int horaSalida;

    public Tiempo(int horaIngreso, int horaSalida) {
        this.horaIngreso = horaIngreso;
        this.horaSalida = horaSalida;
    }

    public int getHoraIngreso() {
        return horaIngreso;
    }

    public int getHoraSalida() {
        return horaSalida;
    }

    public int getHorasParqueo() {
        return horaSalida - horaIngreso;
    }
}

