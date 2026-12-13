package Common;

public class parking_mesto {
	private int broj_mesta;
	private int sprat;
	private String tip_mesta;
	private boolean status_zauzetosti;
	
	public parking_mesto(int sprat, int broj_mesta, String tip_mesta) {
		setSprat(sprat);
		setBroj_mesta(broj_mesta);
		setTip_mesta(tip_mesta);
		setStatus_zauzetosti(false);
	}

	public int getBroj_mesta() {
		return broj_mesta;
	}
	public void setBroj_mesta(int broj_mesta) {
		if (broj_mesta < 0) {
			throw new IllegalArgumentException("Broj mesta ne sme biti ispod 0.");
		}
		this.broj_mesta = broj_mesta;
	}
	public int getSprat() {
		return sprat;
	}
	public void setSprat(int sprat) {
		if (sprat < 0) {
			throw new IllegalArgumentException("Sprat ne sme biti ispod 0.");
		}
		this.sprat = sprat;
	}
	public String getTip_mesta() {
		return tip_mesta;
	}
	public void setTip_mesta(String tip_mesta) {
		if (tip_mesta == null || tip_mesta.isBlank()) {
			throw new IllegalArgumentException("Tip mesta ne sme biti prazan.");
		}
		this.tip_mesta = tip_mesta;
	}
	
	public boolean isStatus_zauzetosti() {
		return status_zauzetosti;
	}
	public void setStatus_zauzetosti(boolean status_zauzetosti) {
		this.status_zauzetosti = status_zauzetosti;
	}
	
	@Override
	public String toString() {
		return "Mesto " + broj_mesta + " (sprat " + sprat + ", tip: " + tip_mesta + ", "
				+ (status_zauzetosti ? "zauzeto" : "slobodno") + ")";
	}

}
