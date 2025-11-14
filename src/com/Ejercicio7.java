package com;

public class Ejercicio7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread hilo= new Thread(()->{
			
			System.out.println("Soy:"+ Thread.currentThread().getName());
			int contador=0;
			try {
				while (!Thread.currentThread().isInterrupted()) {
					contador++;
					System.out.println(contador);
					Thread.sleep(500);
				}
				
				

			}catch(InterruptedException e) {
				
				
			}
			System.out.println("FIN");
		
	});
		hilo.start();
		
		try {
			
			hilo.sleep(2000);
			hilo.interrupt();
			
		}catch(InterruptedException e) {
			System.out.println("El hilo ha sido interrumpido");
		}

	}

}
