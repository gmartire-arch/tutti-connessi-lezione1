package it.tutticonnessi.lezione1.oop;

public class GestioneBanca {

	public static void main(String[] args) {
		
		
		ContoBancario contoDiFrancescoRanieri = new ContoBancario("Francesco Ranieri", 15000.00);
		
		System.out.println("Saldo Iniziale di Francesco :"+contoDiFrancescoRanieri.getSaldo());
		
		contoDiFrancescoRanieri.deposita(500.00);
		contoDiFrancescoRanieri.preleva(20000.00);
		
		
		System.out.println("Saldo Finale di Francesco :"+contoDiFrancescoRanieri.getSaldo());
		
		
		
		
	}

}
