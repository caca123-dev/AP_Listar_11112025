package com.example.ap_listar_11112025;

public class Rol {
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String nombre;
    public String descripcion;
    public Rol(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }
    // Constructor sin parámetros
    public Rol() {
        // Puedes dejar el constructor vacío o inicializar los campos con valores predeterminados si lo prefieres
        this.nombre = "";
        this.descripcion = "";
    }
    @Override
    public String toString(){
        return this.nombre;
    }
}
