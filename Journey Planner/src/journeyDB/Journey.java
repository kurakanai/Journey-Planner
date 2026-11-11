package journeyDB;

import java.io.Serializable;
import java.time.LocalTime;

public interface Journey extends Serializable
{
    public void addStation(Stop station, LocalTime arrivalTime);
    String getId();
    Stop getDep();
    LocalTime getDepTime();
    String getDepTimeStr();
    String getTimeOfArrival();
    String getTimeOfArrivalStr();
    Stop getDest();
    boolean containsStop(Stop stop);
    int getStopsBetween(Stop dep, Stop arr);
}
