package edu.ups.pap.exa;

public final class ServicioRegistro implements Registro {
    
    //OBSERVER 
    public ServicioRegistro(Registro registro) {
         registro.registrar(null);
        // TODO
    }

    public void suscribir(OyenteRegistro oyente) {

        suscribir(oyente);
        // TODO
    }

    public void desuscribir(OyenteRegistro oyente) {
        // TODO
        desuscribir(oyente);
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        

            if(solicitud != null){
                //codigo valido
                return registrar(solicitud);
        }
        
      
      
        // TODO
        return false;
    }
}
