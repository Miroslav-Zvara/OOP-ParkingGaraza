package Common;

public class kombi extends vozilo{
	private double kapacitet_m3;
	
	public kombi(String r, int uuid_vlasnika) {
		super(r,uuid_vlasnika);
		setKapacitet_m3(10);
	}

	public double getKapacitet_m3() {
		return kapacitet_m3;
	}

	public void setKapacitet_m3(double kapacitet_m3) {
		if (!Double.isFinite(kapacitet_m3)) throw new IllegalArgumentException("Kapacitet mora biti konacni broj.");
		if (kapacitet_m3 <= 0) throw new IllegalArgumentException("Kapacitet mora biti pozitivni broj.");
		this.kapacitet_m3 = kapacitet_m3;
	}
	
	@Override
	public String odrediTipMesta() {
		return "Produzeno";
	}
}
