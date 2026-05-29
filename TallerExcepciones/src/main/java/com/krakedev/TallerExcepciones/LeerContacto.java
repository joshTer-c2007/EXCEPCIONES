package com.krakedev.TallerExcepciones;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LeerContacto {
    private static final Logger log = LoggerFactory.getLogger(LeerContacto.class);

    public static void leer() {
        FileReader fr = null;
        BufferedReader br = null;
        try {
            fr = new FileReader("contactos.txt");
            br = new BufferedReader(fr);
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
            log.info("Archivo leido correctamente");
        } catch (FileNotFoundException e) {
            log.error("Archivo no encontrado", e);
        } catch (IOException e) {
            log.error("Error al leer el archivo", e);
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    log.error("Error al cerrar el archivo", e);
                }
            }
        }
    }
}