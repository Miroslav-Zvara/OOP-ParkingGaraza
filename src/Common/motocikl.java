package Common;

public class motocikl extends vozilo {
	private int kubikaza;
	
	public motocikl(String r, int uuid_vlasnika) {
		super(r,uuid_vlasnika);
		setKubikaza(125);
	}
	
	public motocikl(String r, int uuid_vlasnika, int kubikaza) {
		super(r,uuid_vlasnika);
		setKubikaza(kubikaza);
	}
	
	public int getKubikaza() {
		return kubikaza;
	}


	public void setKubikaza(int kubikaza) {
		if (kubikaza < 1) {
			throw new IllegalArgumentException("Kubikaza ne moze biti 0 ili niza.");
		}
		this.kubikaza = kubikaza;
	}


	@Override
	public String odrediTipMesta() {
		return "Moto";
	}
}
