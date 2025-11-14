public class HiloConRunnable {
    public static void main(String[] args) {
        Thread thread2 = new Thread(() ->
                System.out.println("Hola soy tu segundo hilo con lambda"));
        thread2.start();

        Thread thread3 = new Thread(new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Hola soy el tercer con clase anonima");
            }
        }));


        thread3.start();
    }

}
