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
