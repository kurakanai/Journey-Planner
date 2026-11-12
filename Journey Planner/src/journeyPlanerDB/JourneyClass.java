package journeyPlanerDB;

import dataStructures.*;

import java.io.*;

public class JourneyClass implements Journey{

    @Serial
    private static final long serialVersionUID = 1L;

    private final String id;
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

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void setSeq(int seq) {
        this.seq = seq;
    }

    @Override
    public int getSeq() {
        return seq;
    }

    @Override
    public Station getDepStation() {
        return depStation;
    }

    @Override
    public Station getDestStation() {
        return destStation;
    }

    @Override
    public String getDepTime(Station station){
        Stop stop = listOfStops.get(station.getName().toLowerCase());
        return stop.getDepTime();
    }

    @Override
    public String getArrTime(Station station){
        Stop stop = listOfStops.get(station.getName().toLowerCase());
        return stop.getArrTime();
    }

    @Override
    public boolean containsStop(Station station) {
        return listOfStops.get(station.getName().toLowerCase()) != null;
    }

    @Override
    public int getStopsBetween(Station dep, Station arr) {
        Stop targetDep = listOfStops.get(dep.getName().toLowerCase());
        Stop targetArr = listOfStops.get(arr.getName().toLowerCase());
        return targetArr.getNum() - targetDep.getNum();
    }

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
