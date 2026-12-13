package Common;

import java.time.LocalDateTime;

public class parking_karta {
	private int broj_karte;
	private LocalDateTime vremeUlaska;
	private LocalDateTime vremeIzlaska;
	private String registracija;
	private int[] parkingMesto;
	private boolean aktivna;
	
	public parking_karta(int id) {
		setBroj_karte(id);
	}
	
	public void aktiviraj(vozilo v, parking_mesto p) {
		if (v == null) throw new IllegalArgumentException("Vozilo ne postoji.");
		if (p == null) throw new IllegalArgumentException("Parking mesto ne postoji.");
		if (isAktivna()) throw new IllegalArgumentException("Ova parking karta je vec aktivna.");
		if (vremeIzlaska != null) throw new IllegalArgumentException("Ova karta je vec jednom aktivirana i deaktivirana.");
		
		setVremeUlaska(LocalDateTime.now());
		
		setRegistracija(v.getRegistracija());
		
		int[] mesto = new int[2];
		mesto[0] = p.getSprat();
		mesto[1] = p.getBroj_mesta();
		setParkingMesto(mesto);
		
		setAktivna(true);
	}
	
	public void deaktiviraj() {
		setVremeIzlaska(LocalDateTime.now());
		setAktivna(false);
	}
	
	public int getBroj_karte() {
		return broj_karte;
	}
	public void setBroj_karte(int broj_karte) {
		if (broj_karte < 0 ) throw new IllegalArgumentException("Broj karte mora biti 0 ili veci.");
		this.broj_karte = broj_karte;
	}
	public LocalDateTime getVremeUlaska() {
		return vremeUlaska;
	}
	public void setVremeUlaska(LocalDateTime vremeUlaska) {
		if (vremeUlaska == null) throw new IllegalArgumentException("Vreme ulaska ne sme biti prazno.");
		this.vremeUlaska = vremeUlaska;
	}
	public LocalDateTime getVremeIzlaska() {
		return vremeIzlaska;
	}
	public void setVremeIzlaska(LocalDateTime vremeIzlaska) {
		if (vremeUlaska == null) throw new IllegalArgumentException("Vreme ulaska ne sme biti prazno.");
		if (vremeIzlaska == null) throw new IllegalArgumentException("Vreme izlaska ne sme biti prazno.");
		if (vremeIzlaska.isBefore(vremeUlaska)) throw new IllegalArgumentException("Vreme izlaska mora biti posle ulaska.");
		this.vremeIzlaska = vremeIzlaska;
	}
	public String getRegistracija() {
		return registracija;
	}
	public void setRegistracija(String registracija) {
		if (registracija == null || registracija.isBlank()) {
			throw new IllegalArgumentException("Registracija ne sme biti prazna.");
		}
		this.registracija = registracija;
	}
	public int[] getParkingMesto() {
		if (parkingMesto == null) {
	        return new int[] { -1, -1 };
	    }
		
		int[] kopija = parkingMesto.clone();
		return kopija;
	}
	public void setParkingMesto(int[] parkingMesto) {
		if (parkingMesto == null) throw new IllegalArgumentException("Nedozvoljeno parking mesto.");
		if (parkingMesto.length != 2) throw new IllegalArgumentException("Parking mesto mora imati samo 2 elementa(sprat i broj mesta).");
		if (parkingMesto[0] <= -1 || parkingMesto[1] <= -1) throw new IllegalArgumentException("Nedozvoljeno parking mesto.");
		
		int[] kopija = parkingMesto.clone();
		this.parkingMesto = kopija;
	}
	public boolean isAktivna() {
		return aktivna;
	}
	public void setAktivna(boolean aktivna) {
		this.aktivna = aktivna;
	}
	
	@Override
	public String toString() {
		String ulazTekst = vremeUlaska != null ? vremeUlaska.toString() : "nije postavljeno";
		String izlazTekst = vremeIzlaska != null ? vremeIzlaska.toString() : "nije postavljeno";
		String mestoTekst = (parkingMesto != null && parkingMesto.length == 2) ? "sprat " + parkingMesto[0] + ", mesto " + parkingMesto[1] : "nije dodeljeno";

		return "Karta #" + broj_karte + " [registracija: " + registracija
				+ ", mesto: " + mestoTekst
				+ ", ulazak: " + ulazTekst
				+ ", izlazak: " + izlazTekst
				+ ", " + (aktivna ? "aktivna" : "neaktivna") + "]";
	}

}
