package journeyDB;

public interface Journey
{
    public void addStation(Stop station);
    String getId();
    Stop getDep();
    Stop getDest();
}
