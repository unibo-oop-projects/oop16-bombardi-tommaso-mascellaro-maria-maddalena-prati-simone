package model.admin;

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
	public String getSeasonDetails() {
		switch (this) {
			case HIGH_SEASON:		return "Dicembre-Gennaio";
			case MID_SEASON:		return "Febbraio-Marzo";
			default:				return "Altro Periodo";
		}
	}	
	
    public String toString() {
        return this.toString();
    }

}
