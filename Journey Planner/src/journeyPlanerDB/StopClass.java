package journeyPlanerDB;

import java.io.Serial;

public class StopClass implements Stop{
    @Serial
    private static final long serialVersionUID = 1L;
    private Station station;
    private String arrTime, depTime;
    private int num;

    public StopClass(Station station, String arrTime, String depTime, int num){
        this.station = station;
        this.num = num;
        this.arrTime = arrTime;
        this.depTime = depTime;
    }

    @Override
    public String getArrTime() {
        return arrTime;
    }

    @Override
    public String getDepTime() {
        return depTime;
    }

    @Override
    public Station getStation() {
        return station;
    }

    @Override
    public int getNum() {
        return num;
    }
}
