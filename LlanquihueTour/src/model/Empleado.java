package model;


public class Empleado extends Persona {

    private String cargo;
    private Double salario;
    private Direccion direccion;

    public Empleado(String nombre, String rut, String telefono, String comuna, String cargo, Double salario, Direccion direccion) {
        super(nombre, rut, telefono, comuna);
        this.cargo = cargo;
        this.salario = salario;
        this.direccion = direccion;

    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "Cargo:" + cargo + "Salario:" + salario + "Direccion:" + direccion;
    }
}

