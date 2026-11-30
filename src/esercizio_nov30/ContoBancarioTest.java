package esercizio_nov30;

public class ContoBancarioTest {

	public static void main(String[] args) {
		
		ContoBancario mioContoBancario = new ContoBancario(); // conto bancario 1
		
		
		mioContoBancario.contoID = 00001;
		mioContoBancario.saldo = 1000;
		mioContoBancario.mostraInfoConto(); // stampa l'ID del conto e il saldo
		mioContoBancario.versamento(300);
		mioContoBancario.prelievo(50);
		mioContoBancario.interesse(3);
		
		
		
		System.out.println(); //rigo vuoto 
		
		ContoBancario tuoContoBancario = new ContoBancario(); // conto bancario 2
		
		tuoContoBancario.contoID = 00002;
		tuoContoBancario.saldo = 1300;
		tuoContoBancario.mostraInfoConto();// stampa l'ID del conto e il saldo
		tuoContoBancario.prelievo(100);
		tuoContoBancario.interesse(3);
		
		System.out.println(); //rigo vuoto
		
		ContoBancario suoContoBancario = new ContoBancario(); // conto bancario 3
		
		suoContoBancario.contoID = 00003;
		suoContoBancario.saldo = 2500;
		suoContoBancario.mostraInfoConto();// stampa l'ID del conto e il saldo
		suoContoBancario.versamento(70);
		suoContoBancario.prelievo(200);
		suoContoBancario.versamento(100);
		suoContoBancario.interesse(6);
		
		
		
		

	}

}
