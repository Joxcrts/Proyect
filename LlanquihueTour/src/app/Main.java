package app;
import model.Empleado;
import model.Direccion;
import model.Persona;

public class Main {
    public static void main(String[] args) {
        Direccion nombreVariable = new Direccion("avenida bornono", "concon", "2510000");
        Persona nombreVarible = new Persona("cata", "21701654-1", "+56953436034", "concon");
        Empleado nombreVariables =  new Empleado("joxan", "213124141","+56923468732", "concon","Conductor",1000000.0 , nombreVariable );

        System.out.println(nombreVariable);
        System.out.println(nombreVarible);
        System.out.println(nombreVariables);

    }

}