package model.admin;

public enum Object1 {
	
	SKIS,
	SKI_BOOTS,
	SKI_POLES,
	SNOWBOARD,
	SNOWBOARD_BOOTS,
	HELMET,
	SNOW_MASK,
	GLOVES,
	SCARF,
	SNOW_CAP,
	SNOW_COAT,
	SNOW_PANTS,
	SNOW_BOOTS;
	
	//DESCRIZIONE ARTICOLO
	public String getObjectDescription() {
		switch (this) {
			case SKIS:				return "Sci";
			case SKI_BOOTS:			return "Scarponi Per Sci";
			case SKI_POLES:			return "Racchette Per Sci";
			case SNOWBOARD:			return "Snowboard";
			case SNOWBOARD_BOOTS:	return "Scarponi Per Snowboard";
			case HELMET:			return "Casco";
			case SNOW_MASK:			return "Maschera";
			case GLOVES:			return "Guanti";
			case SCARF:				return "Sciarpa";
			case SNOW_CAP:			return "Berretto";
			case SNOW_COAT:			return "Giacca A Vento";
			case SNOW_PANTS:		return "Pantaloni Da Neve";
			default:				return "Scaroni Da Neve";
		}
	}
	//PERCORSO IMMAGINE ARTICOLO
	public String getObjectImage() {
		switch (this) {
			case SKIS:				return "pictures/sci.jpg";
			case SKI_BOOTS:			return "pictures/scarponi_sci.jpg";
			case SKI_POLES:			return "pictures/racchette_sci.jpg";
			case SNOWBOARD:			return "pictures/snowboard.jpg";
			case SNOWBOARD_BOOTS:	return "pictures/scarponi_snowboard.jpg";
			case HELMET:			return "pictures/casco.jpg";
			case SNOW_MASK:			return "pictures/maschera.jpg";
			case GLOVES:			return "pictures/guanti.jpg";
			case SCARF:				return "pictures/sciarpa.jpg";
			case SNOW_CAP:			return "pictures/berretto.jpg";
			case SNOW_COAT:			return "pictures/giacca_vento.jpg";
			case SNOW_PANTS:		return "pictures/pantaloni_neve.jpg";
			default:				return "pictures/scarponi_neve.jpg";
		}
	}
	//PREZZO VENDITA ARTICOLO
	public double getObjectBuyPrice(int numObj) {
		return getSingleObjectBuyPrice()*numObj;
	}
	private double getSingleObjectBuyPrice() {
		switch (this) {
			case SKIS:				return 349.90;
			case SKI_BOOTS:			return 149.90;
			case SKI_POLES:			return 24.90;
			case SNOWBOARD:			return 249.90;
			case SNOWBOARD_BOOTS:	return 109.90;
			case HELMET:			return 69.90;
			case SNOW_MASK:			return 29.90;
			case GLOVES:			return 19.90;
			case SCARF:				return 9.90;
			case SNOW_CAP:			return 14.90;
			case SNOW_COAT:			return 99.90;
			case SNOW_PANTS:		return 49.90;
			default:				return 84.90;
		}
	}
	
    public String toString() {
        return this.toString();
    }

}
