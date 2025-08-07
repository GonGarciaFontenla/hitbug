package org.example;

import org.example.contenido.Contenido;

public class RemoverContenido implements Accion {
    private Contenido contenido;

    public void aplicarEn(Bag bag) {
        bag.eliminarContenido(contenido);
    }

    public void deshacer(Bag bag) {
        bag.addContenido(contenido);
    }
}