package journeyDB;

import dataStructures.Map;
import dataStructures.SepChainHashTable;

public class JourneyClass implements Journey{

    private String id, depTime, arrTime;
    public Map<String, StationInJourney> listOfStations = new SepChainHashTable<>();
    private Stop depStation, destStation;
    public JourneyClass(String id){
        this.id = id;
    }
    @Override
    public void addStation(Stop station, String arrivalTime, String departureTime) {
        if(arrivalTime.isEmpty()){
            depStation = station;
            depTime = departureTime;
        }
        if(departureTime.isEmpty()){
            destStation = station;
            arrTime = arrivalTime;
        }
        StationInJourney stationInJourney = new StationInJourneyClass(station, arrTime, depTime, listOfStations.size());
        listOfStations.put(station.getName().toLowerCase(), stationInJourney);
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
        return depTime;
    }

    @Override
    public String getTimeOfArrival() {
        return arrTime;
    }

    @Override
    public Stop getDest() {
        return destStation;
    }

    @Override
    public boolean containsStop(Stop stop) {
        return listOfStations.get(stop.getName()) != null;
    }

    @Override
    public int getStopsBetween(Stop dep, Stop arr) {
        StationInJourney targetDep = listOfStations.get(dep.getName());
        StationInJourney targetArr = listOfStations.get(arr.getName());
        return targetArr.getNum() - targetDep.getNum();
    }
}
