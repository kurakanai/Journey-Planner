/**
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 */

package journeyPlanerDB;

import dataStructures.*;
import journeyPlanerDB.exceptions.*;
import java.util.Scanner;
import java.io.*;

/**
 * @complexity Space: O(n)
 */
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

    /**
     * @complexity Time: best O(1), worst O(n)
     */
    @Override
    public Station getStation(String name){
        return stations.get(name.toLowerCase());
    }

    /**
     * @complexity Time: best O(1), worst O(n)
     */
    @Override
    public void addJourney(Journey journeyToAdd) throws JourneyAlreadyExistsException{
        if(journeys.get(journeyToAdd.getId().toLowerCase()) != null)
            throw new JourneyAlreadyExistsException();
        journeyToAdd.setSeq(journeySeq++);
        journeys.put(journeyToAdd.getId().toLowerCase(), journeyToAdd);
    }

    /**
     * @complexity Time: best O(1), worst O(n)
     */
    @Override
    public void addStation(String name, int pos){
        Station station = new StationRecord(name, pos);
        stations.put(name.toLowerCase(), station);
    }

    /**
     * @complexity Time: best O(1), worst O(n)
     */
    @Override
    public void removeJourney(String id) throws JourneyInvalidException{
        if(journeys.get(id.toLowerCase()) == null){
            throw new JourneyInvalidException();
        }
        journeys.remove(id.toLowerCase());
    }

    /**
     * @complexity Time: O(n)
     */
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

    /**
     * Method for getting the journey that stops at both stations
     * and has the earliest departure time(after the given time)
     * @param orig the station of origin
     * @param dest the destination stations
     * @param time the time that the passenger arrives to the station of origin
     * @return the journey that stops at both stations and has the earliest departure time
     * @throws NoDirectJourneyAvailableException if there is no suitable journey
     * @complexity Time: O(n)
     */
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

    /**
     * @complexity Time: O(n)
     */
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
    // Generated with Google Gemini
    @Override
    public int getMinTransfers(Station origin, Station dest)
            throws IncorrectOrderException, UnreachableException {
        checkOrder(origin, dest);
        Set<Journey> visited = new SetLinkedList<>();
        QueueInterface<JourneyNodeClass> queue = new QueueClass<>();

        Iterator<Journey> starters = getJourneysFromStation(origin);
        while (starters.hasNext()) {
            Journey j = starters.next();
            if (j.containsStop(dest)) {
                return 0;
            }
            if (!visited.contains(j)) { // or check put/get depending on your Set API
                visited.put(j);
                queue.enqueue(new JourneyNodeClass(j, 0));
            }
        }

        while (!queue.isEmpty()) {
            JourneyNodeClass current = queue.dequeue();
            Journey currJourney = current.journey;
            int nextTransfers = current.transfers + 1;

            Iterator<Station> allStations = stations.values();
            while (allStations.hasNext()) {
                Station s = allStations.next();
                if (s.getPos() > origin.getPos() && s.getPos() <= dest.getPos()
                        && currJourney.containsStop(s)) {

                    Iterator<Journey> connecting = getJourneysFromStation(s);
                    while (connecting.hasNext()) {
                        Journey nextJourney = connecting.next();
                        if (!visited.contains(nextJourney)) {
                            if (nextJourney.containsStop(dest)) {
                                return nextTransfers;
                            }
                            visited.put(nextJourney);
                            queue.enqueue(new JourneyNodeClass(nextJourney, nextTransfers));
                        }
                    }
                }
            }
        }

        throw new UnreachableException();
    }
    private Iterator<Journey> getJourneysFromStation(Station station){
        Iterator<Journey> allJourneys = journeys.values();
        Set<Journey> eligibleJourneys = new SetLinkedList<>();
        while(allJourneys.hasNext()){
            Journey candidate = allJourneys.next();
            if(candidate.containsStop(station)){
                eligibleJourneys.put(candidate);
            }
        }
        return eligibleJourneys.iterator();
    }
    /**
     * Method to get the journey with the minimum stops between stations
     * @param origin station of origin
     * @param dest destination stations
     * @param minTime the minimum time that a passenger can depart
     * @param maxTime the maximum time that a passenger can depart
     * @return the journey with the minimum stops between stations
     * @throws NoDirectJourneyAvailableException if there is no journey that fits the criteria
     * @complexity Time: O(n)
     */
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

    /**
     * Method to check if the candidate journey has fewer stops between station than the best
     * In case of a draw checks which has the earliest arrival time
     * In case of a draw chacks which has the earliest departure time
     * In case of a draw checks which station is on the system for longer
     * @param candidate the journey to check
     * @param best the best journey so far
     * @param orig the station of origin
     * @param dest the destination station
     * @return true if the candidate has fewer stops between the stations, else return false
     * @complexity best O(1), worst O(n)
     */
    private boolean isBetterMinStops(Journey candidate, Journey best, Station orig, Station dest){
        int cmp = candidate.getStopsBetween(orig, dest) - best.getStopsBetween(orig, dest);
        if (cmp == 0) cmp = candidate.getArrTime(dest).compareTo(best.getArrTime(dest));
        if (cmp == 0) cmp = candidate.getDepTime(orig).compareTo(best.getDepTime(orig));
        return cmp < 0 || (cmp == 0 && candidate.getSeq() < best.getSeq());
    }

    /**
     * Method to check if the candidate journey departures sooner from one station than the best journey
     * In case of a draw checks which station is on the system for longer
     * @param candidate the journey to check
     * @param best the best journey so far
     * @param origin the station that we want to compare which departures sooner
     * @return true if the candidate is better else return false
     * @complexity best O(1), worst O(n)
     */
    private boolean isBetterFind(Journey candidate, Journey best, Station origin){
        int cmp = candidate.getDepTime(origin).compareTo(best.getDepTime(origin));
        return cmp < 0 || (cmp == 0 && candidate.getSeq() < best.getSeq());
    }

    /**
     * Method to check if the given stations are in order
     * @param stationOrigin first station
     * @param stationDestination second station
     * @throws IncorrectOrderException if the stations are in order
     * @complexity best O(1)
     */
    private void checkOrder(Station stationOrigin, Station stationDestination)
            throws IncorrectOrderException{
        if(stationOrigin.getPos() >= stationDestination.getPos())
            throw new IncorrectOrderException();
    }

    /**
     * Method to check if the given time is on the format ("HH:mm")
     * @param time The time to check
     * @return true if is valid else return false
     * @complexity Time: O(1)
     */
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

    /**
     * Check if the given stations are valid
     * @param stationOrigin first station to check
     * @param stationDestination second station to check
     * @throws StationInvalidException if one of the stations(or both) doesn't exist
     * @complexity Time: O(1)
     */
    private void checkStations(Station stationOrigin, Station stationDestination)
            throws StationInvalidException{
        if (stationOrigin == null || stationDestination == null){
            throw new StationInvalidException();
        }
    }

    /**
     * Method for getting an iterator for all journeys
     * @return an iterator for all journeys
     * @throws NoSavedJourneysException if there is no journeys
     * @complexity Time: O(1)
     */
    private Iterator<Journey> journeyIterator() throws NoSavedJourneysException {
        if(journeys.isEmpty()){
            throw new NoSavedJourneysException();
        }
        return journeys.values();
    }

    /**
     * @complexity Time: O(n)
     */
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

    /**
     * @complexity Time: O(n)
     */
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

    /**
     * @complexity Time: O(n)
     */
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