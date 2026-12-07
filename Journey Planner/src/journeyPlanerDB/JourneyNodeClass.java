package journeyPlanerDB;

public class JourneyNodeClass {
    Journey journey;
    int transfers;

    JourneyNodeClass(Journey journey, int transfers) {
        this.journey = journey;
        this.transfers = transfers;
    }
}
