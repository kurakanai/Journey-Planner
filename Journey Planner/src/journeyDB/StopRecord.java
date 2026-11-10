/**
 * City Record
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 *
 */

package journeyDB;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public record StopRecord(String name, LocalTime timeOfArrival) implements Stop {

    @Override
    public String getName(){
        return name;
    }

    @Override
    public LocalTime getTimeOfArrival(){
        return timeOfArrival;
    }

    @Override
    public String getTimeOfArrivalStr() {
        return timeOfArrival.format(DateTimeFormatter.ofPattern("HH:mm"));
    }
}
