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
public static final String JOURNEY_INVALID = "Invalid journey.\n";
public static final String JOURNEY_REM_SUCCESS = "Journey successfully removed.\n";
public static final String ORDER_INVALID = "Stations are not in the correct order.\n";
public static final String STATION_INVALID = "Invalid station.\n";
public static final String TIME_INVALID = "Invalid time.\n";
public static final String TRANSFERS_MIN = "Minimum number of transfers: %d\n";

private static void notImplPlaceholder(){
    System.out.println("Not fully implemented yet.");
}
private static void findJourneyMinStopsCmd(Scanner sc) {
    notImplPlaceholder();
    // TODO: actually do stuff
    String stationOrigin = sc.nextLine();
    String stationDest = sc.nextLine();
    // TODO: Parse the rest (unsure on how to parse times?)
}

private static void findJourneyCmd(Scanner sc) {
    notImplPlaceholder();
    // TODO: actually do stuff
    String stationOrigin = sc.nextLine();
    // if invalid
    System.out.printf(STATION_INVALID);
    String stationDest = sc.nextLine();
    // if invalid
    System.out.printf(STATION_INVALID);
    // if order invalid
    System.out.printf(ORDER_INVALID);
    String passengerTime = sc.nextLine();
    // if invalid
    System.out.printf(TIME_INVALID);
    System.out.printf(JOURNEY_GET_SUCCESS_TEMPLATE);
    // if fail
    System.out.printf(JOURNEY_GET_FAIL_UNAVAILABLE);
}

private static void remJourneyCmd(Scanner sc) {
    notImplPlaceholder();
    String journeyID = sc.nextLine();
    // TODO: actually do stuff
    System.out.println(JOURNEY_REM_SUCCESS);
    // if invalid
    System.out.println(JOURNEY_INVALID);
}

private static void addJourneyCmd(Scanner sc) {
    notImplPlaceholder();
    String journeyID = sc.nextLine();
    int numStops = sc.nextInt();
    sc.nextLine();
    for(int i = 0; i < numStops; i++){
        String station1 = sc.nextLine();
        String depTime = sc.nextLine();
        String station2 = sc.nextLine();
        String arrTime = sc.nextLine();
        // TODO: add station to journey after reading
    }
    // TODO: Add dupe check (depends on basic interface structure)
    System.out.printf(JOURNEY_ADD_SUCCESS);
    // if dupe
    System.out.printf(JOURNEY_ADD_DUPE);

}
private static void helpCmd() {
    for (Command cmd : Command.values()) {
        if (cmd != Command.UNKNOWN) {
            System.out.println(cmd.getCommandName() + ": " + cmd.getDescription());
        }
    }
}
private static void quitCmd() {
    System.out.printf(BYE_MESSAGE);
}
private static void cmdLoop(Scanner sc) {
    Command cmd;
    do {
        cmd = Command.fromString(sc.nextLine());
        switch (cmd) {
            case ADD_JOURNEY -> addJourneyCmd(sc);
            case REM_JOURNEY -> remJourneyCmd(sc);
            case FIND_JOURNEY -> findJourneyCmd(sc);
            case FIND_JOURNEY_MIN_STOPS -> findJourneyMinStopsCmd(sc);
            case HELP -> helpCmd();
            case QUIT -> quitCmd();
        }
    } while (!cmd.equals(Command.QUIT));
}

void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    Scanner sc = new Scanner(System.in);
    cmdLoop(sc);
    sc.close();
}
