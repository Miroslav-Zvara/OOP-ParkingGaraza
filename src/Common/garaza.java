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
}
