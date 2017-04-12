package model.admin;

public enum Instructor {
	
	SKI_1HOUR,
	SKI_2HOURS,
	SKI_3HOURS,
	SNOWBOARD_1HOUR,
	SNOWBOARD_2HOURS,
	SNOWBOARD_3HOURS;
	
	//DESCRIZIONE MAESTRO
	public String getInstructorDescription() {
		switch (this) {
			case SKI_1HOUR:			return "Maestro Di Sci (1 Ora)";
			case SKI_2HOURS:		return "Maestro Di Sci (2 Ore)";
			case SKI_3HOURS:		return "Maestro Di Sci (3 Ore)";
			case SNOWBOARD_1HOUR:	return "Maestro Di Snowboard (1 Ora)";
			case SNOWBOARD_2HOURS:	return "Maestro Di Snowboard (2 Ore)";
			default:				return "Maestro Di Snowboard (3 Ore)";
		}
	}
	//PREZZO MAESTRO
	public double getInstructorPrice(int numSkiers, Season season) {
		double price=0.00;
		double rebateRate=1.00;
		for(int count=1; count<=numSkiers; count++) {
			price=price+(getSinglePersonInstructorPrice(season)*rebateRate);
			rebateRate=rebateRate-0.25;
		}
		return price;
	}
	private double getSinglePersonInstructorPrice(Season season) {
		double highSeasonRate=1.25, midSeasonRate=1.00, lowSeasonRate=0.75;
		switch (season) {
			case HIGH_SEASON:		return highSeasonRate*getSinglePersonPrice();
			case MID_SEASON:		return midSeasonRate*getSinglePersonPrice();
			default:				return lowSeasonRate*getSinglePersonPrice();
		}
	}
	private double getSinglePersonPrice() {
		switch (this) {
			case SKI_1HOUR:			return 30.00;
			case SKI_2HOURS:		return 55.00;
			case SKI_3HOURS:		return 75.00;
			case SNOWBOARD_1HOUR:	return 30.00;
			case SNOWBOARD_2HOURS:	return 55.00;
			default:				return 75.00;
		}
	}
	//DURATA MAESTRO
	public double getDuration () {
		switch (this) {
			case SKI_1HOUR:			return 1.00;
			case SKI_2HOURS:		return 2.00;
			case SKI_3HOURS:		return 3.00;
			case SNOWBOARD_1HOUR:	return 1.00;
			case SNOWBOARD_2HOURS:	return 2.00;
			default:				return 3.00;
		}
	}
	
    public String toString() {
        return this.toString();
    }	

}
