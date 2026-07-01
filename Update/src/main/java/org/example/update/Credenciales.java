package org.example.update;

public class Credenciales {
    private int id;
    private String nombre;
    private String apellido;
    private int cedula;

    public Credenciales(int id, String nombre, String apellido, int cedula) {
        this.id = id;
        this.nombre= nombre;
        this.apellido = apellido;
        this.cedula = cedula;
    }

    public Credenciales(){

    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }
}
