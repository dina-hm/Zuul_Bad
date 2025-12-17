import java.util.Stack;
//import java.util.HashMap;

public class Player {
    private String pName;
    private Room aCurrentRoom;
    private Stack<Room> aPreviousRooms;
    private ItemList aInventory;
    private double aWeightMax;
    private double aWeight;
    private static final int MAX_MOVE = 30;
    private int aMoveCount;

    /**
     * constructeur
     * 
     * @param pName
     * @param pCurrentRoom
     */
    public Player(final String pName, final Room pCurrentRoom, final double pWeightMax) {
        this.pName = pName;
        this.aCurrentRoom = pCurrentRoom;
        this.aPreviousRooms = new Stack<Room>();
        this.aInventory = new ItemList();
        this.aWeightMax = pWeightMax;
        this.aWeight = 0;
        this.aMoveCount = 0;
    } // Player(.) constructor

    public String getPseudo() {
        return this.pName;
    } // getPseudo()

    public Room getCurrentRoom() {
        return this.aCurrentRoom;
    } // getCurrentRoom()

    public Stack<Room> getPreviousRooms() {
        return this.aPreviousRooms;
    }

    /**
     * Permet de changer de pièce en fonction de la direction choisie
     * 
     * @param pDirection
     */
    public void goRoom(final String pDirection) {
        // appelle getExits() avec la direction pour connaitre la prochaine pièce
        Room vNextRoom = this.aCurrentRoom.getExits(pDirection);
        // Modifie la piece précédente pour la pièce actuelle
        this.aPreviousRooms.push(this.aCurrentRoom);
        // Modifie la pièce actuelle pour la prochaine pièce
        this.aCurrentRoom = vNextRoom;
    } // goRoom()

    /**
     * Permet de revenir à la pièce précédente
     */
    public void back() {
        this.aCurrentRoom = this.aPreviousRooms.pop();
    }// back()

    /**
     * Permet de savoir si on est passé par la trapdoor
     * 
     * @return
     */
    public boolean trapdoor() {
        if (this.aCurrentRoom.isExit(this.aPreviousRooms.peek())) {
            return true;
        } else {
            return false;
        }
    }// trapdoor()

    public Items getItem(final String pItemName) {
        return this.aInventory.getCurrentItem(pItemName);
    }// getItem()

    public ItemList getInventory() {
        return this.aInventory;
    }// getInventory()

    public void takeItem(final String pDescription, final Items pItem) {
        this.aInventory.putItem(pItem.getItemName(), pItem);
        this.aWeight += pItem.getItemWeight();
    }// takeItem()

    public void dropItem(final Items pItemName) {
        this.aInventory.removeItem(pItemName.getItemName(), pItemName);
        this.aWeight -= pItemName.getItemWeight();
    }// drop()

    public double getWeightMax() {
        return this.aWeightMax;
    }// getWeightMax()

    public void setWeightMax(final double pWeightMax) {
        this.aWeightMax = pWeightMax;
    }// setWeightMax()

    public double getWeight() {
        return this.aWeight;
    }// getWeight()

    /**
     * Permet de savoir si le joueur a trop de poid dans son inventaire
     * 
     * @param pWeight
     * @return
     */
    public boolean isOverWeight(final double pWeight) {
        return this.aWeight + pWeight > this.aWeightMax;
    }// isOverWeight()

    public int getMoveCount() {
        return this.aMoveCount;
    }// getMoveCount()

    public int getMaxMove() {
        return (int) MAX_MOVE;
    }// getMaxMove()

    public void incrementerMoveCount() {
        this.aMoveCount++;
    }// incrementerMoveCount()

    /**
     * Permet de charger le beamer
     * 
     * @param pBeamer
     */
    public void charge(final Beamer pBeamer) {
        pBeamer.setChargedRoom(this.aCurrentRoom);
    }// charge()

    /**
     * Permet de tirer le beamer
     * 
     * @param pBeamer
     */
    public void fire(final Beamer pBeamer) {
        this.aPreviousRooms.push(this.aCurrentRoom);
        this.aCurrentRoom = pBeamer.getChargedRoom();
    }// fire()

}
// getPreviousRooms()
