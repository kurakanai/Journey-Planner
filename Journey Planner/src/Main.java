/**
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 * We used AI to help resolve some compilation problems (@SuppressWarnings({"unchecked", "rawtypes"}))
 * and on the implementation of some methods of the dataStructures, and to help understanding the junit Tests
 */

import java.util.Iterator;
import java.util.Scanner;
import journeyPlanerDB.*;
import journeyPlanerDB.exceptions.*;

public class Main {
    public static final String BYE_MESSAGE = """
        Transportation network saved.
        Goodbye.
        """;
    public static final String DESER_FAIL = "No line definition.\n";
    public static final String DESER_FALLBACK_SUCCESS = """
        Transportation network not found.
        Loading line definition. %d stations loaded.
        """;
    public static final String DESER_SUCCESS = "Transportation network restored successfully.\n";
    public static final String JOURNEY_ADD_DUPE = "Journey already exists.\n";
    public static final String JOURNEY_ADD_SUCCESS = "Journey successfully added.\n";
    public static final String JOURNEY_GET_FAIL_UNAVAILABLE = "No direct journey is available.\n";
    public static final String JOURNEY_GET_SUCCESS_TEMPLATE = """
        Journey: %s
        Departure station: %s
        Departure time: %s
        Arrival station: %s
        Arrival time: %s
        """;
    public static final String JOURNEY_GET_SUCCESS_STOPS = "Stops: %d\n";
    public static final String JOURNEY_INVALID = "Invalid journey.\n";
    public static final String JOURNEY_REM_SUCCESS = "Journey successfully removed.\n";
    public static final String ORDER_INVALID = "Stations are not in the correct order.\n";
    public static final String STATION_INVALID = "Invalid station.\n";
    public static final String TIME_INTERVAL_INVALID = "Invalid interval time.\n";
    public static final String TIME_INVALID = "Invalid time.\n";

    //prepared for phase 2
    public static final String DEST_UNREACHABLE = "Destination is unreachable.\n";
    public static final String TRANSFERS_MIN = "Minimum number of transfers: %d\n";

    /**
     * Logic for the findJourney command.
     * @param sc Scanner to read input from.
     * @param database The loaded journey database.
     * @complexity Time: O(n)
     */
    private static void findJourneyCmd(Scanner sc, JourneyDB database) {
        String stationOrigin = sc.nextLine();
        String stationDest = sc.nextLine();
        String passengerTime = sc.nextLine();
        try {
            Journey found = database.findJourney(stationOrigin, stationDest, passengerTime);
            Station origin = database.getStation(stationOrigin);
            Station dest = database.getStation(stationDest);
            System.out.printf(JOURNEY_GET_SUCCESS_TEMPLATE, found.getId(), origin.getName(),
                    found.getDepTime(origin), dest.getName(), found.getArrTime(dest));
        } catch (StationInvalidException e){
            System.out.printf(STATION_INVALID);
        } catch (TimeInvalidException e){
            System.out.printf(TIME_INVALID);
        } catch (IncorrectOrderException e){
            System.out.printf(ORDER_INVALID);
        } catch (NoDirectJourneyAvailableException e){
            System.out.printf(JOURNEY_GET_FAIL_UNAVAILABLE);
        }
    }

    /**
     * Logic for the findJourneyMinStops command.
     * @param sc Scanner to read input from.
     * @param database The loaded journey database.
     * @complexity Time: O(n)
     */
    private static void findJourneyMinStopsCmd(Scanner sc, JourneyDB database) {
        String stationOrigin = sc.nextLine();
        String destStation = sc.nextLine();
        String minTime = sc.next();
        String maxTime = sc.next();
        sc.nextLine();
        try {
            Journey found = database.journeyMinStops(stationOrigin, destStation,
                    minTime, maxTime);
            Station origin = database.getStation(stationOrigin);
            Station dest = database.getStation(destStation);
            System.out.printf(JOURNEY_GET_SUCCESS_TEMPLATE, found.getId(), origin.getName(),
                    found.getDepTime(origin), dest.getName(), found.getArrTime(dest));
            System.out.printf(JOURNEY_GET_SUCCESS_STOPS, found.getStopsBetween(origin, dest));
        } catch (StationInvalidException e){
            System.out.printf(STATION_INVALID);
        } catch (TimeInvalidException e){
            System.out.printf(TIME_INVALID);
        } catch (TimeIntervalInvalidException e){
            System.out.printf(TIME_INTERVAL_INVALID);
        } catch (IncorrectOrderException e){
            System.out.printf(ORDER_INVALID);
        } catch (NoDirectJourneyAvailableException e) {
            System.out.printf(JOURNEY_GET_FAIL_UNAVAILABLE);
        }
    }

    /**
     * Logic for the addJourney command.
     * @param sc Scanner to read input from.
     * @param database The loaded journey database.
     * @complexity Time: best O(1), worst O(n)
     */
    private static void addJourneyCmd(Scanner sc, JourneyDB database) {
        String id = sc.nextLine();
        int numStops = sc.nextInt();
        sc.nextLine();
        Journey journeyToAdd = inputJourney(sc, id, numStops, database);
        try{
            database.addJourney(journeyToAdd);
            System.out.printf(JOURNEY_ADD_SUCCESS);
        } catch(JourneyAlreadyExistsException e){
            System.out.printf(JOURNEY_ADD_DUPE);
        }
    }

