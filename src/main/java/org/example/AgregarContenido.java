package org.example;

import org.example.contenido.Contenido;

public class AgregarContenido implements Accion {
    private Contenido contenido;

    public void aplicarEn(Bag bag) {
        bag.addContenido(contenido);
    }

    public void deshacer(Bag bag) {
        bag.eliminarContenido(contenido);
    }
}
