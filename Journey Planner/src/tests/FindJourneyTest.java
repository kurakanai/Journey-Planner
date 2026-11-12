package tests;

import journeyPlanerDB.exceptions.*;
import journeyPlanerDB.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test the findJourney command
 */
public class FindJourneyTest {

    private JourneyDB database;

    @BeforeEach
    public void setup() throws Exception {
        database = new JourneyDBClass();
        database.addStation("Lisbon", 0);
        database.addStation("Sintra", 1);
        database.addStation("Cascais", 2);

        Journey j1 = new JourneyClass("J1");
        j1.addStop(database.getStation("Lisbon"), "", "08:00");
        j1.addStop(database.getStation("Cascais"), "09:00", "");
        database.addJourney(j1);

        Journey j2 = new JourneyClass("J2");
        j2.addStop(database.getStation("Lisbon"), "", "08:30");
        j2.addStop(database.getStation("Cascais"), "09:15", "");
        database.addJourney(j2);
    }

    @Test
    public void testFindJourneySuccess() throws Exception {
        Journey found = database.findJourney("Lisbon", "Cascais", "07:30");

        assertEquals("J1", found.getId());
    }

    @Test
    public void testFindJourneyInvalidStationThrowsException() {
        boolean exceptionThrown = false;
        try {
            database.findJourney("Lisbon", "Porto", "07:30");
        } catch (StationInvalidException e) {
            exceptionThrown = true;
        } catch (Exception e) {
            exceptionThrown = false;
        }
        assertTrue(exceptionThrown);
    }

    @Test
    public void testFindJourneyIncorrectOrderThrowsException() {
        boolean exceptionThrown = false;
        try {
            database.findJourney("Cascais", "Lisbon", "07:30");
        } catch (IncorrectOrderException e) {
            exceptionThrown = true;
        } catch (Exception e) {
            exceptionThrown = false;
        }
        assertTrue(exceptionThrown);
    }

    @Test
    public void testFindJourneyNoDirectAvailableThrowsException() {
        boolean exceptionThrown = false;
        try {
            database.findJourney("Lisbon", "Cascais", "10:00");
        } catch (NoDirectJourneyAvailableException e) {
            exceptionThrown = true;
        } catch (Exception e) {
            exceptionThrown = false;
        }
        assertTrue(exceptionThrown);
    }
}