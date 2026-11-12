package journeyPlanerDB;
import journeyPlanerDB.exceptions.*;

import java.io.*;

public interface JourneyDB extends Serializable{

    /**
     *
     * @param journeyToAdd
     * @throws JourneyAlreadyExistsException
     */
    void addJourney(Journey journeyToAdd) throws JourneyAlreadyExistsException;

    /**
     *
     * @param name
     * @param pos
     */
    void addStation(String name, int pos);

    /**
     *
     * @param name
     * @return
     */
    Station getStation(String name);

    /**
     *
     * @param id
     * @throws JourneyInvalidException
     */
    void removeJourney(String id) throws JourneyInvalidException;

    /**
     *
     * @param origin
     * @param destination
     * @param time
     * @return
     * @throws StationInvalidException
     * @throws TimeInvalidException
     * @throws IncorrectOrderException
     * @throws NoDirectJourneyAvailableException
     */
    Journey findJourney(String origin, String destination, String time)
            throws StationInvalidException, TimeInvalidException, IncorrectOrderException,
            NoDirectJourneyAvailableException;

    /**
     *
     * @param stationOrigin
     * @param destStation
     * @param minTime
     * @param maxTime
     * @return
     * @throws StationInvalidException
     * @throws TimeInvalidException
     * @throws TimeIntervalInvalidException
     * @throws IncorrectOrderException
     * @throws NoDirectJourneyAvailableException
     */
    Journey journeyMinStops(String stationOrigin, String destStation, String minTime,
                            String maxTime)
            throws StationInvalidException, TimeInvalidException, TimeIntervalInvalidException,
            IncorrectOrderException, NoDirectJourneyAvailableException;

    /**
     * Method for saving the database into one serialization file
     */
    void save();

    /**
     * Method for loading the line from the file into the database
     * @param arg the file where the line is
     * @return number of stations loaded into the database
     * @throws NoLineDefinitionException if the serialization file doesn't exist
     */
    int loadStations(String arg) throws NoLineDefinitionException;

    /**
     * Method for loading the database from the serialization file
     * @throws SerFileNotFoundException if the serialization file doesn't exist
     */
    void load() throws SerFileNotFoundException;
}