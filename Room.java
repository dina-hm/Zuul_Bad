import java.util.HashMap;
//import java.util.Set;

/**
 * Classe Room - un lieu du jeu d'aventure Zuul.
 *
 * @author Hamadeh Dina
 */
public class Room {
    private String aDescription;
    private HashMap<String, Room> Exits;
    private String aImageName;
    // private HashMap<String, Items> aItem;
    private ItemList aItemList;

    /**
     * constructeur
     * 
     * @param pRoomName nom de la room
     * @param pImage    nom de l'image
     */
    public Room(final String pRoomName, final String pImage) {
        this.aDescription = pRoomName;
        this.Exits = new HashMap<String, Room>();
        // this.aItem = new HashMap<String, Items>();
        this.aImageName = pImage;
        this.aItemList = new ItemList();
    }

    /**
     * accesseur
     * 
     * @return aDescription
     */
    public String getDescription() {
        return this.aDescription;
    }// getDescription()

    /**
     * retourne la description longue de la room
     * 
     * @return
     */
    public String getLongDescription() {
        return "You are in " + getDescription() + ".\n" + getExitString() + "\n" + "Items in the Room : "
                + this.aItemList.getItemString();

    }

    /**
     * sorties d'une pièce
     * 
     * @param pDirection
     * @param pNeighbor
     */
    public void setExits(final String pDirection, Room pNeighbor) {
        Exits.put(pDirection, pNeighbor);
    }// setExits()

    private String getExitString() {
        StringBuilder returnString = new StringBuilder("Exits:");
        for (String vS : this.Exits.keySet())
            returnString.append(" " + vS);
        return returnString.toString();
    }// getExitString()

    /**
     * vérication si la room a une sortie
     * 
     * @param pRoom
     * @return
     */
    public boolean isExit(final Room pRoom) {
        return this.Exits.containsValue(pRoom);
    }// isExit()

    /**
     * retourne le nom de l'image
     * 
     * @return aImageName
     */
    public String getImageName() {
        return this.aImageName;
    }

    public Room getExits(final String pDescription) {
        return this.Exits.get(pDescription);
    }

    /**
     * ajoute un item à la room
     * 
     * @param pDescription clef de la HashMap
     * @param pItem        item à ajouter
     */
    public void addItem(final String pDescription, final Items pItem) { // ajouter un item dans une room et ensuite dans
                                                                        // la HashMap
        this.aItemList.putItem(pDescription, pItem);
    }

    public void removeItem(final String pItem, final Items pItemToRemov) { // enlever l'item de la room et de la HashMap
        this.aItemList.removeItem(pItem, pItemToRemov);
    }

    public Items getItems(final String pItem) {
        return this.aItemList.getCurrentItem(pItem);
    }

}
// Room
