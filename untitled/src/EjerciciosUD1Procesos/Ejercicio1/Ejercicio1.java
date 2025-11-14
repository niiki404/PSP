package EjerciciosUD1Procesos.Ejercicio1;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

public class Ejercicio1 {
    public static void main(String[] args) {
       /* Runtime runtime = Runtime.getRuntime();
        String comando = "notepad";
        Process proces;*/
        try {
            Process proces = Runtime.getRuntime().exec("notepad");

        } catch (IOException excIO) {
            System.out.println("Error en: ");


        }catch (Exception e) {
            System.out.println("error");
        }
        }
}
