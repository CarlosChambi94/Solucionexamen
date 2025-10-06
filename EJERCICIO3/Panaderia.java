package SOLUCIONARIO.EJERCICIO3;

public class Panaderia extends Negocio{
    public Panaderia(String nombre, String propetario, int ganancias){
        super(nombre, propetario, ganancias);
        this.nombre=nombre;
        this.propetario= propetario;
        this.ganancias= ganancias;
    }
    public Panaderia(String nombre, String propetario){
        super(nombre, propetario, 0);
        this.nombre=nombre;
        this.propetario= propetario;
        this.ganancias= 0;
    }
    public Panaderia(String nombre){
        super(nombre, "juan", 0);
        this.nombre=nombre;
        this.propetario= "juan";
        this.ganancias= 0;
    }





}
