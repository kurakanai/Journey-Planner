/**
 * Stop Interface
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 *
 */

package journeyDB;

import java.io.Serializable;
import java.time.LocalTime;

public interface Stop extends Serializable {
    /**
     * Method for getting a Stop's name.
     * @return Stop's name
     *
     */
    String getName();

    /** Method for getting a stop's scheduled time of arrival as a LocalTime.
     * @return Arrival time
     *
     */
    LocalTime getTimeOfArrival();
    /** Method for getting a stop's scheduled time of arrival as a string.
     * @return Arrival time
     *
     */
    String getTimeOfArrivalStr();
}
