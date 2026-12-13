package Common;

public abstract class vozilo {
	private String registracija;
	private int uuid_vlasnika;
	
	public vozilo(String registracija, int uuid_vlasnika) {
		setRegistracija(registracija);
		setUuid_vlasnika(uuid_vlasnika);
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

	public int getUuid_vlasnika() {
		return uuid_vlasnika;
	}

	public void setUuid_vlasnika(int uuid_vlasnika) {
		if (uuid_vlasnika < 0) {
			throw new IllegalArgumentException("UUID Vlasnika nije validan.");
		}
		this.uuid_vlasnika = uuid_vlasnika;
	}

	public abstract String odrediTipMesta();
	
	@Override
	public String toString() {
		return registracija + " | "+String.valueOf(uuid_vlasnika);
	}
}
