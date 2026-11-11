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

public record StopRecord(String name) implements Stop {

    @Override
    public String getName(){
        return name;
    }

    @Override
    public int getPos() {
        return 0;
    }
}
