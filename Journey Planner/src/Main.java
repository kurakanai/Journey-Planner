import journeyDB.*;
import journeyDB.exceptions.*;
import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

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
    public static final String DEST_UNREACHABLE = "Destination is unreachable.\n";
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
    public static final String JOURNEY_GET_SUCCESS_STOPS_APPEND = "Stops: %d\n";
    public static final String JOURNEY_INVALID = "Invalid journey.\n";
    public static final String JOURNEY_REM_SUCCESS = "Journey successfully removed.\n";
    public static final String ORDER_INVALID = "Stations are not in the correct order.\n";
    public static final String STATION_INVALID = "Invalid station.\n";
    public static final String TIME_INTERVAL_INVALID = "Invalid interval time.\n";
    public static final String TIME_INVALID = "Invalid time.\n";
    public static final String TRANSFERS_MIN = "Minimum number of transfers: %d\n";

    private static void addJourneyCmd(Scanner sc, JourneyDB database) {
        String journeyID = sc.nextLine();
        int numStops = sc.nextInt();
        sc.nextLine();
        Journey journeyToAdd = new JourneyClass(journeyID);
        for(int i = 1; i <= numStops; i++){
            String station = sc.nextLine();
            String arrivalTime;
            String departureTime;
            if(i != 1){
                arrivalTime = sc.nextLine();
            }
            if(i != numStops){
                departureTime = sc.nextLine();
            }
            Stop depStation = database.getStop(station);
            journeyToAdd.addStation(depStation, arrivalTime, departureTime);
        }
        try{
            database.addJourney(journeyToAdd);
            System.out.printf(JOURNEY_ADD_SUCCESS);
        } catch (JourneyAlreadyExistsException e){
            System.out.printf(JOURNEY_ADD_DUPE);
        }
    }

    private static void findJourneyCmd(Scanner sc, JourneyDB database) {
        try {
            String stationOrigin = sc.nextLine();
            String stationDest = sc.nextLine();
            LocalTime passengerTime = LocalTime.parse(sc.nextLine(), DateTimeFormatter.ofPattern("HH:mm"));
            Journey foundJourney = database.findJourney(stationOrigin, stationDest, passengerTime, 0);
            Stop matchDeparture = foundJourney.getDep();
            Stop matchArrival = foundJourney.getDest();
            System.out.printf(JOURNEY_GET_SUCCESS_TEMPLATE, foundJourney.getId(), matchDeparture.getName(),
                    foundJourney.getDepTimeStr(), matchArrival.getName(), foundJourney.getTimeOfArrivalStr());
        } catch (StationInvalidException e){
            System.out.printf(STATION_INVALID);
        } catch (IncorrectOrderException e){
            System.out.printf(ORDER_INVALID);
        } catch (TimeInvalidException e){
            System.out.printf(TIME_INVALID);
        } catch (NoDirectJourneyAvailableException e){
            System.out.printf(JOURNEY_GET_FAIL_UNAVAILABLE);
        }
    }

    private static void findJourneyMinStopsCmd(Scanner sc, JourneyDB database) {
        try {
            String stationOrigin = sc.nextLine();
            String stationDest = sc.nextLine();
            LocalTime minTime = LocalTime.parse(sc.nextInt() + ":" + sc.nextInt(), DateTimeFormatter.ofPattern("HH:mm"));
            sc.nextLine();
            LocalTime maxTime = LocalTime.parse(sc.nextInt() + ":" + sc.nextInt(), DateTimeFormatter.ofPattern("HH:mm"));
            sc.nextLine();
            if(maxTime.isBefore(minTime)){
                throw new TimeIntervalInvalidException();
            }
            Journey foundJourney = database.findJourneyMinStops(stationOrigin, stationDest, minTime, maxTime);
            Stop matchDeparture = foundJourney.getDep();
            Stop matchArrival = foundJourney.getDest();
            System.out.printf(JOURNEY_GET_SUCCESS_TEMPLATE, foundJourney.getId(), matchDeparture.getName(),
                    foundJourney.getTimeOfArrivalStr(), matchArrival.getName(), foundJourney.getTimeOfArrivalStr());
            System.out.printf(JOURNEY_GET_SUCCESS_STOPS_APPEND,
                    foundJourney.getStopsBetween(database.getStop(stationOrigin), database.getStop(stationDest)));
        } catch (StationInvalidException e){
            System.out.printf(STATION_INVALID);
        } catch (IncorrectOrderException e){
            System.out.printf(ORDER_INVALID);
        } catch (NoDirectJourneyAvailableException e) {
            System.out.printf(JOURNEY_GET_FAIL_UNAVAILABLE);
        } catch (DateTimeParseException e){
            System.out.printf(TIME_INVALID);
        } catch (TimeIntervalInvalidException e){
            System.out.printf(TIME_INTERVAL_INVALID);
        }
    }

    private static void remJourneyCmd(Scanner sc, JourneyDB database) {
        String journeyID = sc.nextLine();
        try {
            database.remJourney(journeyID);
            System.out.println(JOURNEY_REM_SUCCESS);
        } catch (JourneyInvalidException e){
            System.out.println(JOURNEY_INVALID);
        }
    }

    private static void helpCmd() {
        for (Command cmd : Command.values()) {
            if (cmd != Command.UNKNOWN) {
                System.out.println(cmd.getCommandName() + ": " + cmd.getDescription());
            }
        }
    }

    private static void quitCmd(JourneyDB database) {
        database.save();
        System.out.printf(BYE_MESSAGE);
    }

    private static void cmdLoop(Scanner sc, JourneyDB database) {
        Command cmd;
        do {
            cmd = Command.fromString(sc.nextLine());
            switch (cmd) {
                case ADD_JOURNEY -> addJourneyCmd(sc, database);
                case REM_JOURNEY -> remJourneyCmd(sc, database);
                case FIND_JOURNEY -> findJourneyCmd(sc, database);
                case FIND_JOURNEY_MIN_STOPS -> findJourneyMinStopsCmd(sc, database);
                case HELP -> helpCmd();
                case QUIT -> quitCmd(database);
            }
        } while (!cmd.equals(Command.QUIT));
    }

    public static void main(String[] argv) {
        JourneyDB database = new JourneyDBClass();
        try{
            database.load();
            System.out.printf(DESER_SUCCESS);
        }
        catch (SerFileNotFoundException e){
            try{
                int stationsLoaded = database.loadLD(argv[0]);
                System.out.printf(DESER_FALLBACK_SUCCESS, stationsLoaded);
            } catch (NoLineDefinitionException ex){
                System.out.printf(DESER_FAIL);
            }
        }
        if(database.hasLoaded()){
            Scanner sc = new Scanner(System.in);
            cmdLoop(sc, database);
            sc.close();
        }
    }
}