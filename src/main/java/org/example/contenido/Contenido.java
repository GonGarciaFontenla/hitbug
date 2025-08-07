package org.example.contenido;

import java.util.ArrayList;
import java.util.List;

public abstract class Contenido {
    private String nombre;

    public void renombrar(String otroNombre){
        this.nombre = otroNombre;
    }

    public List<Contenido> getContenido(){
        List<Contenido> contenido = new ArrayList<>();
        contenido.add(this);
        return contenido;
    }

    public String getTitulo(){
        return this.nombre;
    }
}
