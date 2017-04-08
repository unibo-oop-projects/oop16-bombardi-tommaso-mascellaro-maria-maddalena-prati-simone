package model.admin;

public enum OperationType {

	    BUY,
	    RENT,
	    INSTRUCTOR,
	    SKIPASS,
	    STORAGE;
		
		public String getOperationDescription() {
				switch (this) {
				case BUY:			return "Acquisto Articoli";
				case RENT:			return "Noleggio Articoli";
				case INSTRUCTOR:	return "Prenotazione Maestro";
				case SKIPASS:		return "Acquisto Skipass";
				default:			return "Prenotazione Deposito";
			}
		}
		
		public String getValueDescription() {
			switch (this) {
				case BUY:			return "Prezzo Unitario(Euro)";
				case RENT:			return "Costo Singola Giornata(Euro)";
				case INSTRUCTOR:	return "Durata Lezione(Ore)";
				case SKIPASS:		return "Durata Abbonamento(Giorni)";
				default:			return "Durata Deposit(Giorni)";
			}
		}

	    public String toString() {	        
	        return super.toString();
	    }

}
