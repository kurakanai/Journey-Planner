/**
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 */

package journeyPlanerDB;

import dataStructures.Iterator;
import dataStructures.Set;
import dataStructures.SetLinkedList;

import java.io.Serial;

/**
 * @complexity Space O(1)
 */
public class StopClass implements Stop{

    @Serial
    private static final long serialVersionUID = 1L;
    private Station station;
    private String arrTime;
    private String depTime;
    private int num;

    public StopClass(Station station, String arrTime, String depTime, int num){
        this.station = station;
        this.num = num;
        this.arrTime = arrTime;
        this.depTime = depTime;
    }

    /**
     * @complexity Time: O(1)
     */
    @Override
    public String getArrTime() {
        return arrTime;
    }

    /**
     * @complexity Time: O(1)
     */
    @Override
    public String getDepTime() {
        return depTime;
    }

    /**
     * @complexity Time: O(1)
     */
    @Override
    public Station getStation() {
        return station;
    }

    /**
     * @complexity Time: O(1)
     */
    @Override
    public int getNum() {
        return num;
    }

}
