
/**
 * This class is part of the "World of Zuul" application.s
 * "World of Zuul" is a very simple, text based adventure game.
 * 
 * This class holds an enumeration table of all command words known to the game.
 * It is used to recognise commands as they are typed in.
 *
 * @author Michael Kolling and David J. Barnes + D.Bureau +Hamadeh Dina
 * @version 2008.03.30 + 2019.09.25 + 2023.03.22
 */
public class CommandWords {
    // a constant array that will hold all valid command words
    private static final String[] aValidCommands = { "go", "help", "quit", "look", "eat", "back", "test", "take",
            "drop", "inventory", "charge", "fire", "win" };
    private static final String[] aValiDirection = { "north", "south", "east", "west", "down", "up" };

    /**
     * Check whether a given String is a valid command word.
     * 
     * @return true if a given string is a valid command,
     *         false if it isn't.
     */
    public boolean isCommand(final String pString) {
        for (int vI = 0; vI < aValidCommands.length; vI++) {
            if (aValidCommands[vI].equals(pString))
                return true;
        } // for
          // if we get here, the string was not found in the commands :
        return false;
    } // isCommand()

    /**
     * Verifie si la direction est valide
     * 
     * @param pString, c'est la chaine de caractère à vérifier
     * @return Vrai si c'est une direction valide et faux si ce n'est pas le cas
     */
    public static boolean isDirection(final String pString) {
        for (int i = 0; i < aValiDirection.length; i++) {
            if (aValiDirection[i].equals(pString)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Affiche toutes les commandes valides
     */
    public String getCommandList() {
        String vCommandList = "";
        for (String command : aValidCommands) {
            vCommandList += command + " ";
        }
        return vCommandList;
    }// showAll()

} // CommandWords