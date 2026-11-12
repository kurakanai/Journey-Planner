package tests;

import journeyPlanerDB.exceptions.*;
import journeyPlanerDB.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test the removeJourney command
 */
public class RemoveJourneyTest {

    private JourneyDB database;
    private Station lisbon;
    private Station sintra;

    @BeforeEach
    public void setup() throws Exception {
        database = new JourneyDBClass();
        database.addStation("Lisbon", 0);
        database.addStation("Sintra", 1);

        lisbon = database.getStation("Lisbon");
        sintra = database.getStation("Sintra");

        Journey j1 = new JourneyClass("J1");
        j1.addStop(lisbon, "", "08:00");
        j1.addStop(sintra, "08:30", "");

        database.addJourney(j1);
    }

    @Test
    public void testRemoveExistingJourneySuccess() {
        boolean removeFail = false;

        try {
            database.removeJourney("J1");
        } catch (Exception e) {
            removeFail = true;
        }

        assertFalse(removeFail);

        boolean exceptionThrown = false;
        try {
            database.findJourney("Lisbon", "Sintra", "07:00");
        } catch (NoDirectJourneyAvailableException e) {
            exceptionThrown = true;
        } catch (Exception e) {
            exceptionThrown = false;
        }

        assertTrue(exceptionThrown);
    }

    @Test
    public void testRemoveNonExistentJourneyThrowsException() {
        boolean exceptionThrown = false;

        try {
            database.removeJourney("J99");
        } catch (JourneyInvalidException e) {
            exceptionThrown = true;
        } catch (Exception e) {
            exceptionThrown = false;
        }
        assertTrue(exceptionThrown);
    }

    @Test
    public void testRemoveJourneyCaseInsensitive() {
        boolean removeFail = false;

        try {
            database.removeJourney("j1");
        } catch (Exception e) {
            removeFail = true;
        }

        assertFalse(removeFail);
    }
}