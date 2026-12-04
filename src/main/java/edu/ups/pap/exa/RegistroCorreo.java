package edu.ups.pap.exa;

public final class RegistroCorreo implements Registro {
    private final Registro siguiente;

    public RegistroCorreo(Registro siguiente) {
        // TODO
        this.siguiente = siguiente;
    }

    /**
     * (non-Javadoc)
     * Validar que la solicitud y el correo de esta no sean nulos
     * Validar que cumpla con la expresion regular
     * Validar que se registre siguiente.registrar(solicitud)
     * 
     * @see edu.ups.pap.exa.Registro#registrar(edu.ups.pap.exa.Solicitud)
     */

    //
    @Override
    public boolean registrar(Solicitud solicitud) {
        
        // TODO
        if(solicitud==null){
            return false;
        }
        String correo = solicitud.correo();
         //cadena de validacion de correo 
      if(!correo.matches("^[a-z]{3}+(/.[A-Z]{3})+(/.[A-Z]{3})+(/.[A-Z]{3})+#([A-Z]{9})+$") ){
        return false;
      }
       
       
        return siguiente.registrar(solicitud);
    }
}
