package com.kodewala.IntCal;

public class IntCal {
	
	private static IntCal intcal;
	private IntCal() {
		
	}

	public synchronized static IntCal getInstance() {
		
		if(intcal==null) {
			
			System.out.println("First time object creation.....");
			intcal = new IntCal();
		}
		return intcal;
		
	}
}
