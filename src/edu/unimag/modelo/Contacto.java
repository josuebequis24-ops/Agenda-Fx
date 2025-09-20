package edu.unimag.modelo;

public class Contacto {

    private int codContacto;
    private String nombreContacto;
    private String telefonoContacto;

    public Contacto() {
    }

    public Contacto(int codContacto, String nombreContacto, String telefonoContacto) {
        this.codContacto = codContacto;
        this.nombreContacto = nombreContacto;
        this.telefonoContacto = telefonoContacto;
    }

    public int getCodContacto() {
        return codContacto;
    }

    public void setCodContacto(int codContacto) {
        this.codContacto = codContacto;
    }

    public String getNombreContacto() {
        return nombreContacto;
    }

    public void setNombreContacto(String nombreContacto) {
        this.nombreContacto = nombreContacto;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    @Override
    public String toString() {
        return "Contacto: "
                + codContacto + ", "
                + nombreContacto + ", "
                + telefonoContacto;
    }

}
