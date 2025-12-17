import java.util.HashMap;
import java.util.Set;

public class ItemList {
    private HashMap<String, Items> aItemList;

    /**
     * constructeur
     */
    public ItemList() {
        this.aItemList = new HashMap<String, Items>();
    }// ItemList()

    /**
     * ajoute un item à la liste
     * 
     * @return vReturnString
     */
    public String getItemString() {
        // String vReturnString = "Items in the room: ";
        String vReturnString = " ";
        Set<String> vKeys = aItemList.keySet();
        for (String vKey : vKeys) {
            vReturnString += aItemList.get(vKey).getItemName() + ": " + aItemList.get(vKey).getItemDescription()
                    + "\n ";

            if (vReturnString.equals(" ")) {
                vReturnString = "There are no items in this room.";
            }
        }
        return vReturnString;
    }// getItemString()

    public void putItem(final String pKey, final Items pItem) { // ajouter un item dans la HashMap
        this.aItemList.put(pKey, pItem);
    }// putItem()

    public Items getCurrentItem(final String pKey) {
        return this.aItemList.get(pKey);
    }// getCurrentItem()

    public void removeItem(final String pKey, final Items pItemToRemov) {
        this.aItemList.remove(pKey, pItemToRemov);
    }// removeItem()

    public boolean containsItem(final String pKey) {
        return this.aItemList.containsKey(pKey);
    }// containsItem()

}
