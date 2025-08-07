package org.example;

import org.example.contenido.Contenido;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Bag extends Contenido {
    private List<Contenido> contenido = new ArrayList<>();
    private final List<User> colaboradores = new ArrayList<>();
    private User owner;
    private final List<HitRequest> hitRequests = new ArrayList<>();
    private List<Hit> hitsAprobados = new ArrayList<>();

    public Bag(Contenido contenido) {
        this.contenido.add(contenido);
    }

    public List<Contenido> listarContenido() {
        List<Contenido> contenidoListar = new ArrayList<>();
        contenido.forEach(c -> contenidoListar.addAll(c.getContenido()));
        return contenidoListar;
    }

    public List<Contenido> getContenido() {
        return this.listarContenido();
    }

    public void addContenido(Contenido contenido) {
        this.contenido.add(contenido);
    }

    public void eliminarContenido(Contenido contenido) {
        this.contenido.remove(contenido);
    }

    public void addColaborador(User user) {
        this.colaboradores.add(user);
    }

    public void removeColaborador(User user) {
        this.colaboradores.remove(user);
    }

    public Contenido buscarPorNombre(String nombre) {
        return contenido.stream()
                .filter(c -> Objects.equals(c.getTitulo(), nombre))
                .findFirst()
                .orElse(null);
    }

    public void aprobarHitRequest(HitRequest hitRequest) {
        hitRequest.aprobarHitRequest();
        hitRequests.remove(hitRequest);
    }

    public void rechazarHitRequest(HitRequest hitRequest) {
        hitRequests.remove(hitRequest);
    }

    public List<Contenido> listarEstadoAnterior(String commit) {
        List<Contenido> contenidoActual = this.contenido;
        int i = 1;
        while(!Objects.equals(hitsAprobados.get(i).getCommit(), commit)) {
            i++;
        }
        deshacerNHits(i);
        List<Contenido> contenidoPasado = List.copyOf(this.listarContenido());
        this.contenido = contenidoActual;
        return contenidoPasado;
    }

    public void deshacerNHits(int N) {
        for(int i = 0; i < N; i++) {
            hitsAprobados.get(i).deshacerHit();
        }
    }

    public void agregarHit(Hit hit) {
        hitsAprobados.add(hit);
    }
}
