package model.admin;

import java.io.Serializable;

/**
 * A standard generic Pair<X,Y>, with getters, hashCode, equals, and toString. 
 *
 * @param <X> first element of pair
 * @param <Y> second element of pair
 */
public class Pair<X, Y> implements Serializable {

    private static final long serialVersionUID = 1L;
    private final X x;
    private final Y y;

    /**
     * Pair constructor.
     * 
     * @param first element x of pair
     * @param second element y of pair
     */
    public Pair(final X first, final Y second) {
        super();
        this.x = first;
        this.y = second;
    }
 
    /**
     * 
     * @return element x of pair
     */
    public X getX() {
        return x;
    }

    /**
     * 
     * @return element y of pair
     */
    public Y getY() {
        return y;
    }

    /**
     * 
     * @return hashcode of the pair
     */
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((x == null) ? 0 : x.hashCode());
        result = prime * result + ((y == null) ? 0 : y.hashCode());
        return result;
    }

    /**
     * @param obj an object, which will be compare to the pair
     * 
     * @return true if the pair object and the argument are equals
     */
    @SuppressWarnings("rawtypes")
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        Pair other = (Pair) obj;
        if (x == null) {
            if (other.x != null) {
                return false;
            }
        } else if (!x.equals(other.x)) {
            return false;
        }
        if (y == null) {
            if (other.y != null) {
                return false;
            }
        } else if (!y.equals(other.y)) {
            return false;
        }
        return true;
    }

    /**
     * 
     * @return a string that describes the pair
     */
    public String toString() {
        return "Pair [x=" + x + ", y=" + y + "]";
    }

}
