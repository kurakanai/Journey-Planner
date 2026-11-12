package journeyDB;

import dataStructures.Map;
import dataStructures.SepChainHashTable;

public class JourneyClass implements Journey{

    private String id, depTime, arrTime;
    public Map<String, StopInJourney> listOfStations = new SepChainHashTable<>();
    private Station depStation, destStation;
    public JourneyClass(String id){
        this.id = id;
    }
    @Override
    public void addStation(Station station, String arrivalTime, String departureTime) {
        if(arrivalTime.isEmpty()){
            depStation = station;
            depTime = departureTime;
        }
        if(departureTime.isEmpty()){
            destStation = station;
            arrTime = arrivalTime;
        }
        StopInJourney stopInJourney = new StopInJourneyClass(station, arrTime, depTime, listOfStations.size());
        listOfStations.put(station.getName().toLowerCase(), stopInJourney);
    }
    @Override
    public String getId() {
        return id;
    }

    @Override
    public Station getDep() {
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
    public Station getDest() {
        return destStation;
    }

    @Override
    public boolean containsStop(Station station) {
        return listOfStations.get(station.getName()) != null;
    }

    @Override
    public int getStopsBetween(Station dep, Station arr) {
        StopInJourney targetDep = listOfStations.get(dep.getName());
        StopInJourney targetArr = listOfStations.get(arr.getName());
        return targetArr.getNum() - targetDep.getNum();
    }
}
