package Views;
import java.util.Scanner;

import Common.*;


public class main {

	private static Scanner skener = new Scanner(System.in);
	private static garaza garaza = new garaza();
	private static cenovnik cenovnik = new cenovnik();
	private static korisnik trenutniKorisnik = null;

	private static void init() {
		korisnik k = garaza.dodajKorisnika("admin","admin","admin@garaze.rs", "0610010001");
		trenutniKorisnik = k;
		
		//Sprat 1 - Produzena mesta
		for (int i = 0; i<20; i++) {
			garaza.dodajMesto(1, i, "Produzeno");
		}
		
		//Sprat 2 - Standardna mesta
		for (int i = 0; i<20; i++) {
			garaza.dodajMesto(2, i, "Standardno");
		}
		
		//Sprat 3 - Moto mesta
		for (int i = 0; i<20; i++) {
			garaza.dodajMesto(3, i, "Moto");			
		}
		
		
	}
		
	private static void prikaziMeni() {
		System.out.println("===== GLAVNI MENI =====");
		System.out.println("Trenutni korisnik: " + (trenutniKorisnik == null ? "nije izabran \n" : trenutniKorisnik.getIme() + " " + trenutniKorisnik.getPrezime() + "\n"));
		System.out.println("1. Dodaj korisnika");
		System.out.println("2. Promeni trenutnog korisnika");
		System.out.println("3. Unesi vozilo u sistem");
		System.out.println("4. Izbrisi vozilo iz sistema");
		System.out.println("5. Parkiraj vozilo");
		System.out.println("6. Isparkiraj vozilo i izracunaj cenu");
		System.out.println("7. Ispisi Mesta");
		System.out.println("8. Ispisi Vozila");
		System.out.println("9. Ispisi Karte");
		System.out.println("0. Izlaz");
	}
		
	private static void dodajKorisnika() {
		System.out.print("Unesite ime: ");
		String ime = skener.nextLine();

		System.out.print("Unesite prezime: ");
		String prezime = skener.nextLine();

		System.out.print("Unesite email: ");
		String email = skener.nextLine();

		System.out.print("Unesite telefon: ");
		String telefon = skener.nextLine();

		korisnik novi = garaza.dodajKorisnika(ime, prezime, email, telefon);
		trenutniKorisnik = novi;
		System.out.println("Korisnik " + ime + " " + prezime + " je dodat kao id " + novi.getUuid() + ".\n");
			
	}
		
	private static void promeniKorisnika() {
		System.out.println("Lista Korisnika: ");
		garaza.ispisiKorisnike();
			
		System.out.print("Unesite ID korisnika: ");
		
		String linija = skener.nextLine().trim();
		if (linija == null || linija.isBlank()) linija = "0";
		int korisnik_id = Integer.parseInt(linija);
		
		korisnik k = garaza.pronadjiKorisnika(korisnik_id);
			
		if (k != null) trenutniKorisnik = k;
	}
		
	private static void unesiVozilo() {
		String tip = null;
		String registracija = null;
			
		System.out.print("Unesite registraciju: ");
		registracija = skener.nextLine();
			
		System.out.println("\nTip vozila: ");
		System.out.println("1. Automobil");
		System.out.println("2. Kombi");
		System.out.println("3. Motocikl");
			
		System.out.print("Unesite opciju: ");
		String linija = skener.nextLine().trim();
		if (linija == null || linija.isBlank()) linija = "1";
		int izbor = Integer.parseInt(linija);
			
		switch(izbor) {
		case 1: tip = "Automobil"; break;
		case 2: tip = "Kombi"; break;
		case 3: tip = "Motocikl"; break;
		default: System.out.println("Nepoznata opcija.");
		}
			
		garaza.dodajVozilo(tip, registracija, trenutniKorisnik.getUuid());
		System.out.println("Vozilo dodato.");

	}
		
	private static void ukloniVozilo() {
		String registracija = null;
			
		System.out.print("Unesite registraciju vozila koje se uklanja: ");
		registracija = skener.nextLine();
			
		izparkirajVozilo(registracija);
			
		garaza.ukloniVozilo(registracija);
		System.out.println("Vozilo uklonjeno.");
	}
		
	private static void parkirajVozilo() {
		String registracija = null;
		int sprat = 0;
		int broj_mesta = 0;
			
		System.out.print("Unesite registraciju vozila koje se parkira: ");
		registracija = skener.nextLine();
			
		System.out.print("Unesite sprat: ");
		String linija = skener.nextLine().trim();
		if (linija == null || linija.isBlank()) linija = "1";
		sprat = Integer.parseInt(linija);
			
		System.out.print("Unesite broj mesta: ");
		String linija2 = skener.nextLine().trim();
		if (linija2 == null || linija2.isBlank()) linija2 = "1";
		broj_mesta = Integer.parseInt(linija2);
			
		vozilo v = garaza.pronadjiVozilo(registracija);
		parking_mesto p = garaza.pronadjiMesto(sprat, broj_mesta);
			
		garaza.parkirajVoziloNaMesto(v, p);
	}
		
	private static void izparkirajVozilo(String reg) {
		String registracija = null;
		double cena = 0;
			
		if (reg == null) {
			//AKO JE IZABRANA OPCIJA 6
			System.out.print("Unesite registraciju vozila koje se uklanja sa parking mesta: ");
			registracija = skener.nextLine();
		} else registracija = reg;
		
		parking_karta pk = garaza.pronadjiAktivnuKartuVozila(registracija);
		if (pk == null) return;
		garaza.ukloniVoziloSaMesta(registracija);
			
		vozilo v = garaza.pronadjiVozilo(registracija);
		cena = cenovnik.izracunajCenu(v.odrediTipMesta(), pk.getVremeUlaska(), pk.getVremeIzlaska());
			
		System.out.println("Ukupna cena za parking je: " + String.valueOf(cena));
	}

		
		
	public static void main(String[] args) {
		init();
		boolean radi = true;

		while (radi) {
			prikaziMeni();
			System.out.print("Unesite opciju: ");
			String linija = skener.nextLine().trim();
			if (linija == null || linija.isBlank()) linija = "0";
			int izbor = Integer.parseInt(linija);

			switch (izbor) {
			case 1:
				dodajKorisnika();
				break;
			case 2:
				promeniKorisnika();
				break;
			case 3:
				unesiVozilo();
				break;
			case 4:
				ukloniVozilo();
				break;
			case 5:
				parkirajVozilo();
				break;
			case 6:
				izparkirajVozilo(null);
				break;
			case 7:
				System.out.println("\n ===PARKING MESTA===");
				garaza.ispisiMesta();
				break;
			case 8:
				System.out.println("\n ===LISTA VOZILA===");
				garaza.ispisiVozila();
				break;
			case 9:
				System.out.println("\n ===PARKING KARTE===");
				garaza.ispisiKarte();
				break;
			case 0:
				radi = false;
				System.out.println("Izlaz iz programa.");
				break;
			default:
				System.out.println("Nepoznata opcija.");
			}
			System.out.println();
		}
		skener.close();
	}
		
}

