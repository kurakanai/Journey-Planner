/**
 * The Command enum, including all commands and their descriptions. Also includes a parser.
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 *
 */
public enum Command implements CommandInterface {
    ADD_JOURNEY("addJourney",
            "Inserts a new journey into the transportation network."),
    REM_JOURNEY("removeJourney",
            "Removes the given journey from the transportation network."),
    FIND_JOURNEY("findJourney",
            "Finds the earliest journey that allows a passenger to travel from one station to another."),
    FIND_JOURNEY_MIN_STOPS("findJourneyMinStops",
            "Finds the direct journey with the minimum number of stops."),
    MIN_TRANSFERS("minTransfers",
            "Determines the minimum number of transfers required to travel between two stations."),
    HELP("help",
            "Displays the list of available commands."),
    QUIT("quit",
            "Saves the transportation network and terminates the application."),
    UNKNOWN("", "");

    private final String commandName;
    private final String description;

    Command(String commandName, String description) {
        this.commandName = commandName;
        this.description = description;
    }

    @Override
    public String getCommandName() {
        return commandName;
    }

    @Override
    public String getDescription() {
        return description;
    }

    /**
     * Gets a command from a string.
     * @param text The string to parse as a Command.
     * @return The command object the string corresponds to.
     *
     */
    public static Command fromString(String text) {
        Command comm = UNKNOWN;
        for(Command command : values()){
            if(command.commandName.equalsIgnoreCase(text))
                comm = command;
        }
        return comm;
    }
}
