package esercizio_nov30;

public class ContoBancarioTest {

	public static void main(String[] args) {
		
		ContoBancario mioContoBancario = new ContoBancario(); // conto bancario 1
		
		mioContoBancario.contoID = 00001;
		mioContoBancario.saldo = 1000;
		mioContoBancario.versamento = 300;
		mioContoBancario.prelievo = 50;
		
		mioContoBancario.mostraInfoConto();
		
		System.out.println(); //
		
		ContoBancario tuoContoBancario = new ContoBancario(); // conto bancario 2
		
		tuoContoBancario.contoID = 00002;
		tuoContoBancario.saldo = 1300;
		tuoContoBancario.prelievo = 100;
		
		tuoContoBancario.mostraInfoConto();
		

	}

}
