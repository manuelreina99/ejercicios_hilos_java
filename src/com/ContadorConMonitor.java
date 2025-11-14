package com;

public class ContadorConMonitor {
	private static int contador=0;
	private static Object MONITOR=new Object();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread t1=new Thread(
				()->{
					String name=Thread.currentThread().getName();
					for(int i=0;i<1000;i++) {
						synchronized(MONITOR) {
							System.out.println("soy"+ Thread.currentThread().getName());
							contador ++;
						}
						
					}
				});
		
		Thread t2=new Thread(
				()->{
					for(int i=0;i<1000;i++) {
						synchronized(MONITOR) {
							System.out.println("soy"+ Thread.currentThread().getName());
							contador ++;
						}
						
					}
				});
				
		t1.start();
		t2.start();
		try {
			
		}catch(Exception ex) {
			
		}
	}

}
