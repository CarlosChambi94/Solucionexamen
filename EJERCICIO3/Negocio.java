package SOLUCIONARIO.EJERCICIO3;

public class Negocio {
    public String nombre, propetario;
    public int ganancias;

    public Negocio(String nombre, String propetario, int ganancias) {
        this.nombre = nombre;
        this.propetario = propetario;
        this.ganancias = ganancias;
    }

    public int getGanancias(){
        return ganancias;
    }
    public String getNombre(){
        return nombre;
    }

    public void mostrar(){
        System.out.println("Nombre: " + nombre + "Propetario: " + propetario + "Ganancias: " +  ganancias);
    }

    public boolean comparar(Negocio otro){
        boolean igual = false;
        if(this.nombre.equalsIgnoreCase(otro.getNombre()) && this.ganancias==otro.getGanancias()){
            igual= true;
            System.out.println("son iguales ");
        }
        else {
            System.out.println("no lo son");
        }
        return igual;
    }





}
