package ejerciciosud2.ejercicio18.reto;

/*  @author:   */

public class Palillo {
	
	private int numeroPalillo;
    private boolean enUso= false;
	
	public Palillo(int palillo) {
		this.numeroPalillo =palillo;
	}

	public int getNumeroPalillo() {
		return numeroPalillo;
	}

	public void setNumeroPalillo(int numeroPalillo) {
		this.numeroPalillo = numeroPalillo;
	}
    public synchronized void coger() {
        while (enUso) {
            try {
                wait();//espera si esta en uso
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            enUso = true;
        }
    }
        public synchronized void soltar(){
            enUso=false;
            notifyAll();//notifica a los hilos en espera
        }

}
