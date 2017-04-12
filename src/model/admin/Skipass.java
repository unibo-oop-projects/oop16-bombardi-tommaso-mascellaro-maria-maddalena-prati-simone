package model.admin;

public enum Skipass {
	
	HALF_DAY,
	ONE_DAY,
	TWO_DAYS,
	THREE_DAYS,
	FIVE_DAYS,
	ONE_WEEK,
	TEN_DAYS,
	TWO_WEEKS;
	
	//DESCRIZIONE SKIPASS
	public String getSkipassDescription() {
		switch (this) {
			case HALF_DAY:			return "Mezzagiornata";
			case ONE_DAY:			return "Un Giorno";
			case TWO_DAYS:			return "Due Giorni";
			case THREE_DAYS:		return "Tre Giorni";
			case FIVE_DAYS:			return "Cinque Giorni";
			case ONE_WEEK:			return "Una Settimana";
			case TEN_DAYS:			return "Dieci Giorni";
			default:				return "Due Settimane";
		}
	}
	//PREZZO SKIPASS
	public double getSkipassPrice(int numObj, Season season) {
		return getSingleSkipassPrice(season);
	}
	private double getSingleSkipassPrice(Season season) {
		double highSeasonRate=1.25, midSeasonRate=1.00, lowSeasonRate=0.75;
		switch (season) {
			case HIGH_SEASON:		return highSeasonRate*getSinglePrice();
			case MID_SEASON:		return midSeasonRate*getSinglePrice();
			default:				return lowSeasonRate*getSinglePrice();
		}
	}
	private double getSinglePrice() {
		switch (this) {
			case HALF_DAY:			return 28.00;
			case ONE_DAY:			return 40.00;
			case TWO_DAYS:			return 75.00;
			case THREE_DAYS:		return 106.00;
			case FIVE_DAYS:			return 165.00;
			case ONE_WEEK:			return 200.00;
			case TEN_DAYS:			return 280.00;
			default:				return 370.00;
		}
	}
	//DURATA SKIPASS
	public double getDuration() {
		switch (this) {
			case HALF_DAY:			return 0.50;
			case ONE_DAY:			return 1.00;
			case TWO_DAYS:			return 2.00;
			case THREE_DAYS:		return 3.00;
			case FIVE_DAYS:			return 5.00;
			case ONE_WEEK:			return 7.00;
			case TEN_DAYS:			return 10.00;
			default:				return 14.00;
		}
	}

    public String toString() {
        return this.toString();
    }
	
}
