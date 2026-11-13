/**
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 */

package journeyPlanerDB;
import java.io.*;

public interface Station extends Serializable{

    /**
     * Method for getting the station's name
     * @return the station's name
     */
    String getName();

    /**
     * Method for getting the station's position on the line
     * @return the station's position on the line
     */
    int getPos();
}
