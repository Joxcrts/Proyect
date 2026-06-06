package model;

public class Direccion {
    private  String calle;
    private  String comuna;
    private  String codigoPostal;


    public Direccion(String calle,String comuna, String codigoPostal){
        this.calle = calle;
        this.comuna = comuna;
        this.codigoPostal = codigoPostal;

    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    @Override
    public String toString() {
        return "Calle:" + calle + "Comuna:" + comuna + "Codigo postal: " + codigoPostal;
    }
}