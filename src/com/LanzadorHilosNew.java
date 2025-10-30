package com;

public class LanzadorHilosNew {

	public static void main(String[] args) throws InterruptedException {
        Thread h1 = new Thread(new Hilo("runnable"));
        h1.start();
        
       
        System.out.println(h1.getName() + " -> " + h1.getState());
        Thread.sleep(50);
    }

}
