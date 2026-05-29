package com.krakedev.TallerExcepciones;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Test {
    private static final Logger log = LoggerFactory.getLogger(Test.class);

    public static void main(String[] args) {
        String telefonoPrueba = "123";
        
        try {
            ValidarContacto.validarTelefono(telefonoPrueba);
            GuardarContacto.guardar("Maria", "Gomez", telefonoPrueba);
            LeerContacto.leer();
            log.info("Proceso terminado correctamente");
        } catch (IllegalArgumentException e) {
            log.error("Error: " + e.getMessage());
        }
    }
}