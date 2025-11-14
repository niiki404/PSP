package ejercicio5;



public class Ejercicio5 {
    static void main() {

       MiHilo hilo1 = new MiHilo("A");
       hilo1.start();
       MiHilo hilo2 = new MiHilo("B");
       hilo2.start();
       MiHilo hilo3 = new MiHilo("C");
       hilo3.start();

    }

}
