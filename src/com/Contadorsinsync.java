package com;

public class Contadorsinsync {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int contador=0;
		
		Thread t2= new Thread(()->{
			System.out.println("Soy" + Thread.currentThread().getName());
			for(int i=0;i<10;i++){
				contador ++;
				};
				
			
		
		
	}

}
