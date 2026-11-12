package journeyPlanerDB;
import java.io.*;

public interface Stop extends Serializable{
    String getArrTime();

    String getDepTime();

    Station getStation();

    int getNum();
}
