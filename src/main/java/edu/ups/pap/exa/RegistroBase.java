package edu.ups.pap.exa;

public final class RegistroBase implements Registro {

    //Constructor público sin argumentos. boolean registrar(Solicitud solicitud) acepta si la solicitud y su código existen y el código no está vacío ni compuesto solo por espacios en blanco según String.isBlank(). El correo se verifica en otra etapa.
     public RegistroBase() {
    }
    

    @Override
    public boolean registrar(Solicitud solicitud) {
        
        // TODO
        if(solicitud != null){
                //codigo valido
                return false;
        }
        
        String codigo = solicitud.codigo();

        if(codigo==null || codigo.isBlank() ){
            return false;
        }

        return true;
    }

   
}
