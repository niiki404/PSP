package ejercicio5;

public class MiHilo implements Runnable{
  String nombre;

    public MiHilo(String nombre) {
        this.nombre = nombre;
        this.run();
    }

   /* @Override
    public void run() {

    }*/
}
