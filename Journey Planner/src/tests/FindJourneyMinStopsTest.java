package tests;

import journeyPlanerDB.exceptions.*;
import journeyPlanerDB.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test the findJourneyMInStops command
 */
public class FindJourneyMinStopsTest {

    private JourneyDB database;

    @BeforeEach
    public void setup() throws Exception{
        database = new JourneyDBClass();
        database.addStation("Lisbon", 0);
        database.addStation("Sintra", 1);
        database.addStation("Cascais", 2);

        Journey j1 = new JourneyClass("J1");
        j1.addStop(database.getStation("Lisbon"), "", "08:00");
        j1.addStop(database.getStation("Sintra"), "08:30", "08:35");
        j1.addStop(database.getStation("Cascais"), "09:00", "");
        database.addJourney(j1);

        Journey j2 = new JourneyClass("J2");
        j2.addStop(database.getStation("Lisbon"), "", "08:15");
        j2.addStop(database.getStation("Cascais"), "08:45", "");
        database.addJourney(j2);
    }

    @Test
    public void testFindJourneyMinStopsSuccess() throws Exception {
        Journey found = database.journeyMinStops("Lisbon", "Cascais", "07:00", "09:00");

        assertEquals("J2", found.getId());
    }

    @Test
    public void testFindJourneyMinStopsTimeIntervalInvalidThrowsException() {
        boolean exceptionThrown = false;
        try {
            database.journeyMinStops("Lisbon", "Cascais", "10:00", "09:00");
        } catch (TimeIntervalInvalidException e) {
            exceptionThrown = true;
        } catch (Exception e) {
            exceptionThrown = false;
        }
        assertTrue(exceptionThrown);
    }

    @Test
    public void testFindJourneyMinStopsOutsideIntervalThrowsException() {
        boolean exceptionThrown = false;
        try {
            database.journeyMinStops("Lisbon", "Cascais", "06:00", "07:00");
        } catch (NoDirectJourneyAvailableException e) {
            exceptionThrown = true;
        } catch (Exception e) {
            exceptionThrown = false;
        }
        assertTrue(exceptionThrown);
    }
}