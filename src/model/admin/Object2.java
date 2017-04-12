package model.admin;

public enum Object2 {

	SKIS,
	SKI_BOOTS,
	SKI_POLES,
	SNOWBOARD,
	SNOWBOARD_BOOTS,
	HELMET,
	SNOW_MASK;
	
	//DESCRIZIONE ARTICOLO
	public String getObjectDescription() {
		switch (this) {
		case SKIS:				return Object1.SKIS.getObjectDescription();
		case SKI_BOOTS:			return Object1.SKI_BOOTS.getObjectDescription();
		case SKI_POLES:			return Object1.SKI_POLES.getObjectDescription();
		case SNOWBOARD:			return Object1.SNOWBOARD.getObjectDescription();
		case SNOWBOARD_BOOTS:	return Object1.SNOWBOARD_BOOTS.getObjectDescription();
		case HELMET:			return Object1.HELMET.getObjectDescription();
		default:	 			return Object1.SNOW_MASK.getObjectDescription();
		}
	}
	//PERCORSO IMMAGINE ARTICOLO
	public String getObjectImage() {
		switch (this) {
			case SKIS:				return Object1.SKIS.getObjectImage();
			case SKI_BOOTS:			return Object1.SKI_BOOTS.getObjectImage();
			case SKI_POLES:			return Object1.SKI_POLES.getObjectImage();
			case SNOWBOARD:			return Object1.SNOWBOARD.getObjectImage();
			case SNOWBOARD_BOOTS:	return Object1.SNOWBOARD_BOOTS.getObjectImage();
			case HELMET:			return Object1.HELMET.getObjectImage();
			default:	 			return Object1.SNOW_MASK.getObjectImage();
		}
	}
	//PREZZO NOLEGGIO ARTICOLO
	public double getObjectRentPrice(int numObj, int numDays, Season season) {
		return getSingleObjectRentPrice(numDays, season)*numObj;		
	}
	private double getSingleObjectRentPrice(int numDays, Season season) {
		double price=0.00;
		double rebateRate=1.00;
		for(int count=1; count<=numDays; count++) {
			price=price+(getSingleDayRentPrice(season)*rebateRate);
			rebateRate=rebateRate-0.05;
		}
		return price;
	}
	private double getSingleDayRentPrice(Season season) {
		double highSeasonRate=1.25, midSeasonRate=1.00, lowSeasonRate=0.75;
		switch (season) {
			case HIGH_SEASON:		return highSeasonRate*getSingleDayPrice();
			case MID_SEASON:		return midSeasonRate*getSingleDayPrice();
			default:				return lowSeasonRate*getSingleDayPrice();
		}
	}
	private double getSingleDayPrice() {
		switch (this) {
			case SKIS:				return 25.00;
			case SKI_BOOTS:			return 10.00;
			case SKI_POLES:			return 3.00;
			case SNOWBOARD:			return 20.00;
			case SNOWBOARD_BOOTS:	return 8.00;
			case HELMET:			return 5.00;
			default:	 			return 3.00;
		}
	}
	//PREZZO DEPOSITO ARTICOLO
	public double getObjectStoragePrice(int numObj, int numDays) {
		return getSingleObjectStoragePrice(numDays)*numObj;		
	}
	private double getSingleObjectStoragePrice(int numDays) {
		double price=0.00;
		double rebateRate=1.00;
		for(int count=1; count<=numDays; count++) {
			price=price+(getSingleDayStoragePrice()*rebateRate);
			rebateRate=rebateRate-0.05;
		}
		return price;
	}
	private double getSingleDayStoragePrice() {
		switch (this) {
			case SKIS:				return 5.00;
			case SKI_BOOTS:			return 2.50;
			case SKI_POLES:			return 1.50;
			case SNOWBOARD:			return 5.00;
			case SNOWBOARD_BOOTS:	return 2.50;
			case HELMET:			return 1.00;
			default:	 			return 0.50;
		}
	}
	
    public String toString() {
        return this.toString();
    }

}
