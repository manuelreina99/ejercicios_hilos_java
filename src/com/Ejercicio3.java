package com;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		Thread hilo= new Thread(()->{
			for(int i=1;i<=5;i++) {
				System.out.println("soy"+Thread.currentThread().getName() + " i:"+ i);
				try {
					
					
					Thread.sleep(1000);

				}catch(InterruptedException e) {
					
				}
			}
		});
		hilo.start();
		
		for(int i=1;i<=10;i++) {
			System.out.println("soy"+Thread.currentThread().getName() + " i:"+ i);
			try {
				
				
				Thread.sleep(1000);

			}catch(InterruptedException e) {
				
			}
		}
		
	}
	
}
