package it.tutticonnessi.lezione1;

public class Rettangolo {

	public static void main(String[] args) {
		
		// 1. Dichiarazione delle variabili (input)
		
		double base = 7.5;
		double altezza = 4.2;
		
		
		// 2. Calcoli Matemateci
		double area = base * altezza;
		
		System.out.println("---- Dati del Rettangolo -----");
		System.out.println("Base :"+ base);
		System.out.println("Altezza :"+ altezza);
		System.out.println("L'area è uguale a :"+ area);
		
		
		
	}
	
	
	public void stampaMsg(String msg) {
		System.out.println("Msg stampato :"+msg);
	}

}
