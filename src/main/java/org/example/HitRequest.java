package org.example;

public class HitRequest {
    private final Hit hit;
    private Estado estado;

    public HitRequest(Hit hit) {
        this.hit = hit;
    }

    public void aprobarHitRequest() {
        hit.aplicarHit();
    }

    public void modificarEstado(Estado estado) {
        this.estado = estado;
    }
}
