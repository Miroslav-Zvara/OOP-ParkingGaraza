package Common;
import java.util.ArrayList;
import java.time.LocalDateTime;

public class garaza {
	private String adresa;
	private String naziv;
	
	public String getAdresa() {
		return adresa;
	}
	public void setAdresa(String adresa) {
		if (adresa == null || adresa.isBlank()) throw new IllegalArgumentException("Adresa je prazna.");
		this.adresa = adresa;
	}
	
	public String getNaziv() {
		return naziv;
	}
	public void setNaziv(String naziv) {
		if (naziv == null || naziv.isBlank()) throw new IllegalArgumentException("Naziv je prazan.");
		this.naziv = naziv;
	}
	
	//KOLEKCIJE
	
	private ArrayList<korisnik> korisnici = new ArrayList<korisnik>();
	private ArrayList<vozilo> vozila = new ArrayList<vozilo>();
	private ArrayList<parking_mesto> mesta = new ArrayList<parking_mesto>();
	private ArrayList<parking_karta> karte = new ArrayList<parking_karta>();
	
	//METODE ZA ISPIS
	
	public void ispisiKorisnike() {
		for (korisnik k : korisnici) {
			System.out.println(k);
		}
	}
	
	public void ispisiVozila() {
		for (vozilo v : vozila) {
			System.out.println(v);
		}
	}
	
	public void ispisiMesta() {
		for (parking_mesto p : mesta) {
			System.out.println(p);
		}
	}
	
	public void ispisiKarte() {
		for (parking_karta pk : karte) {
			System.out.println(pk);
		}
	}
	
	//METODE ZA PRONALAZENJE
	
	public korisnik pronadjiKorisnika(int id) {
		for (korisnik k : korisnici) {
			if (k.getUuid() == id) {
				return k;
			}
		}
		return null;
	}
	
	public vozilo pronadjiVozilo(String reg) {
		for (vozilo v : vozila) {
			if (v.getRegistracija().equals(reg)) {
				return v;
			}
		}
		return null;
	}
		
	public parking_mesto pronadjiMesto(int sprat, int broj) {
		for (parking_mesto p : mesta) {
			if (p.getBroj_mesta() == broj && p.getSprat() == sprat) {
				return p;
			}
		}
		return null;
	}
		
	public int[] pronadjiMestoVozila(String registracija) {
		int[] rezultat = new int[2];
		rezultat[0] = -1;
		rezultat[1] = -1;
			
		parking_karta pk = pronadjiAktivnuKartuVozila(registracija);
		if (pk == null) return rezultat;
		rezultat = pk.getParkingMesto();
			
		return rezultat;
	}
		
	public parking_karta pronadjiAktivnuKartuVozila(String registracija) {
		for (parking_karta pk : karte) {
				
				
			if (!pk.isAktivna()) continue;
			if (!pk.getRegistracija().equals(registracija)) continue;
				
				
			return pk;
		}
		return null;
	}
		
	public parking_karta pronadjiAktivnuKartuMesta(parking_mesto p) {
		parking_karta rezultat = null;
			
		for (parking_karta pk : karte) {
			int[] pk_mesto = pk.getParkingMesto();
				
			if (pk_mesto[0] != p.getSprat() || pk_mesto[1] != p.getBroj_mesta()) continue;
			if (!pk.isAktivna()) continue;
			rezultat = pk;
		}
			
		return rezultat;
	}

	//METODA ZA DODAVANJE KORISNIKA
	
	public korisnik dodajKorisnika(String ime, String prezime, String email, String telefon) {
		korisnik k = new korisnik(korisnici.size());
		k.inputData(ime, prezime, email, telefon);
		korisnici.add(k);
		return k;
	}
		
		
	//METODE ZA UPRAVLJANJE VOZILIMA
		
	public vozilo dodajVozilo(String tip_vozila, String registracija, int uuid_vlasnika) {
		vozilo v = null;
			
		if (tip_vozila == null || tip_vozila.isBlank()) throw new IllegalArgumentException("Tip vozila mora biti izabran.");
			
		v = pronadjiVozilo(registracija);
		if (v != null) {
			throw new IllegalArgumentException("Vozilo pod ovom registracijom vec postoji.");
		}
			
			
		switch(tip_vozila) {
		case "Automobil":
			v = new automobil(registracija, uuid_vlasnika);
			break;
		case "Kombi":
			v = new kombi(registracija, uuid_vlasnika);
			break;
		case "Motocikl":
			v = new motocikl(registracija, uuid_vlasnika);
			break;
		default:
			throw new IllegalArgumentException("Tip vozila nije validan.");
		}
			
		vozila.add(v);
		return v;
	}
		
