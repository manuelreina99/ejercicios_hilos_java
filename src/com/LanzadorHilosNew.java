package com;

public class LanzadorHilosNew {

	public static void main(String[] args) throws InterruptedException {
        Thread h1 = new Thread(new Hilo("runnable"));
        h1.start();
        
        try {
        	Thread.sleep(50);
        }catch(Exception ex) {
        	ex.printStackTrace();
        }
        
       
        System.out.println(h1.getName() + " -> " + h1.getState());
    }

}
