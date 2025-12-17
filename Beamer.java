public class Beamer extends Items {
    private Room aChargedRoom;

    /**
     * constructeur
     * 
     * @param pName
     * @param pDescription
     * @param pWeight
     */
    public Beamer(final String pName, final String pDescription, final int pWeight) {
        super(pName, pDescription, pWeight);
        this.aChargedRoom = null;
    }// Beamer()

    public Room getChargedRoom() {
        return this.aChargedRoom;
    }// getChargedRoom()

    public void setChargedRoom(final Room pRoom) {
        this.aChargedRoom = pRoom;
    }// setChargedRoom()

    public boolean isCharged() {
        return this.aChargedRoom != null;
    }// isCharged()
}// Beamer
