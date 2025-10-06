package SOLUCIONARIO.EJERCICIO3;

public class Salteñeria extends Negocio{
    public Salteñeria(String nombre, String propetario, int ganancias){
        super(nombre, propetario, ganancias);
        this.nombre=nombre;
        this.propetario= propetario;
        this.ganancias= ganancias;
    }

    public Salteñeria(String nombre, String propetario){
        super(nombre, propetario, 0);
        this.nombre=nombre;
        this.propetario= propetario;
        this.ganancias= 0;
    }
}
