package journeyDB;

public class StationInJourneyClass implements StationInJourney{
    private Stop station;
    private String arrTime, depTime;
    private int num;
    @Override
    public String getArrTime() {
        return arrTime;
    }

    @Override
    public String getDepTime() {
        return depTime;
    }

    @Override
    public Stop getStation() {
        return station;
    }

    @Override
    public int getNum() {
        return num;
    }

    public StationInJourneyClass(Stop station, String arrTime, String depTime, int num){
        this.station = station;
        this.num = num;
        this.arrTime = arrTime;
        this.depTime = depTime;
    }
}
