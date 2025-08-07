package org.example;

import org.example.contenido.Contenido;

public interface Accion {
    public void aplicarEn(Bag bag);
    public void deshacer(Bag bag);
}
