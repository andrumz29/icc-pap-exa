package edu.ups.pap.exa;

public final class RegistroCorreo implements Registro {
    // private final Registro siguiente;

    public RegistroCorreo(Registro siguiente) {
        // TODO
    }

    /**
     * (non-Javadoc)
     * Validar que la solicitud y el correo de esta no sean nulos
     * Validar que cumpla con la expresion regular
     * Validar que se registre siguiente.registrar(solicitud)
     * 
     * @see edu.ups.pap.exa.Registro#registrar(edu.ups.pap.exa.Solicitud)
     */

    //String REGEX == "^[a-z]{3}+(/.[A-Z]{3})+(/.[A-Z]{3})$"
    @Override
    public boolean registrar(Solicitud solicitud) {
        
        // TODO
        if(solicitud==null){
            return false;
        }
         

        return false;
    }
}
