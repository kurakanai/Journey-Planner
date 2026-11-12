package tests;

import journeyPlanerDB.*;
import journeyPlanerDB.exceptions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test the addJourney command
 */
public class AddJourneyTest {

    private JourneyDB database;
    private Station lisbon;
    private Station sintra;
    private Station cascais;

    @BeforeEach
    public void setup() {
        database = new JourneyDBClass();
        database.addStation("Lisbon", 0);
        database.addStation("Sintra", 1);
        database.addStation("Cascais", 2);

        lisbon = database.getStation("Lisbon");
        sintra = database.getStation("Sintra");
        cascais = database.getStation("Cascais");
    }

    @Test
    public void testAddSingleJourneySuccess() throws Exception {
        Journey j1 = new JourneyClass("J1");
        j1.addStop(lisbon, "", "08:00");
        j1.addStop(sintra, "08:30", "");

        database.addJourney(j1);

        Journey found = database.findJourney("Lisbon", "Sintra", "07:00");
        assertEquals("J1", found.getId());
    }

    @Test
    public void testAddMultipleDistinctJourneys() throws Exception {
        Journey j1 = new JourneyClass("J1");
        j1.addStop(lisbon, "", "08:00");
        j1.addStop(sintra, "08:30", "");

        Journey j2 = new JourneyClass("J2");
        j2.addStop(sintra, "", "09:00");
        j2.addStop(cascais, "09:30", "");

        database.addJourney(j1);
        database.addJourney(j2);

        Journey found1 = database.findJourney("Lisbon", "Sintra", "07:00");
        assertEquals("J1", found1.getId());

        Journey found2 = database.findJourney("Sintra", "Cascais", "08:00");
        assertEquals("J2", found2.getId());
    }

    @Test
    public void testAddDuplicateJourneyIdThrowsException() {
        Journey j1 = new JourneyClass("J1");
        j1.addStop(lisbon, "", "08:00");
        j1.addStop(sintra, "08:30", "");

        try {
            database.addJourney(j1);
        } catch (JourneyAlreadyExistsException e) {
        }

        Journey j2 = new JourneyClass("J1");
        j2.addStop(sintra, "", "09:00");
        j2.addStop(cascais, "09:30", "");

        boolean exceptionThrown = false;

        try {
            database.addJourney(j2);
        } catch (JourneyAlreadyExistsException e) {
            exceptionThrown = true;
        }

        assertTrue(exceptionThrown);
    }
}