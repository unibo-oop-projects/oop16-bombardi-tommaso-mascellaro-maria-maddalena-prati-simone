package model.admin.enums;

/**
 * Enumeration with all available instructor's lessons.
 */
public enum Instructor {

    /**
     * One hour long ski lesson.
     */
    SKI_1HOUR,
    /**
     * Two hours long ski lesson.
     */
    SKI_2HOURS,
    /**
     * Three hours long ski lesson.
     */
    SKI_3HOURS,
    /**
     * One hour long snowboard lesson. 
     */
    SNOWBOARD_1HOUR,
    /**
     * Two hours long snowboard lesson. 
     */
    SNOWBOARD_2HOURS,
    /**
     * Three hours long snowboard lesson.
     */
    SNOWBOARD_3HOURS;

    private static final double DURATION_1 = 1.00;
    private static final double DURATION_2 = 2.00;
    private static final double DURATION_3 = 3.00;

    private static final double PRICE_1 = 30.00;
    private static final double PRICE_2 = 55.00;
    private static final double PRICE_3 = 75.00;

    private static final double REBATE_RATE = 0.25;

    /**
     * Get description.
     * 
     * @return a string which represents the description of the lesson
     */
    public String getDescription() {
        switch (this) {
            case SKI_1HOUR:         return "Maestro Di Sci (1 Ora)";
            case SKI_2HOURS:        return "Maestro Di Sci (2 Ore)";
            case SKI_3HOURS:        return "Maestro Di Sci (3 Ore)";
            case SNOWBOARD_1HOUR:   return "Maestro Di Snowboard (1 Ora)";
            case SNOWBOARD_2HOURS:  return "Maestro Di Snowboard (2 Ore)";
            default:                return "Maestro Di Snowboard (3 Ore)";
        }
    }

    /**
     * Get price.
     * 
     * @param numSkiers
     *          integer which represents the number of skiers at the lesson
     * @param season
     *          enum value which represents the season of the lesson
     * @return a double which represents the price of the lesson
     */
    public double getPrice(final int numSkiers, final Season season) {
        double price = 0.00, rate = 1.00;
        for (int count = 1; count <= numSkiers; count++) {
            price = price + (this.getSinglePrice(season) * rate);
            rate = rate - REBATE_RATE;
        }
        return price;
    }
    private double getSinglePrice(final Season season) {
        return season.getRate() * this.getSinglePrice();
    }
    private double getSinglePrice() {
        switch (this) {
            case SKI_1HOUR:         return PRICE_1;
            case SKI_2HOURS:        return PRICE_2;
            case SKI_3HOURS:        return PRICE_3;
            case SNOWBOARD_1HOUR:   return PRICE_1;
            case SNOWBOARD_2HOURS:  return PRICE_2;
            default:                return PRICE_3;
        }
    }

    /**
     * Get duration.
     * 
     * @return a double which represents the duration of the lesson
     */
    public double getDuration() {
        switch (this) {
            case SKI_1HOUR:         return DURATION_1;
            case SKI_2HOURS:        return DURATION_2;
            case SKI_3HOURS:        return DURATION_3;
            case SNOWBOARD_1HOUR:   return DURATION_1;
            case SNOWBOARD_2HOURS:  return DURATION_2;
            default:                return DURATION_3;
        }
    }

    @Override
    public String toString() {
        return super.toString();
    }

}
