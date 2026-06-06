package model;

public class Persona {
    private String nombre;
    private String rut;
    private String telefono;
    private String comuna;

    public Persona(String nombre,String rut, String telefono,String comuna){
        this.nombre = nombre;
        this.rut = rut;
        this.telefono = telefono;
        this.comuna = comuna;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    @Override
    public String toString(){
        return "Nombre:"+ nombre + "Rut:" + rut + "Telefono:" + telefono + "Comuna:" + comuna;
    }
}
