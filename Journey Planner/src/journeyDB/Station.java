/**
 * Stop Interface
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 *
 */

package journeyDB;

import java.io.Serializable;

public interface Station extends Serializable {
    /**
     * Method for getting a Stop's name.
     * @return Stop's name
     *
     */
    String getName();
    int getPos();
}
