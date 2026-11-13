package journeyPlanerDB;

import dataStructures.*;

import java.io.*;

/**
 * @complexity Space: O(s) s stops
 */
public class JourneyClass implements Journey{

    @Serial
    private static final long serialVersionUID = 1L;

    private String id;
    private int seq;
    public Map<String, Stop> listOfStops;
    private Station depStation, destStation;

    /**
     * Constructor method for a journey class.
     * @param id Journey's desired ID on the system.
     */
    public JourneyClass(String id) {
        this.id = id;
        listOfStops = new SepChainHashTable<>();
    }

    /**
     * @complexity Time: O(1)
     */
    @Override
    public String getId() {
        return id;
    }

    /**
     * @complexity Time: O(1)
     */
    @Override
    public void setSeq(int seq) {
        this.seq = seq;
    }

    /**
     * @complexity Time: O(1)
     */
    @Override
    public int getSeq() {
        return seq;
    }

    /**
     * @complexity Time: O(1)
     */
    @Override
    public Station getDepStation() {
        return depStation;
    }

    /**
     * @complexity Time: O(1)
     */
    @Override
    public Station getDestStation() {
        return destStation;
    }

    /**
     * @complexity Time: best O(1), worst O(s) s stops
     */
    @Override
    public String getDepTime(Station station){
        Stop stop = listOfStops.get(station.getName().toLowerCase());
        return stop.getDepTime();
    }

    /**
     * @complexity Time: best O(1), worst O(s) s stops
     */
    @Override
    public String getArrTime(Station station){
        Stop stop = listOfStops.get(station.getName().toLowerCase());
        return stop.getArrTime();
    }

    /**
     * @complexity Time: best O(1), worst O(s) s stops
     */
    @Override
    public boolean containsStop(Station station) {
        return listOfStops.get(station.getName().toLowerCase()) != null;
    }

    /**
     * @complexity Time: best O(1), worst O(s) s stops
     */
    @Override
    public int getStopsBetween(Station dep, Station arr) {
        Stop targetDep = listOfStops.get(dep.getName().toLowerCase());
        Stop targetArr = listOfStops.get(arr.getName().toLowerCase());
        return targetArr.getNum() - targetDep.getNum();
    }

    /**
     * @complexity Time: best O(1), worst O(s) s stops
     */
    @Override
    public void addStop(Station station, String arrivalTime, String departureTime){
        if(arrivalTime.isEmpty()){
            depStation = station;
        }
        if(departureTime.isEmpty()){
            destStation = station;
        }
        Stop stop = new StopClass(station, arrivalTime, departureTime, listOfStops.size());
        listOfStops.put(station.getName().toLowerCase(), stop);
    }
}
