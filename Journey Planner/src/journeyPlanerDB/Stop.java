/**
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 */

package journeyPlanerDB;
import java.io.*;

public interface Stop extends Serializable{

    /**
     * Method for getting the arrival time to the station
     * @return the arrival time to the station
     */
    String getArrTime();

    /**
     * Method for getting the departure time from the station
     * @return the departure time from the station
     */
    String getDepTime();

    /**
     * Method for getting the Station related to the Stop
     * @return the Station related to the Stop
     */
    Station getStation();

    /**
     * Method for getting the Stop's position on the journey
     * @return the Stop's position on the journey
     */
    int getNum();
}
