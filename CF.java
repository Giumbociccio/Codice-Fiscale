import java.util.Map;

public class CF {
	private String codice;
	public static Map<String, String> comuni = ComuneLoader.caricaComuni("resources/comuni.csv");

	public CF(String nome, String cognome, String data, String sesso, String luogo) {
		nome = nome.toUpperCase();
		cognome = cognome.toUpperCase();
		sesso = sesso.toUpperCase();
		luogo = luogo.toUpperCase();
		this.codice = CF(nome, cognome, data, sesso, luogo);
	}

	public String toString() {
		return this.codice;
	}
// Codice Fiscale:
// Cognome Nome Anno Mese Giorno(Femmine +40) Comune Lettera
// Cognome: 1ª consonante, 2ª cons., 3ª cons. / (1ª vocale)
// Nome: 1ª consonante, 3ª cons., 4ª cons./1ª cons., 2ª cons / 3ª cons / (1ª vocale)
// Comune: se straniero, Z+codice del paese
// Ultima lettera: codice di controllo	

	public String CF(String nome, String cognome, String data, String sesso, String luogo) {
		String CF = "";
		String surname = surname(cognome);
		String name = name(nome);
		String birth = birth(data, sesso);
		String place = place(luogo);
		CF = surname + name + birth + place;
		CF += letter(CF);
		return CF;
	}

	public String surname(String cognome) {
		String surname = "";
		String cons = consonants(cognome);
		String vocs = vowels(cognome);
		if (cons.length() >= 3) {
			surname = cons.substring(0, 3);
		} else {
			surname = cons + vocs.substring(0, 3 - cons.length());
		}
		return surname;
	}

	public String name(String nome) {
		String name = "";
		String cons = consonants(nome);
		String vocs = vowels(nome);
		if (cons.length() > 3) {
			name = cons.charAt(0) + cons.substring(2, 4);
		} else {
			name = cons + vocs.substring(0, 3 - cons.length());
		}
		return name;
	}

	public String birth(String data, String sesso) {
		String birth = "";
		String[] data_split = data.split("/");
		String day = data_split[0];
		String month = data_split[1];
		month = month(month);
		String year = data_split[2].substring(2, 4);
		if (sesso.equals("F")) {
			day = "" + (Integer.parseInt(day) + 40);
		}
		birth = year + month + day;
		return birth;
	}

	public String month(String month) {
		int month_int = Integer.parseInt(month);
		String[] mesi = { "A", "B", "C", "D", "E", "H", "L", "M", "P", "R", "S", "T" };
		return mesi[month_int - 1];
	}
	
	public String place(String luogo) {
        return comuni.get(luogo);
	}

//	1. convertire i caratteri (pari e dispari) in numeri
//	2. sommarli e fare %26
//	3. convertire il numero in lettera
	public String letter(String CF) {
		int[] nDispari = { 1, 0, 5, 7, 9, 13, 15, 17, 19, 21, 2, 4, 18, 20, 11, 3, 6, 8, 12, 14, 16, 10, 22, 25, 24,
				23 };
		int somma = 0;
		boolean dispari = true;
		int n = 0;
		for (char c : CF.toCharArray()) {
			if (c < 60) {
				n = (int) (c - '0');
			} else {
				n = (int) (c - 'A');
			}
			if (dispari) {
				n = nDispari[n];
			}
			somma += n;
			dispari = !dispari;
		}
		somma %= 26;
		return "" + (char) ('A' + somma);
	}

	public String vowels(String str) {
		String vocs = "";
		for (int i = 0; i < str.length(); i++) {
			if (!consonant(str.charAt(i))) {
				vocs += str.charAt(i);
			}
		}
		return vocs;
	}

	public String consonants(String str) {
		String cons = "";
		for (int i = 0; i < str.length(); i++) {
			if (consonant(str.charAt(i))) {
				cons += str.charAt(i);
			}
		}
		return cons;
	}

	public boolean consonant(char c) {
		boolean consonante = true;
		if (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {
			consonante = false;
		}
		return consonante;
	}
}