package esercizio_nov30;

public class ContoBancario {
	double saldo; // Il saldo reale, il cui valore sale e scende
	public int contoID; // numero identificativo dei conti bancari.
	
	

		public void mostraInfoConto() { // metodo di stampa dei conti bancari

			System.out.println("Conto bancario: " + contoID);
			System.out.println("Saldo iniziale: " + saldo + " euro");
	}
		
		public void saldoBancario() {
			
		}
	
		public void versamento(double importo) { // metodo di versamento
			saldo = saldo + importo;
			System.out.println("Versamento: " + importo + " euro");
			System.out.println("Saldo aggiornato: " + saldo + " euro");
	}
	
		public void prelievo(double importo) { //metodo del prelievo
			saldo = saldo - importo;
			System.out.println("Prelievo: " + importo + " euro");
			System.out.println("Saldo aggiornato: " + saldo + " euro");
			
		}
		
		public void interesse(double percentuale) { //metodo di tasso con interesse
				double interesse = saldo * (percentuale / 100);
				saldo = saldo + interesse;
				System.out.println("Saldo con interesse del " + percentuale + "%: "+ saldo + " euro");
				
		
	}
	
		
	
}