    /**
     * Creates a journey form the user input
     * @param sc Main's scanner
     * @param id Journey's id
     * @param stops Journey's number of stops
     * @param database Database where the stations are stored.
     * @return The journey created by the user input
     * @complexity Time: O(n)
     */
    private static Journey inputJourney(Scanner sc, String id, int stops, JourneyDB database){
        Journey journeyToAdd = new JourneyClass(id);
        for(int i = 1; i <= stops; i++){
            String station = sc.nextLine();
            String arrivalTime = "";
            String departureTime = "";
            if(i != 1){
                arrivalTime = sc.nextLine();
            }
            if(i != stops){
                departureTime = sc.nextLine();
            }
            Station depStation = database.getStation(station);
            journeyToAdd.addStop(depStation, arrivalTime, departureTime);
        }
        return journeyToAdd;
    }

    /**
     * Logic for the removeJourney command
     * @param sc Main's scanner
     * @param database database where the journey is going to be removed
     * @complexity Time: best O(1), worst O(n)
     */
    private static void remJourneyCmd(Scanner sc, JourneyDB database) {
        String id = sc.nextLine();
        try {
            database.removeJourney(id);
            System.out.printf(JOURNEY_REM_SUCCESS);
        } catch (JourneyInvalidException e){
            System.out.printf(JOURNEY_INVALID);
        }
    }

    /**
     * Logic for the help command. Simply prints all available commands and what they do.
     * @complexity Time: O(1)
     */
    private static void helpCmd() {
        for (Command cmd : Command.values()) {
            if (cmd != Command.UNKNOWN) {
                System.out.println(cmd.getCommandName() + ": " + cmd.getDescription());
            }
        }
    }

    /**
     * Logic for the quit command. This also saves the database onto a file and prints a quit message.
     * @param database Database that will be saved.
     * @complexity Time: O(n)
     */
    private static void quitCmd(JourneyDB database) {
        database.save();
        System.out.printf(BYE_MESSAGE);
    }

    /**
     * This method keeps the input going, parsing the commands and executing their respective
     * method until a quit command is issued.
     * @param sc Main's scanner.
     * @param database The loaded journey database.
     * @complexity Time: best O(n), worst O(m.n) (for m commands)
     */
    private static void cmdLoop(Scanner sc, JourneyDB database) {
        Command cmd;
        do {
            cmd = Command.fromString(sc.nextLine());
            switch (cmd) {
                case ADD_JOURNEY -> addJourneyCmd(sc, database);
                case REM_JOURNEY -> remJourneyCmd(sc, database);
                case FIND_JOURNEY -> findJourneyCmd(sc, database);
                case FIND_JOURNEY_MIN_STOPS -> findJourneyMinStopsCmd(sc, database);
                case MIN_TRANSFERS -> minTransfersCmd(sc, database);
                case HELP -> helpCmd();
                case QUIT -> quitCmd(database);
            }
        } while (!cmd.equals(Command.QUIT));
    }

    /**
     * Logic responsible for the minTransfers command.
     * Returns the minimum amount of transfers necessary to get from one station to another.
     * @param sc Main's scanner.
     * @param database Database containing the stations.
     * @complexity Time: Todo
     */
    private static void minTransfersCmd(Scanner sc, JourneyDB database) {
        try{
            Station stationDep = database.getStation(sc.nextLine());
            if(stationDep == null){
                throw new StationInvalidException();
            }
            Station stationArr = database.getStation(sc.nextLine());
            if(stationArr == null){
                throw new StationInvalidException();
            }
            System.out.printf(TRANSFERS_MIN, database.getMinTransfers(stationDep, stationArr));
        }
        catch (UnreachableException e){
            System.out.printf(DEST_UNREACHABLE);
        }
        catch (IncorrectOrderException e){
            System.out.printf(ORDER_INVALID);
        }
        catch (StationInvalidException e){
            System.out.printf(STATION_INVALID);
        }
    }

    /**
     * Logic responsible for loading the journey database file onto memory.
     * If the file doesn't exist tries to load the line from a file
     * @param database Database that will be saved.
     * @param args args[0] is the file to load the line
     * @return true if the line ou the database was loaded else return false
     * @complexity Time: O(n)
     */
    private static boolean cmdLoad(JourneyDB database, String[] args) {
        try {
            database.load();
            System.out.printf(DESER_SUCCESS);
            return true;
        } catch (SerFileNotFoundException e) {
            try {
                if (args.length == 0) {
                    throw new NoLineDefinitionException();
                }
                int stationsLoaded = database.loadStations(args[0]);
                System.out.printf(DESER_FALLBACK_SUCCESS, stationsLoaded);
                return true;
            } catch (NoLineDefinitionException ex) {
                System.out.printf(DESER_FAIL);
                return false;
            }
        }
    }

    /**
     * @complexity Time: best O(n), worst O(n + n.m)
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        JourneyDB dataBase = new JourneyDBClass();
        if (cmdLoad(dataBase, args)) {
            cmdLoop(sc, dataBase);
        }
        sc.close();
    }
}