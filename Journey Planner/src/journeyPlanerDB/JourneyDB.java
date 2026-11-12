package journeyPlanerDB;
import dataStructures.Iterator;
import journeyPlanerDB.exceptions.*;

import java.io.*;

public interface JourneyDB extends Serializable{

    void addJourney(Journey journeyToAdd) throws JourneyAlreadyExistsException;

    void addStation(String name, int pos);

    Station getStation(String name);

    void load() throws SerFileNotFoundException;

    void removeJourney(String id) throws JourneyInvalidException;

    Journey findJourney(String origin, String destination, String time)
            throws StationInvalidException, TimeInvalidException, IncorrectOrderException,
            NoDirectJourneyAvailableException;

    int loadStations(String arg) throws NoLineDefinitionException;

    void save();

    Journey journeyMinStops(String stationOrigin, String destStation, String minTime,
                            String maxTime)
            throws StationInvalidException, TimeInvalidException, TimeIntervalInvalidException,
            IncorrectOrderException, NoDirectJourneyAvailableException;
}