	public void ukloniVozilo(String registracija) {
		//Ukloni vozilo iz liste vozila
		vozilo v = pronadjiVozilo(registracija);
		if (v == null) throw new IllegalArgumentException("Vozilo ne postoji.");
			
		vozila.remove(vozila.indexOf(v));
			
		//Oslobodi zauzeto parking mesto
		int[] rezultat = pronadjiMestoVozila(registracija);
		parking_mesto p = null;
		if (rezultat[0] != -1 && rezultat[1] != -1) {
			p = pronadjiMesto(rezultat[0], rezultat[1]);
			if (p != null) p.setStatus_zauzetosti(false);
		}

		//Oznaci kartu kao neaktivnu
		parking_karta pk = pronadjiAktivnuKartuVozila(registracija);
		if (pk != null) {
			pk.deaktiviraj();
		}
	}
		
		
	//METODE ZA UPRAVLJANJE MESTIMA
		
	public parking_mesto dodajMesto(int sprat, int broj_mesta, String tip_mesta) {
			
		//Proveri da li mesto postoji
		if (pronadjiMesto(sprat,broj_mesta) != null) {
			throw new IllegalArgumentException("Mesto vec postoji.");
		}
			
		//Dodaj mesto
		parking_mesto novo = new parking_mesto(sprat,broj_mesta,tip_mesta);
		mesta.add(novo);
		return novo;
	}
		
	public void ukloniMesto(int sprat, int broj_mesta) {
		//Proveri da li mesto postoji
		parking_mesto p = pronadjiMesto(sprat,broj_mesta);
		if (p == null) return;
			
		//Deaktiviraj aktivne karte
		parking_karta pk = pronadjiAktivnuKartuMesta(p);
		if (pk != null) {
			pk.setAktivna(false);
		}
			
		//Ukloni mesto
		mesta.remove(mesta.indexOf(p));
	}
		
	//METODE ZA UPRAVLJANJE KARTAMA
		
	public parking_karta dodajKartu() {
		parking_karta nova = new parking_karta(karte.size());
		karte.add(nova);
		return nova;
	}

	
	//PARKIRANJE VOZILA
	
	public void parkirajVoziloNaMesto(vozilo v, parking_mesto p) {
		if (v == null) throw new IllegalArgumentException("Vozilo ne postoji.");
		if (p == null) throw new IllegalArgumentException("Mesto ne postoji.");
		
		//Proveri da li je mesto zauzeto
		if (p.isStatus_zauzetosti()) {
			throw new IllegalArgumentException("Parking mesto je vec zauzeto.");
		}
		
		//Proveri da li je to vozilo vec negde parkirano.
		int[] rezultat = pronadjiMestoVozila(v.getRegistracija());
		if (rezultat[0] != -1 && rezultat[1] != -1) {
			throw new IllegalArgumentException("Vozilo je vec parkirano na drugom mestu.");
		}
		
		if (!v.odrediTipMesta().equals(p.getTip_mesta())) {
			throw new IllegalArgumentException("Neispravan tip mesta za vozilo.");
		}
		
		//Dodaj vozilo
		vozilo v_provera = pronadjiVozilo(v.getRegistracija());
		if (v_provera == null) {
			vozila.add(v);
		}
		
		p.setStatus_zauzetosti(true);
		
		//Evidentiraj kartu
		parking_karta pk = dodajKartu();
		pk.aktiviraj(v, p);
	}
	
	public void ukloniVoziloSaMesta(String registracija) {
		
		//Proveri da li se vozilo nalazi u garazi
		int[] rezultat = pronadjiMestoVozila(registracija);
		if (rezultat[0] == -1 && rezultat[1] == -1) {
			throw new IllegalArgumentException("Vozilo se ne nalazi u garazi.");
		}
		
		//Proveri da li vraceno parking mesto postoji
		parking_mesto p = pronadjiMesto(rezultat[0], rezultat[1]);
		if (p == null) {
			throw new IllegalArgumentException("Mesto nije pronadjeno.");
		}
		
		//Ukloni vozilo sa parking mesta
		vozilo v = pronadjiVozilo(registracija);
		if (v==null) {
			throw new IllegalArgumentException("Vozilo ne postoji.");
		}
		
		p.setStatus_zauzetosti(false);
		
		//Oznaci kartu kao neaktivnu
		parking_karta pk = pronadjiAktivnuKartuVozila(registracija);
		if (pk != null) {
			pk.deaktiviraj();
		}
	}
}
