/**
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 * We used AI to help resolve some compilation problems, and on the implementation
 * of some methods of the dataStructures
 */

package journeyPlanerDB;
import java.io.*;

public interface Journey extends Serializable{

    /**
     * Method that returns the journey's assigned ID.
     * @return Journey's ID.
     */
    String getId();
    /**
     * Method to set which journey this is on the database (in terms of creation order).
     */
    void setSeq(int seq);
    /**
     * Method to get which journey this is on the database (in terms of creation order).
     * @return Journey's position in terms of creation date.
     */
    int getSeq();
    /**
     * Method to get this journey's departure station.
     * @return Departure station's object.
     */
    Station getDepStation();
    /**
     * Method to get this journey's destination station.
     * @return Destination station's object.
     */
    Station getDestStation();
    /**
     * Method to get the time when a station departs in this journey.
     * @param station Station to get the departure time of.
     * @return Time when a station departs in this journey.
     */
    String getDepTime(Station station);
    /**
     * Method to get the time when a station arrives in this journey.
     * @param station Station to get the arrival time of.
     * @return Time when a station arrives in this journey.
     */
    String getArrTime(Station station);
    /**
     * Method to check if a station is part of this journey.
     * @param station Station to check the presence of.
     * @return Whether the station is part of this journey.
     */
    boolean containsStop(Station station);
    /**
     * Method to get the amount of stops between two stations.
     * @param dep Station to go from.
     * @param arr Station to go to.
     * @return Number of stops between two stations in this journey.
     */
    int getStopsBetween(Station dep, Station arr);
    /**
     * Method to add a stop to this journey.
     * @param station Station to add.
     * @param arrivalTime Time of arrival in the added station.
     * @param departureTime Time of departure in the added station.
     */
    void addStop(Station station, String arrivalTime, String departureTime);
}