package com;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread hilo= new Thread(()->{
			System.out.println("Soy:"+ Thread.currentThread().getName());
			try {
				
				
				Thread.sleep(500);

			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		
	});
		Thread hilo2= new Thread(()->{
			System.out.println("Soy:"+ Thread.currentThread().getName());
			try {
				
				Thread.sleep(500);

			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		
	});
		
		System.out.println("Estado antes de start:"+ hilo.getState());
		hilo.start();
		
		
		try {
			
			hilo.join();
			System.out.println("Estado despues de start:"+ hilo.getState());
			System.out.println("is alive?:"+ hilo.isAlive());

		}catch(InterruptedException e) {
			
		}
		
		if(hilo.isAlive()==false) {
			hilo2.start();
			System.out.println("Estado despues de start:"+ hilo2.getState());

		}
		
	}

}
