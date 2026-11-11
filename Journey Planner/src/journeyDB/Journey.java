package journeyDB;

import java.io.Serializable;
import java.time.LocalTime;

public interface Journey extends Serializable
{
    public void addStation(Stop station, String arrivalTime, String departureTime);
    String getId();
    Stop getDep();
    String getDepTime();
    String getTimeOfArrival();
    Stop getDest();
    boolean containsStop(Stop stop);
    int getStopsBetween(Stop dep, Stop arr);
}
