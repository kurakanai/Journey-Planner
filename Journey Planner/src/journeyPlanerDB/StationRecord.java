package journeyPlanerDB;

/**
 * @complexity Space: O(1)
 */
public record StationRecord(String name, int pos) implements Station{

    /**
     * @complexity Time: O(1)
     */
    @Override
    public String getName(){
        return name;
    }

    /**
     * @complexity Time: O(1)
     */
    @Override
    public int getPos() {
        return pos;
    }
}
