package com;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Runnable ej1= ()->System.out.println("hola desde un hilo");
		ej1.run();
		Thread hilo = new Thread(ej1);
		
		System.out.println("hola desde el main");
		hilo.run();
	}

}
