package journeyPlanerDB;

public record StationRecord(String name, int pos) implements Station{

    @Override
    public String getName(){
        return name;
    }

    @Override
    public int getPos() {
        return pos;
    }
}
