package EjerciciosUD1Procesos.Ejercicio1;
import java.io.IOException;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class Ejercicio2 {
    public static void main(String[] args) {

        ProcessBuilder processBuilder = new ProcessBuilder("ping wwww.google.com");

        processBuilder.inheritIO();
        try {
            Process process = processBuilder.start();
            boolean GoogExit = process.waitFor(3, TimeUnit.MINUTES);
        } catch (IOException eIO) {
            System.err.println("Error al arrancar el proceso" + eIO.getMessage());
        } catch (InterruptedException e) {
            System.err.println("Error ha sido interrumpido");
        }catch (Exception e){
            System.err.println("Error"+e.getMessage());
        }

    }
}
