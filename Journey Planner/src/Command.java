/**
 * @author Dinis Pó - d.po@campus.fct.unl.pt - 70975
 * @author Afonso Martins - afma.martins@campus.fct.unl.pt - 74365
 * @version 1.0
 */

/**
 * @complexity Time: O(1)
 */
public enum Command{
    ADD_JOURNEY("addJourney",
            "Inserts a new journey into the transportation network."),
    FIND_JOURNEY("findJourney",
            "Finds the earliest journey that allows a passenger to travel from one station to another."),
    FIND_JOURNEY_MIN_STOPS("findJourneyMinStops",
            "Finds the direct journey with the minimum number of stops."),
    REM_JOURNEY("removeJourney",
            "Removes the given journey from the transportation network."),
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

    /**
     * Method to get the command's name
     * @return the command's name
     * @complexity Time: O(1)
     */
    public String getCommandName() {
        return commandName;
    }

    /**
     * Method to get the command's description
     * @return the command's description
     * @complexity Time: O(1)
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets a command from a string.
     * @param text The string to parse as a Command.
     * @return The command object the string corresponds to.
     * @complexity Time: O(1)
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