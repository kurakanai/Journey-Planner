package journeyDB;

import dataStructures.Map;
import journeyDB.exceptions.*;
import dataStructures.SepChainHashTable;
import dataStructures.Iterator;

public class JourneyDBClass implements JourneyDB{
    private boolean loadSuccess = false;
    public Map<String, Journey> journeyDB = new SepChainHashTable<>();
    public Map<String, Station> stopDB = new SepChainHashTable<>();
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
        if(journeyDB.get(journeyToAdd.getId().toLowerCase()) != null){
            throw new JourneyAlreadyExistsException();
        }
        journeyDB.put(journeyToAdd.getId().toLowerCase(), journeyToAdd);
    }

    @Override
    public void remJourney(String journeyID) throws JourneyInvalidException {
        if(journeyDB.get(journeyID.toLowerCase()) == null){
            throw new JourneyInvalidException();
        }
        journeyDB.remove(journeyID.toLowerCase());
    }

    @Override
    public Journey findJourney(String stationOrigin, String stationDestination, String passengerTime, int index)
            throws StationInvalidException, IncorrectOrderException, NoDirectJourneyAvailableException{
        Station origin = getStop(stationOrigin);
        Station dest = getStop(stationDestination);
        checkPreReqsFind(origin, dest);
        Journey toReturn = null;
        try {
            Iterator<Journey> it = journeyIterator();
            while (toReturn == null && it.hasNext()){
                Journey candidate = it.next();
                if(candidate.containsStop(origin) && candidate.containsStop(dest)
                        && candidate.getDepTime().compareTo(passengerTime) >= 0){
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

    private void checkPreReqsFind(Station stationOrigin, Station stationDestination)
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
            (String stationOrigin, String stationDestination, String minTime, String maxTime)
            throws StationInvalidException, NoDirectJourneyAvailableException,
            IncorrectOrderException {

        Station origin = getStop(stationOrigin);
        Station dest = getStop(stationDestination);
        checkPreReqsFind(origin, dest);
        Journey toReturn = null;
        try {
            Iterator<Journey> it = journeyIterator();
            while (it.hasNext()){
                Journey candidate = it.next();
                if(candidate.containsStop(origin) && candidate.containsStop(dest) &&
                        candidate.getDepTime().compareTo(minTime) >= 0 && candidate.getDepTime().compareTo(maxTime) <= 0){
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
        return journeyDB.values();
    }

    @Override
    public Station getStop(String id) {
        return stopDB.get(id);
    }

    @Override
    public void addStop(String id, int pos) {
        Station station = new StationRecord(id, pos);
        stopDB.put(id, station);
    }

    @Override
    public boolean hasLoaded() {
        return loadSuccess;
    }
}
