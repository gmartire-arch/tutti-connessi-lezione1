package it.tutticonnessi.lezione1.oop;

public class ContoBancario {

	private String titolare;
	private double saldo;
	
	public ContoBancario(String titolareIniziale, double saldoIniziale) {
		this.titolare = titolareIniziale;
		this.saldo = saldoIniziale;
	}
	
	public ContoBancario() {

	}
	
	
	public double getSaldo() {
		return this.saldo;
	}
	
	
	public void deposita(double importo) {
		if(importo >0) {
			saldo += importo;
			System.out.println("Depositati "+importo +" Euro");
		}
	}
	
	public void preleva(double importo) {
		if(importo >0 && importo <= saldo) {
			saldo += importo;
			System.out.println("Prelevati "+importo +" Euro");
		} else {
			System.err.println("Operazione fallita : Saldo insufficiente per prelevare.");
		}
	}
	
}
