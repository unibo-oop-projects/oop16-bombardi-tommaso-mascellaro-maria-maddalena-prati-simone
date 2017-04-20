package model.admin.enums;

public enum Season {
	
	HIGH_SEASON,
	MID_SEASON,
	OFF_SEASON;
	
	//DESCRIZIONE STAGIONE
	public String getSeasonDescription() {
		switch (this) {
			case HIGH_SEASON:		return "Alta Stagione";
			case MID_SEASON:		return "Media Stagione";
			default:				return "Bassa Stagione";
		}
	}
	//DETTAGLI STAGIONE
	public String getSeasonDetail() {
		switch (this) {
			case HIGH_SEASON:		return "Dicembre-Gennaio";
			case MID_SEASON:		return "Febbraio-Marzo";
			default:				return "Altro Periodo";
		}
	}
	//PERCENTUALE STAGIONE
	public double getSeasonRate() {
		switch (this) {
			case HIGH_SEASON:		return 1.25;
			case MID_SEASON:		return 1.00;
			default:				return 0.75;
		}
	}
	
    public String toString() {
        return this.toString();
    }

}
