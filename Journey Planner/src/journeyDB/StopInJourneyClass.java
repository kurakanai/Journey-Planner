package journeyDB;

public class StopInJourneyClass implements StopInJourney {
    private Station station;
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
    public Station getStation() {
        return station;
    }

    @Override
    public int getNum() {
        return num;
    }

    public StopInJourneyClass(Station station, String arrTime, String depTime, int num){
        this.station = station;
        this.num = num;
        this.arrTime = arrTime;
        this.depTime = depTime;
    }
}
