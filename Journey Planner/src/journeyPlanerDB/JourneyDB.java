/**
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 */

package journeyPlanerDB;
import journeyPlanerDB.exceptions.*;

import java.io.*;

public interface JourneyDB extends Serializable{

    /**
     * Method to add a journey to the database.
     * @param journeyToAdd Journey's object to add.
     * @throws JourneyAlreadyExistsException If another journey with the same ID is found on the database.
     */
    void addJourney(Journey journeyToAdd) throws JourneyAlreadyExistsException;

    /**
     * Method for adding a station into the database.
     * @param name Name of the station.
     * @param pos The station's position in the line.
     */
    void addStation(String name, int pos);

    /**
     * Method to retrieve a station from the database.
     * @param name Target station's name.
     * @return Station object with that name || null if !found.
     */
    Station getStation(String name);

    /**
     * Method to remove a journey from the database.
     * @param id ID of the journey to remove.
     * @throws JourneyInvalidException if the specified ID isn't found on the database.
     */
    void removeJourney(String id) throws JourneyInvalidException;

    /**
     * Method to get the first journey containing a specified origin and
     * destination that departs after the specified time.
     * @param origin Name of the station where the journey should pass first.
     * @param destination Name of the station where the journey should arrive at.
     * @param time The very earliest the journey can depart from its origin.
     * @return Journey matching such criteria.
     * @throws StationInvalidException if either specified station is not found in the station database.
     * @throws TimeInvalidException if the specified time is not a valid time in format HH:mm.
     * @throws IncorrectOrderException If the supplied origin comes after the supplied destination.
     * @throws NoDirectJourneyAvailableException If no single journey fits the specified criteria.
     */
    Journey findJourney(String origin, String destination, String time)
            throws StationInvalidException, TimeInvalidException, IncorrectOrderException,
            NoDirectJourneyAvailableException;

    /**
     * Method to get which journey passes two stations between two times stopping the least amount of times.
     * @param stationOrigin Station to pass first.
     * @param destStation Station to arrive at.
     * @param minTime The very earliest the journey can depart from its origin.
     * @param maxTime The very latest the journey can depart from its origin.
     * @return Journey matching such criteria with the least amount of stops between the two stations.
     * @throws StationInvalidException if either specified station is not found in the station database.
     * @throws TimeInvalidException if the specified time is not a valid time in format HH:mm.
     * @throws IncorrectOrderException If the supplied origin comes after the supplied destination.
     * @throws NoDirectJourneyAvailableException If no single journey fits the specified criteria.
     * @throws TimeIntervalInvalidException If the supplied latest time is earlier than the supplied earliest time.
     */
    Journey journeyMinStops(String stationOrigin, String destStation, String minTime,
                            String maxTime)
            throws StationInvalidException, TimeInvalidException, TimeIntervalInvalidException,
            IncorrectOrderException, NoDirectJourneyAvailableException;
    /**
     * Method for getting the minimum amount of transfers (int) to get from station origin to station dest.
     */
    int getMinTransfers(Station origin, Station dest) throws UnreachableException, IncorrectOrderException;
    /**
     * Method for serializing the database.
     */
    void save();
    /**
     * Method for loading the line from the file into the database
     * @param arg Location of the file containing the line definition.
     * @return number of stations loaded into the database
     * @throws NoLineDefinitionException if no valid line definition file is passed.
     */
    int loadStations(String arg) throws NoLineDefinitionException;
    /**
     * Method for loading the database from the serialization file
     * @throws SerFileNotFoundException if the serialization file doesn't exist
     */
    void load() throws SerFileNotFoundException;
}