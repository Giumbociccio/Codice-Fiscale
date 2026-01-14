import java.util.*;

public class Main {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("Inserisci dati:\nNome: ");
		String nome = s.nextLine();
		System.out.print("Cognome: ");
		String cognome = s.nextLine();
		System.out.print("Data di nascita (gg/mm/aaaa): ");
		String data = s.nextLine();
		System.out.print("Sesso (M/F): ");
		String sesso = s.nextLine();

		String luogo = "";
		boolean comuneCorretto = false;
		while (!comuneCorretto) {
			System.out.print("Luogo di nascita (comune): ");
			luogo = s.nextLine().toUpperCase();
			
			comuneCorretto = CF.comuni.containsKey(luogo);
			if (!comuneCorretto) {
				System.out.println("Comune non trovato!");
			}
		}

		CF CF = new CF(nome, cognome, data, sesso, luogo);
		System.out.print("Codice fiscale: " + CF);

	}

// Codice Fiscale:
// Cognome Nome Anno Mese Giorno(Femmine +40) Comune Lettera
// Cognome: 1ª consonante, 2ª cons., 3ª cons. / (1ª vocale)
// Nome: 1ª consonante, 3ª cons., 4ª cons./1ª cons., 2ª cons / 3ª cons / (1ª vocale)
// Comune: se straniero, Z+codice del paese

}