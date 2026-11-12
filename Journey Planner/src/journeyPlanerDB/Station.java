package journeyPlanerDB;
import java.io.*;

public interface Station extends Serializable{

    /**
     * Method for getting the station's name
     * @return the station's name
     */
    String getName();

    /**
     * Method for getting the station's position on the line
     * @return the station's position on the line
     */
    int getPos();
}
