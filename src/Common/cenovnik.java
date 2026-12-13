package Common;

import java.time.Duration;
import java.time.LocalDateTime;

public class cenovnik implements kalkulatorCene {

	@Override
	public double izracunajCenu(String tipMesta, LocalDateTime ulaz, LocalDateTime izlaz) {
		if (tipMesta == null || tipMesta.isBlank()) throw new IllegalArgumentException("Tip mesta je prazan.");
		if (ulaz == null || izlaz == null) throw new IllegalArgumentException("Ulaz i izlaz nesmu biti prazni.");
		if (izlaz.isBefore(ulaz)) {
			throw new IllegalArgumentException("Vreme izlaska ne sme biti pre vremena ulaska.");
		}

		double minuti = Duration.between(ulaz, izlaz).toMinutes();
		double sati = Math.max(1,Math.ceil(minuti / 60.0));

		return sati * cenaPoSatu(tipMesta);
	}

	private double cenaPoSatu(String tipMesta) {
		switch (tipMesta) {
		case "Standardno":
			return 60.0;
		case "Produzeno":
			return 150.0;
		case "Moto":
			return 40.0;
		default:
			throw new IllegalArgumentException("Nepoznat tip mesta: " + tipMesta);
		}
	}
}
