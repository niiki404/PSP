package Ejercicio5_2;

public class PrintNameRunnable implements Runnable{
    Thread hilo;

    public PrintNameRunnable(String nombre) {
       hilo = new Thread(this, nombre);
       hilo.start();
    }

    @Override
    public void run() {
        System.out.println(String nombre);
    }
}
