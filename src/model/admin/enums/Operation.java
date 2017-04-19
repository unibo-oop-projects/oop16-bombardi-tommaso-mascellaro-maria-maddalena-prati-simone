package model.admin.enums;

import model.admin.Pair;

public enum Operation {

		BUY,
		RENT,
	    INSTRUCTOR,
	    SKIPASS,
	    STORAGE;
		
		//DESCRIZIONE OPERAZIONE
		public String getOperationDescription() {
				switch (this) {
				case BUY:			return "Acquisto Articoli";
				case RENT:			return "Noleggio Articoli";
				case INSTRUCTOR:	return "Prenotazione Maestro";
				case SKIPASS:		return "Acquisto Skipass";
				default:			return "Prenotazione Deposito";
			}
		}
		//DESCRIZIONE VALORE OPERAZIONE
		public String getValueDescription() {
			switch (this) {
				case BUY:			return "Prezzo Unitario(Euro)";
				case RENT:			return "Costo Singola Giornata(Euro)";
				case INSTRUCTOR:	return "Durata Lezione(Ore)";
				case SKIPASS:		return "Durata Abbonamento(Giorni)";
				default:			return "Durata Deposit(Giorni)";
			}
		}
		//GUADAGNO OPERAZIONE
		public Pair<Double, Double> getOperationGain(Pair<Double, Double> info) {
			switch (this) {
				case BUY:			return new Pair<Double, Double>(info.getX(), this.getBuyGain(info));
				case RENT:			return new Pair<Double, Double>(info.getX(), this.getRentGain(info));
				case INSTRUCTOR:	return new Pair<Double, Double>(info.getX(), this.getInstructorGain(info));
				case SKIPASS:		return new Pair<Double, Double>(info.getX(), info.getX());
				default:			return new Pair<Double, Double>(info.getX(), info.getX());
			}
		}
		private double getBuyGain(Pair<Double, Double> info) {
			double gainRate=0.65;
			return info.getX()*gainRate;
		}
		private double getRentGain(Pair<Double, Double> info) {
			double maintenanceCost = info.getY()/3 ;
			return info.getX()-maintenanceCost;
		}
		private double getInstructorGain(Pair<Double, Double> info) {
			double instructorHourPay=15.00;
			return info.getX()-(instructorHourPay*info.getY());
		}
		
	    public String toString() {
	        return this.toString();
	    }

}
