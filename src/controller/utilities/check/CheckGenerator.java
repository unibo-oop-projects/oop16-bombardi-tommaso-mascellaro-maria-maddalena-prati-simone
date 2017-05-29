package controller.utilities.check;

import java.util.Optional;

/**
 * Interface create to generate check functions, designed using strategy pattern.
 */
public interface CheckGenerator {

    /**
     * Check number.
     * 
     * @param num
     *              string which represents the number
     * @param max
     *              integer which represents the max value that the number can have
     *              this integer is -1 if there isn't a max value
     * @return an optional
     *              empty if the string is not valid or if the number is lower than one
     *              with an integer which represents the number of if the string is valid
     */
    Optional<Integer> checkNumber(String num, int max);

    /**
     * Check string.
     * 
     * @param type
     *              enum value which represents the type of check
     * @param str
     *              string that will be checked
     * @param min
     *              integer which represents the min length of the string
     * @param max
     *              integer which represents the max length of the string
     * @return an optional
     *              empty if the string is not valid
     *              with the string if it is a valid string
     */
    Optional<String> checkString(StringType type, String str, int min, int max);

    /**
     * Type of the string that will be checked.
     */
    enum StringType {
        LENGTH,
        NAME,
        STRING;
    }

}
