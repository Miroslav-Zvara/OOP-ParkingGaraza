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
}
