package journeyDB;

import java.time.LocalTime;

public interface Journey
{
    public void addStation(Stop station, LocalTime arrivalTime);
    String getId();
    Stop getDep();
    String getDepTime();
    String getDepTimeStr();
    String getTimeOfArrival();
    String getTimeOfArrivalStr();
    Stop getDest();
}
