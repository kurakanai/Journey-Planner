package journeyDB;

import journeyDB.exceptions.*;

import java.time.LocalTime;
import java.util.Iterator;

public class JourneyDBClass implements JourneyDB{
    private boolean loadSuccess = false;
    @Override
    public void save() {

    }

    @Override
    public void load() throws SerFileNotFoundException {

    }

    @Override
    public int loadLD(String destLD) throws NoLineDefinitionException {
        return 0;
    }

    @Override
    public void addJourney(Journey journeyToAdd) throws JourneyAlreadyExistsException {

    }

    @Override
    public void remJourney(String journeyID) throws JourneyInvalidException {

    }

    @Override
    public Journey findJourney(String stationOrigin, String stationDestination, LocalTime passengerTime)
            throws StationInvalidException, IncorrectOrderException, NoDirectJourneyAvailableException,
            TimeInvalidException {
        return null;
    }

    @Override
    public Object[] findJourneyMinStops(String stationOrigin, String stationDestination, LocalTime minTime, LocalTime maxTime)
            throws StationInvalidException, TimeInvalidException, TimeIntervalInvalidException,
            IncorrectOrderException {
        return null;
    }

    @Override
    public Iterator<Journey> journeyIterator() throws NoSavedJourneysException {
        return null;
    }

    @Override
    public Stop getStop(String id) {
        return null;
    }

    @Override
    public void addStop(String id) {

    }

    @Override
    public boolean hasLoaded() {
        return loadSuccess;
    }
}
