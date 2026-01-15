import java.util.*;

public class Main {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);

		System.out.print("CODICE FISCALE\nInserisci dati\nNome: ");
		String nome = s.nextLine();

		System.out.print("Cognome: ");
		String cognome = s.nextLine();

		System.out.print("Data di nascita (gg/mm/aaaa): ");
		String data = s.nextLine();

		System.out.print("Sesso (M/F): ");
		String sesso = s.nextLine();

		String luogo = "";

		while (true) {
			System.out.print("Luogo di nascita (comune): ");
			luogo = s.nextLine().toUpperCase();
			
			if (CF.comuni.containsKey(luogo)) {
				break;
			}
			System.out.println("Comune non trovato!");
		}

		CF CF = new CF(nome, cognome, data, sesso, luogo);
		System.out.print("\nCodice fiscale: " + CF);

	}
}