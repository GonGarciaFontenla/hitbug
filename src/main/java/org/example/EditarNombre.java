package org.example;

import org.example.contenido.Contenido;

public class EditarNombre implements Accion {
    private final String nombreViejo;
    private final String nombreNuevo;

    public EditarNombre(String nombreViejo, String nombreNuevo) {
        this.nombreViejo = nombreViejo;
        this.nombreNuevo = nombreNuevo;
    }

    public void aplicarEn(Bag bag) {
       Contenido contenido = bag.buscarPorNombre(nombreViejo);
       contenido.renombrar(nombreNuevo);
    }

    public void deshacer(Bag bag) {
        Contenido contenido = bag.buscarPorNombre(nombreNuevo);
        contenido.renombrar(nombreViejo);
    }
}
