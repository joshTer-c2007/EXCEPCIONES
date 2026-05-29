package com.krakedev.TallerExcepciones;

import java.io.FileWriter;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GuardarContacto {
    private static final Logger log = LoggerFactory.getLogger(GuardarContacto.class);

    public static void guardar(String nombre, String apellido, String telefono) {
        FileWriter fw = null;
        try {
            fw = new FileWriter("contactos.txt", true);
            fw.write(nombre + "\n");
            fw.write(apellido + "\n");
            fw.write(telefono + "\n");
            log.info("Contacto guardado exitosamente");
        } catch (IOException e) {
            log.error("Error al guardar el contacto", e);
        } finally {
            if (fw != null) {
                try {
                    fw.close();
                } catch (IOException e) {
                    log.error("Error al cerrar el archivo", e);
                }
            }
        }
    }
}