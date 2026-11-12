/**
 * City Record
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 *
 */

package journeyDB;

public record StationRecord(String name, int pos) implements Station {
    @Override
    public String getName(){
        return name;
    }

    @Override
    public int getPos() {
        return pos;
    }
}
