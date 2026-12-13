package Common;

public class automobil extends vozilo{
	private int brojSedista;
	
	public automobil(String r, int uuid_vlasnika) {
		super(r,uuid_vlasnika);
		setBrojSedista(5);
	}
	
	public automobil(String r, int uuid_vlasnika, int broj_sedista) {
		super(r,uuid_vlasnika);
		setBrojSedista(broj_sedista);
	}
	
	public int getBrojSedista() {
		return brojSedista;
	}

	public void setBrojSedista(int brojSedista) {
		if (brojSedista < 1) throw new IllegalArgumentException("Broj sedista mora veci od 0.");
		this.brojSedista = brojSedista;
	}

	@Override
	public String odrediTipMesta() {
		return "Standardno";
	}
}
