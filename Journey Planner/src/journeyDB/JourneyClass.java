package journeyDB;

import java.time.LocalTime;

public class JourneyClass implements Journey{

    private String id;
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
    public Stop getDest() {
        return null;
    }
}
