package journeyDB;

import dataStructures.ArrayClass;
import dataStructures.TwoWayList;

import java.time.LocalTime;

public class JourneyClass implements Journey{

    private final String id;
    private TwoWayList listOfStations = new ArrayClass();
    private Stop depStation, destStation;
    public JourneyClass(String id){
        this.id = id;
    }
    @Override
    public void addStation(Stop station, String arrivalTime, String departureTime) {
        if(arrivalTime.isEmpty()){
            depStation = station;
        }
        if(departureTime.isEmpty()){
            destStation = station;
        }
        listOfStations.addLast(station);
    }
    @Override
    public String getId() {
        return id;
    }

    @Override
    public Stop getDep() {
        return depStation;
    }

    @Override
    public String getDepTime() {
        return null;
    }

    @Override
    public String getTimeOfArrival() {
        return "";
    }

    @Override
    public Stop getDest() {
        return destStation;
    }

    @Override
    public boolean containsStop(Stop stop) {
        return false;
    }

    @Override
    public int getStopsBetween(Stop dep, Stop arr) {
        return 0;
    }
}
