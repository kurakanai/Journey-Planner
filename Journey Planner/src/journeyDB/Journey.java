package journeyDB;

import java.io.Serializable;

public interface Journey extends Serializable
{
    public void addStation(Station station, String arrivalTime, String departureTime);
    String getId();
    Station getDep();
    String getDepTime();
    String getTimeOfArrival();
    Station getDest();
    boolean containsStop(Station station);
    int getStopsBetween(Station dep, Station arr);
}
