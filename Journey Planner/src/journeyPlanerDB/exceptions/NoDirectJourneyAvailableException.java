/**
 * Exception for a scenario where a city already exists when it can't.
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 *
 */

package journeyPlanerDB.exceptions;

import java.io.Serial;

public class NoDirectJourneyAvailableException extends Exception {

    @Serial
    private static final long serialVersionUID = 1L;

    public NoDirectJourneyAvailableException() {
        super();
    }
}