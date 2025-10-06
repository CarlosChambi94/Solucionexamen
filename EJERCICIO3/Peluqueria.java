package SOLUCIONARIO.EJERCICIO3;

public class Peluqueria extends Negocio{
    public Peluqueria(String nombre, String propetario, int ganancias){
        super(nombre, propetario, ganancias);
        this.nombre=nombre;
        this.propetario= propetario;
        this.ganancias= ganancias;
    }

    public Peluqueria(String nombre, String propetario){
        super(nombre, propetario, 0);
        this.nombre=nombre;
        this.propetario= propetario;
        this.ganancias= 0;
    }
    public Peluqueria(String nombre){
        super(nombre, "fabri", 0);
        this.nombre=nombre;
        this.propetario= "fabri";
        this.ganancias= 0;
    }


}
