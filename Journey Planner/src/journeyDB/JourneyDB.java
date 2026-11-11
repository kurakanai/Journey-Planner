/**
 * City Database Interface
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 *
 */

package journeyDB;

import journeyDB.exceptions.*;

import java.time.LocalTime;

import java.io.Serializable;
import dataStructures.Iterator;

public interface JourneyDB extends Serializable {
    /**
     * Method for saving the entire database.
     *
     */
    void save();
    /**
     * Method for loading the database from disk.
     * @throws SerFileNotFoundException if there is no saved database.
     *
     */
    void load() throws SerFileNotFoundException;
    /**
     * Method for loading the database from a specified file and returning how many stations were retrieved.
     * @throws NoLineDefinitionException if no valid file was provided.
     * @return Amount of stations loaded.
     */
    int loadLD(String destLD) throws NoLineDefinitionException;
    /**
     * Method for adding a journey onto the database.
     * @param journeyToAdd The journey to add to the database.
     * @throws JourneyAlreadyExistsException if a duplicate is detected (case-insensitive).
     *
     */
    void addJourney(Journey journeyToAdd) throws JourneyAlreadyExistsException;
    /**
     * Method for removing a city from the database.
     * @param journeyID The ID of the journey to remove.
     * @throws JourneyInvalidException if the city is not found on the database.
     *
     */
    void remJourney(String journeyID) throws JourneyInvalidException;
    /**
     * Method to get the first journey that goes from stationOrigin after the specified time to stationDestination.
     * @param stationOrigin The name of the departure station.
     * @param stationDestination The name of the destination station.
     * @param passengerTime The current time where the passenger is.
     * @return The first journey that goes from stationOrigin after the specified time to stationDestination.
     */
    Journey findJourney(String stationOrigin, String stationDestination, LocalTime passengerTime, int index)
            throws StationInvalidException, IncorrectOrderException, NoDirectJourneyAvailableException, TimeInvalidException;
    /**
     * Method to get the journey that goes from stationOrigin between the specified times to stationDestination
     * in the least amount of stops.
     * @param stationOrigin The name of the departure station.
     * @param stationDestination The name of the destination station.
     * @param minTime The earliest time acceptable for departure.
     * @param maxTime The latest time acceptable for departure.
     * @return The journey that goes from stationOrigin between the specified times to stationDestination in the
     * least amount of stops and the amount of stops itself.
     */
    Journey findJourneyMinStops(String stationOrigin, String stationDestination, LocalTime minTime, LocalTime maxTime)
    throws StationInvalidException, NoDirectJourneyAvailableException,
            IncorrectOrderException;

    /**
     * Method for getting the journey database's iterator.
     * @return The journey database's iterator.
     * @throws NoSavedJourneysException if the database is empty.
     *
     */
    Iterator<Journey> journeyIterator() throws NoSavedJourneysException;
    /**
     * Method for getting a stop (station) from its name.
     * @param id The target stop's ID.
     * @return The stop object with the target ID.
     *
     */
    Stop getStop(String id);
    /**
     * Method for adding a stop (station) with a specified name.
     * @param id The target stop's ID.
     *
     */
    void addStop(String id);
    /**
     * Method for checking whether loading was successful.
     * @return Whether loading was successful.
     *
     */
    boolean hasLoaded();
}
