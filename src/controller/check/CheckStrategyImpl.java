package controller.check;

import java.util.Optional;

/**
 * Implementation for check functions, designed using singleton and strategy pattern.
 */
public final class CheckStrategyImpl implements CheckStrategy {

    private static final CheckStrategy SINGLETON = new CheckStrategyImpl();

    /**
     * Private constructor for check strategy implementation.
     */
    private CheckStrategyImpl() {
        super();
    }

    /**
     * Get check strategy implementation.
     * 
     * @return the only one instance of check strategy implementation
     */
    public static synchronized CheckStrategy getCheckStrategy() {
        return SINGLETON;
    }

    @Override
    public Optional<Integer> checkNumber(final String num, final int max) {
        if (this.checkNumber(num).isPresent() && max != -1 && this.checkNumber(num).get() > max) {
            return Optional.empty();
        } else {
            return this.checkNumber(num);
        }
    }
    private Optional<Integer> checkNumber(final String num) {
        Optional<Integer> op = Optional.empty();
        if (this.checkInteger(num)) {
             final Integer val = Integer.valueOf(num);
             if (val >= 1) {
                 op = Optional.of(val);
             }
        }
        return op;
    }
    private boolean checkInteger(final String num) {
        try {
            Integer.parseInt(num);
        } catch (NumberFormatException n) {
            return false;
        }
        return true;
    }

    @Override
    public Optional<String> checkString(final StringType type, final String str, final int min, final int max) {
        if (type.equals(StringType.LENGTH)) {
            return this.checkLength(str, min, max);
        } else if (type.equals(StringType.NAME)) {
            return this.checkName(str, min, max);
        } else {
            return this.checkString(str, min, max);
        }
    }
    private Optional<String> checkName(final String str, final int min, final int max) {
        int charCount = 0;
        boolean check = true;
        for (int i = 0; i < str.length(); i++) {
            final char c = str.charAt(i);
            if (Character.isLetter(c)) {
                charCount++;
            } else {
                if (!Character.isSpaceChar(c)) {
                    check = false;
                }
            }
        }
        if (charCount < min || charCount > max || !check) {
            return Optional.empty();
        } else {
            return Optional.of(str);
        }
    }
    private Optional<String> checkLength(final String str, final int min, final int max) {
        if (str.length() >= min && str.length() <= max) {
            return Optional.of(str);
        } else {
            return Optional.empty();
        }
    }
    private Optional<String> checkString(final String str, final int min, final int max) {
        if (str.isEmpty() || this.checkInteger(str)) {
            return Optional.empty();
        } else {
            return this.checkLength(str, min, max);
        }
    }

}
