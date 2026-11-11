package journeyDB;

import java.time.LocalTime;

public class JourneyClass implements Journey{

    private final String id;
    public JourneyClass(String id){
        this.id = id;
    }
    @Override
    public void addStation(Stop station, LocalTime arrivalTime) {

    }
    @Override
    public String getId() {
        return id;
    }

    @Override
    public Stop getDep() {
        return null;
    }

    @Override
    public LocalTime getDepTime() {
        return null;
    }

    @Override
    public String getDepTimeStr() {
        return "";
    }

    @Override
    public String getTimeOfArrival() {
        return "";
    }

    @Override
    public String getTimeOfArrivalStr() {
        return "";
    }

    @Override
    public Stop getDest() {
        return null;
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
