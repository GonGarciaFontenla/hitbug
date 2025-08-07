package org.example;

import java.util.ArrayList;
import java.util.List;

public class Hit {
    private final Bag bag;
    private final String commit;
    private final List<Accion> acciones = new ArrayList<>();

    public Hit(Bag bag, String commit) {
        this.bag = bag;
        this.commit = commit;
    }

    public void aplicarHit() {
        acciones.forEach(a -> a.aplicarEn(this.bag));
        bag.agregarHit(this);
    }

    public void deshacerHit() {
        acciones.forEach(a -> a.deshacer(this.bag));
    }

    public void agregarAccion(Accion accion) {
        acciones.add(accion);
    }

    public String getCommit() {
        return commit;
    }
}
