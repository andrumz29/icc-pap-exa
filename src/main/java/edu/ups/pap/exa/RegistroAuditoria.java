package edu.ups.pap.exa;

import java.util.ArrayList;
import java.util.List;


public final class RegistroAuditoria implements Registro {
    private final Registro siguiente;
    private final List<Intento> intentos = new ArrayList<>();

    public RegistroAuditoria(Registro siguiente) {
        this.siguiente = null;
        // TODO: this.siguiente = Objects.requireNonNull(siguiente);
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        
        // TODO

        if(solicitud==null){
            return false;
        }

        return false;
    }

    public List<Intento> historial() {
        // TODO: return List.copyOf(intentos);
        for (Intento intento : intentos) {
            intento.aceptada();
        }
        return null;
    }
}
