package model.admin.enums;

import model.admin.Pair;

/**
 * Enumeration with all types of operation.
 */
public enum Operation {

    /**
     * Buy product.
     */
    BUY,
    /**
     * Rent product.
     */
    RENT,
    /**
     * Book instructor's lesson.
     */
    INSTRUCTOR,
    /**
     * Buy skipass.
     */
    SKIPASS,
    /**
     * Storage product.
     */
    STORAGE;

    private static final double BUY_GAIN_RATE = 0.65;
    private static final double MAINTENANCE_RATE = 0.40;
    private static final double INSTRUCTOR_HOUR_PAY = 15.00;

    /**
     * Get description.
     * 
     * @return a string which represents the description of the operation
     */
    public String getDescription() {
        switch (this) {
            case BUY:           return "Acquisto Articoli";
            case RENT:          return "Noleggio Articoli";
            case INSTRUCTOR:    return "Prenotazione Maestro";
            case SKIPASS:       return "Acquisto Skipass";
            default:            return "Prenotazione Deposito";
        }
    }

    /**
     * Get value description.
     * 
     * @return a string which represents the description of the operation's add value
     */
    public String getValueDescription() {
        switch (this) {
            case BUY:           return "Prezzo Unitario(Euro)";
            case RENT:          return "Costo Singola Giornata(Euro)";
            case INSTRUCTOR:    return "Durata Lezione(Ore)";
            case SKIPASS:       return "Durata Abbonamento(Giorni)";
            default:            return "Durata Deposit(Giorni)";
        }
    }

    /**
     * Get gain.
     * 
     * @param info
     *              pair with operation's price and operation's add value
     * @return a pair with operation's proceeds and operation's gain
     */
    public Pair<Double, Double> getGain(final Pair<Double, Double> info) {
        switch (this) {
            case BUY:           return new Pair<Double, Double>(info.getX(), this.getBuyGain(info));
            case RENT:          return new Pair<Double, Double>(info.getX(), this.getRentGain(info));
            case INSTRUCTOR:    return new Pair<Double, Double>(info.getX(), this.getInstructorGain(info));
            case SKIPASS:       return new Pair<Double, Double>(info.getX(), info.getX());
            default:            return new Pair<Double, Double>(info.getX(), info.getX());
        }
    }
    private double getBuyGain(final Pair<Double, Double> info) {
        return info.getX() * BUY_GAIN_RATE;
    }
    private double getRentGain(final Pair<Double, Double> info) {
        final double maintenanceCost = info.getY() * MAINTENANCE_RATE;
        return info.getX() - maintenanceCost;
    }
    private double getInstructorGain(final Pair<Double, Double> info) {
        return info.getX() - (INSTRUCTOR_HOUR_PAY * info.getY());
    }

}
