/**
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 */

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
