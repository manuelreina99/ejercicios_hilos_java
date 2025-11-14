package com;

public class Ejercicio6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread hilo= new Thread(()->{
			System.out.println("Soy:"+ Thread.currentThread().getName());
			try {
				
				
				Thread.sleep(3000);

			}catch(InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("FIN");
		
	});
		hilo.start();
		
		try {
			
			hilo.join(1000);
			
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		if(hilo.isAlive()==false) {
			System.out.println("el hilo no esta vivo");
		}else {
			System.out.println("El hilo esta vivo");
		}
		
	}

}
