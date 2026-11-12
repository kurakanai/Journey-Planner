package journeyPlanerDB;
import java.io.*;

public interface Journey extends Serializable{

    String getId();

    void setSeq(int seq);

    int getSeq();

    Station getDepStation();

    Station getDestStation();

    String getDepTime(Station station);

    String getArrTime(Station station);

    boolean containsStop(Station station);

    int getStopsBetween(Station dep, Station arr);

    void addStop(Station station, String arrivalTime, String departureTime);
}