package model.admin.enums;

/**
 * Enumeration with all products available for rent or storage operations.
 */
public enum Object2 {

    /**
     * Skis.
     */
    SKIS,
    /**
     * Ski boots.
     */
    SKI_BOOTS,
    /**
     * Ski poles.
     */
    SKI_POLES,
    /**
     * Snowboard.
     */
    SNOWBOARD,
    /**
     * Snowboard boots.
     */
    SNOWBOARD_BOOTS,
    /**
     * Helmet.
     */
    HELMET,
    /**
     * Snow mask.
     */
    SNOW_MASK;

    private static final double SKIS_R_PRICE = 25.00;
    private static final double SKI_BOOTS_R_PRICE = 10.00;
    private static final double SKI_POLES_R_PRICE = 3.00;
    private static final double SNOWBOARD_R_PRICE = 20.00;
    private static final double SNOWBOARD_BOOTS_R_PRICE = 8.00;
    private static final double HELMET_R_PRICE = 5.00;
    private static final double SNOW_MASK_R_PRICE = 3.00;

    private static final double SKIS_S_PRICE = 5.00;
    private static final double SKI_BOOTS_S_PRICE = 2.50;
    private static final double SKI_POLES_S_PRICE = 1.50;
    private static final double SNOWBOARD_S_PRICE = 5.00;
    private static final double SNOWBOARD_BOOTS_S_PRICE = 2.50;
    private static final double HELMET_S_PRICE = 1.00;
    private static final double SNOW_MASK_S_PRICE = 0.50;

    private static final double REBATE_RATE = 0.05;

    /**
     * Get description.
     * 
     * @return a string which represents the description of the product
     */
    public String getDescription() {
        switch (this) {
            case SKIS:              return Object1.SKIS.getDescription();
            case SKI_BOOTS:         return Object1.SKI_BOOTS.getDescription();
            case SKI_POLES:         return Object1.SKI_POLES.getDescription();
            case SNOWBOARD:         return Object1.SNOWBOARD.getDescription();
            case SNOWBOARD_BOOTS:   return Object1.SNOWBOARD_BOOTS.getDescription();
            case HELMET:            return Object1.HELMET.getDescription();
            default:                return Object1.SNOW_MASK.getDescription();
        }
    }

    /**
     * Get image.
     * 
     * @return a string which represents the path of product's image
     */
    public String getImage() {
        switch (this) {
            case SKIS:              return Object1.SKIS.getImage();
            case SKI_BOOTS:         return Object1.SKI_BOOTS.getImage();
            case SKI_POLES:         return Object1.SKI_POLES.getImage();
            case SNOWBOARD:         return Object1.SNOWBOARD.getImage();
            case SNOWBOARD_BOOTS:   return Object1.SNOWBOARD_BOOTS.getImage();
            case HELMET:            return Object1.HELMET.getImage();
            default:                return Object1.SNOW_MASK.getImage();
        }
    }

    /**
     * Get rent price.
     * 
     * @param numObj
     *          integer which represents the number of products to rent
     * @param numDays
     *          integer which represents the rent duration (number of days)
     * @param season
     *          enum value which represents the season of the rent
     * @return a double which represents the rent price
     */
    public double getRentPrice(final int numObj, final int numDays, final Season season) {
        return this.getSingleRentPrice(numDays, season) * numObj;
    }
    private double getSingleRentPrice(final int numDays, final Season season) {
        double price = 0.00, rate = 1.00;
        for (int count = 1; count <= numDays; count++) {
            price = price + (this.getSingleDayRentPrice(season) * rate);
            rate = rate - REBATE_RATE;
        }
        return price;
    }
    private double getSingleDayRentPrice(final Season season) {
        return season.getRate() * this.getSingleDayRentPrice();
    }
    private double getSingleDayRentPrice() {
        switch (this) {
            case SKIS:              return SKIS_R_PRICE;
            case SKI_BOOTS:         return SKI_BOOTS_R_PRICE;
            case SKI_POLES:         return SKI_POLES_R_PRICE;
            case SNOWBOARD:         return SNOWBOARD_R_PRICE;
            case SNOWBOARD_BOOTS:   return SNOWBOARD_BOOTS_R_PRICE;
            case HELMET:            return HELMET_R_PRICE;
            default:                return SNOW_MASK_R_PRICE;
        }
    }

    /**
     * Get storage price.
     * 
     * @param numObj
     *          integer which represents the number of products to storage
     * @param numDays
     *          integer which represents the storage duration (number of days)
     * @return a double which represents the storage price
     */
    public double getStoragePrice(final int numObj, final int numDays) {
        return this.getSingleStoragePrice(numDays) * numObj;
    }
    private double getSingleStoragePrice(final int numDays) {
        double price = 0.00, rate = 1.00;
        for (int count = 1; count <= numDays; count++) {
            price = price + (this.getSingleDayStoragePrice() * rate);
            rate = rate - REBATE_RATE;
        }
        return price;
    }
    private double getSingleDayStoragePrice() {
        switch (this) {
            case SKIS:              return SKIS_S_PRICE;
            case SKI_BOOTS:         return SKI_BOOTS_S_PRICE;
            case SKI_POLES:         return SKI_POLES_S_PRICE;
            case SNOWBOARD:         return SNOWBOARD_S_PRICE;
            case SNOWBOARD_BOOTS:   return SNOWBOARD_BOOTS_S_PRICE;
            case HELMET:            return HELMET_S_PRICE;
            default:                return SNOW_MASK_S_PRICE;
        }
    }

    @Override
    public String toString() {
        return super.toString();
    }

}
