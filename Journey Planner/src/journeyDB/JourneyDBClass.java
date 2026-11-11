package journeyDB;

import journeyDB.exceptions.*;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Iterator;

public class JourneyDBClass implements JourneyDB{
    private boolean loadSuccess = false;
    public HashMap<String, Journey> journeyDB = new HashMap<>();
    public HashMap<String, Stop> stopDB = new HashMap<>();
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
        if(journeyDB.get(journeyToAdd.getId()) != null){
            throw new JourneyAlreadyExistsException();
        }
        journeyDB.put(journeyToAdd.getId(), journeyToAdd);
    }

    @Override
    public void remJourney(String journeyID) throws JourneyInvalidException {
        if(journeyDB.get(journeyID) == null){
            throw new JourneyInvalidException();
        }
        journeyDB.remove(journeyID);
    }

    @Override
    public Journey findJourney(String stationOrigin, String stationDestination, LocalTime passengerTime, int index)
            throws StationInvalidException, IncorrectOrderException, NoDirectJourneyAvailableException{
        Stop origin = getStop(stationOrigin);
        Stop dest = getStop(stationDestination);
        checkPreReqsFind(origin, dest);
        Journey toReturn = null;
        try {
            Iterator<Journey> it = journeyIterator();
            while (toReturn == null && it.hasNext()){
                Journey candidate = it.next();
                if(candidate.containsStop(origin) && candidate.containsStop(dest)
                        && !candidate.getDepTime().isBefore(passengerTime)){
                    toReturn = candidate;
                }
            }
        } catch (NoSavedJourneysException e) {
            throw new NoDirectJourneyAvailableException();
        }
        if(toReturn == null){
            throw new NoDirectJourneyAvailableException();
        }
        return toReturn;
    }

    private void checkPreReqsFind(Stop stationOrigin, Stop stationDestination)
            throws StationInvalidException, IncorrectOrderException {
        if (stationOrigin == null || stationDestination == null){
            throw new StationInvalidException();
        }
        if(stationOrigin.getPos() > stationDestination.getPos()){
            throw new IncorrectOrderException();
        }
    }

    @Override
    public Journey findJourneyMinStops
            (String stationOrigin, String stationDestination, LocalTime minTime, LocalTime maxTime)
            throws StationInvalidException, NoDirectJourneyAvailableException,
            IncorrectOrderException {
        Stop origin = getStop(stationOrigin);
        Stop dest = getStop(stationDestination);
        checkPreReqsFind(origin, dest);
        Journey toReturn = null;
        try {
            Iterator<Journey> it = journeyIterator();
            while (it.hasNext()){
                Journey candidate = it.next();
                if(candidate.containsStop(origin) && candidate.containsStop(dest) &&
                        !candidate.getDepTime().isBefore(minTime) && !candidate.getDepTime().isAfter(maxTime)){
                    if(toReturn == null || candidate.getStopsBetween(origin, dest)
                            < toReturn.getStopsBetween(origin, dest)){
                        toReturn = candidate;
                    }
                }
            }
        } catch (NoSavedJourneysException e) {
            throw new NoDirectJourneyAvailableException();
        }
        if(toReturn == null){
            throw new NoDirectJourneyAvailableException();
        }
        return toReturn;
    }

    @Override
    public Iterator<Journey> journeyIterator() throws NoSavedJourneysException {
        if(journeyDB.isEmpty()){
            throw new NoSavedJourneysException();
        }
        return journeyDB.values().iterator();
    }

    @Override
    public Stop getStop(String id) {
        return stopDB.get(id);
    }

    @Override
    public void addStop(String id) {
        Stop stop = new StopRecord(id);
        stopDB.put(id, stop);
    }

    @Override
    public boolean hasLoaded() {
        return loadSuccess;
    }
}
