package journeyPlanerDB;

import dataStructures.*;
import journeyPlanerDB.exceptions.*;
import java.util.Scanner;
import java.io.*;

public class JourneyDBClass implements JourneyDB{

    @Serial
    private static final long serialVersionUID = 1L;

    private final String SER_FILE = "journey.dat";

    private Map<String, Journey> journeys;
    private Map<String, Station> stations;
    private int journeySeq;

    public JourneyDBClass(){
        journeys = new SepChainHashTable<>();
        stations = new SepChainHashTable<>();
        journeySeq = 0;
    }

    @Override
    public Station getStation(String name){
        return stations.get(name.toLowerCase());
    }

    @Override
    public void addJourney(Journey journeyToAdd) throws JourneyAlreadyExistsException{
        if(journeys.get(journeyToAdd.getId().toLowerCase()) != null)
            throw new JourneyAlreadyExistsException();
        journeyToAdd.setSeq(journeySeq++);
        journeys.put(journeyToAdd.getId().toLowerCase(), journeyToAdd);
    }

    @Override
    public void addStation(String name, int pos){
        Station station = new StationRecord(name, pos);
        stations.put(name.toLowerCase(), station);
    }

    @Override
    public void removeJourney(String id) throws JourneyInvalidException{
        if(journeys.get(id.toLowerCase()) == null){
            throw new JourneyInvalidException();
        }
        journeys.remove(id.toLowerCase());
    }

    @Override
    public Journey findJourney(String origin, String destination, String time)
            throws StationInvalidException, TimeInvalidException, IncorrectOrderException,
            NoDirectJourneyAvailableException {
        Station orig = getStation(origin);
        Station dest = getStation(destination);
        checkStations(orig, dest);
        if (!isValidTime(time)) {
            throw new TimeInvalidException();
        }
        checkOrder(orig, dest);
        Journey toReturn = findJourneyToReturn(orig, dest, time);
        if(toReturn == null){
            throw new NoDirectJourneyAvailableException();
        }
        return toReturn;
    }

    private Journey findJourneyToReturn(Station orig, Station dest, String time)
            throws NoDirectJourneyAvailableException {
        Journey toReturn = null;
        try {
            Iterator<Journey> it = journeyIterator();
            while (it.hasNext()){
                Journey candidate = it.next();
                if(candidate.containsStop(orig) && candidate.containsStop(dest)
                        && candidate.getDepTime(orig).compareTo(time) >= 0){
                    if(toReturn == null || isBetterFind(candidate, toReturn, orig)){
                        toReturn = candidate;
                    }
                }
            }
        } catch (NoSavedJourneysException e) {
            throw new NoDirectJourneyAvailableException();
        }
        return toReturn;
    }

    @Override
    public Journey journeyMinStops(String origin, String destStation, String minTime,
            String maxTime) throws StationInvalidException, TimeInvalidException,
            TimeIntervalInvalidException, IncorrectOrderException,
            NoDirectJourneyAvailableException {
        Station orig = getStation(origin);
        Station dest = getStation(destStation);
        checkStations(orig, dest);
        if (!isValidTime(minTime) || !isValidTime(maxTime)) {
            throw new TimeInvalidException();
        }
        if (minTime.compareTo(maxTime) > 0) {
            throw new TimeIntervalInvalidException();
        }
        checkOrder(orig, dest);
        Journey toReturn = findMinStopJourney(orig, dest, minTime, maxTime);
        if(toReturn == null){
            throw new NoDirectJourneyAvailableException();
        }
        return toReturn;
    }

    private Journey findMinStopJourney(Station origin, Station dest, String minTime,
                                       String maxTime) throws NoDirectJourneyAvailableException {
        Journey toReturn = null;
        try {
            Iterator<Journey> it = journeyIterator();
            while (it.hasNext()){
                Journey candidate = it.next();
                if(candidate.containsStop(origin) && candidate.containsStop(dest) &&
                        candidate.getDepTime(origin).compareTo(minTime) >= 0
                        && candidate.getDepTime(origin).compareTo(maxTime) <= 0){
                    if(toReturn == null || isBetterMinStops(candidate, toReturn, origin, dest)){
                        toReturn = candidate;
                    }
                }
            }
        } catch (NoSavedJourneysException e) {
            throw new NoDirectJourneyAvailableException();
        }
        return toReturn;
    }

    private boolean isBetterMinStops(Journey candidate, Journey best, Station orig, Station dest){
        int cmp = candidate.getStopsBetween(orig, dest) - best.getStopsBetween(orig, dest);
        if (cmp == 0) cmp = candidate.getArrTime(dest).compareTo(best.getArrTime(dest));
        if (cmp == 0) cmp = candidate.getDepTime(orig).compareTo(best.getDepTime(orig));
        return cmp < 0 || (cmp == 0 && candidate.getSeq() < best.getSeq());
    }

    private boolean isBetterFind(Journey candidate, Journey best, Station origin){
        int cmp = candidate.getDepTime(origin).compareTo(best.getDepTime(origin));
        return cmp < 0 || (cmp == 0 && candidate.getSeq() < best.getSeq());
    }

    private void checkOrder(Station stationOrigin, Station stationDestination)
            throws IncorrectOrderException{
        if(stationOrigin.getPos() >= stationDestination.getPos())
            throw new IncorrectOrderException();
    }

    private boolean isValidTime(String time){
        if (time == null || time.length() != 5 || time.charAt(2) != ':')
            return false;
        for (int i = 0; i < 5; i++) {
            if (i != 2 && (time.charAt(i) < '0' || time.charAt(i) > '9'))
                return false;
        }
        int hours = (time.charAt(0) - '0') * 10 + (time.charAt(1) - '0');
        int minutes = (time.charAt(3) - '0') * 10 + (time.charAt(4) - '0');
        return hours <= 23 && minutes <= 59;
    }

    private void checkStations(Station stationOrigin, Station stationDestination)
            throws StationInvalidException{
        if (stationOrigin == null || stationDestination == null){
            throw new StationInvalidException();
        }
    }

    private Iterator<Journey> journeyIterator() throws NoSavedJourneysException {
        if(journeys.isEmpty()){
            throw new NoSavedJourneysException();
        }
        return journeys.values();
    }

    @Override
    public int loadStations(String arg) throws NoLineDefinitionException{
        try (Scanner sc = new Scanner(new File(arg))) {
            int n = sc.nextInt();
            sc.nextLine();
            for (int i = 0; i < n; i++)
                addStation(sc.nextLine().trim(), i);
            return n;
        } catch (FileNotFoundException e) {
            throw new NoLineDefinitionException();
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public void load() throws SerFileNotFoundException{
        File file = new File(SER_FILE);
        if (!file.exists())
            throw new SerFileNotFoundException();
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
            this.stations = (Map<String, Station>) ois.readObject();
            this.journeys = (Map<String, Journey>) ois.readObject();
            this.journeySeq = ois.readInt();
            ois.close();
        } catch (IOException | ClassNotFoundException e) {
            throw new SerFileNotFoundException();
        }
    }

    @Override
    public void save(){
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SER_FILE));
            oos.writeObject(this.stations);
            oos.writeObject(this.journeys);
            oos.writeInt(this.journeySeq);
            oos.flush();
            oos.close();
        } catch (IOException e) {
        }
    }
}