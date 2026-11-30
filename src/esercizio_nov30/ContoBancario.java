package esercizio_nov30;

public class ContoBancario {
	double saldo, versamento, prelievo, totale, nuovoTotale, interesse, totaleAggiornato; // dichiarazione delle variabili di tipo double
	public int contoID;

	
	public void mostraInfoConto() { // metodo di stampa dei conti bancari
		totale = saldo + versamento;
		nuovoTotale = saldo + versamento - prelievo;
		interesse = nuovoTotale * 0.03;
		totaleAggiornato = nuovoTotale + interesse; 
		
		System.out.println("Conto bancario: " + contoID);
		System.out.println("Saldo iniziale: " + saldo + " euro");
		System.out.println("Versamento: " + versamento + " euro");
		System.out.println("Saldo aggiornato: " + totale + " euro");
		System.out.println("Prelievo: " + prelievo + " euro");
		System.out.println("Saldo aggiornato: " + nuovoTotale + " euro");
		System.out.println("Saldo aggiornato con interesse del 3%: " + totaleAggiornato + " euro");
		
	}
	
	
}
