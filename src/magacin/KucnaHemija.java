package magacin;

import java.time.LocalDate;

public class KucnaHemija extends Artikl {

	private LocalDate rokTrajanja;

	public LocalDate getRokTrajanja() {
		return rokTrajanja;
	}

	public void setRokTrajanja(LocalDate rokTrajanja) throws Exception {
		if (rokTrajanja.isBefore(LocalDate.now())) {
			throw new Exception("Rok trajanja ne sme da bude iz proslosti");
		}
	}

	@Override
	public String toString() {
		return "KucnaHemija [rokTrajanja=" + rokTrajanja + "]" + super.toString();
	}

	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		return super.equals(obj);
	}
}
