package Common;

public class korisnik {
	private int uuid;
	private String ime;
	private String prezime;
	private String email;
	private String telefon;
	
	public korisnik(int uuid) {
		if (uuid < 0) throw new IllegalArgumentException("UUID Korisnika nije dozvoljen.");
		this.uuid = uuid;
	}
	
	public void inputData(String ime, String prezime, String email, String telefon) {
		setIme(ime);
		setPrezime(prezime);
		setEmail(email);
		setTelefon(telefon);
	}
	
	public int getUuid() {
		return uuid;
	}

	public String getIme() {
		return ime;
	}

	public void setIme(String ime) {
		if (ime == null||ime.isBlank()) throw new IllegalArgumentException("Ime ne sme biti prazno.");
		
		this.ime = ime;
	}

	public String getPrezime() {
		return prezime;
	}

	public void setPrezime(String prezime) {
		if (prezime == null||prezime.isBlank()) throw new IllegalArgumentException("Prezime ne sme biti prazno.");
		
		this.prezime = prezime;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		if (email == null||email.isBlank()) throw new IllegalArgumentException("Email ne sme biti prazan.");
		
		this.email = email;
	}

	public String getTelefon() {
		return telefon;
	}

	public void setTelefon(String telefon) {
		if (telefon == null||telefon.isBlank()) throw new IllegalArgumentException("Telefon ne sme biti prazan.");
		
		this.telefon = telefon;
	}
	
	public String toString() {
		return String.valueOf(this.uuid)+"|"+this.ime+" "+this.prezime + " - " + this.email;
	}
}
