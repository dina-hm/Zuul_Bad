public class Items {
    private String aName;
    private int aWeight;
    private String aDescription;

    /**
     * constructeur
     * 
     * @param pName
     * @param pDescription
     * @param pWeight
     */
    public Items(final String pName, final String pDescription, final int pWeight) {
        this.aName = pName;
        this.aDescription = pDescription;
        this.aWeight = pWeight;
    }// Items()

    /**
     * accède au nom de l'item
     * 
     * @return aName
     */
    public String getItemName() {
        return this.aName;
    }// getItemName()

    /**
     * accède à la description de l'item
     * 
     * @return aDescription
     */
    public String getItemDescription() {
        return this.aDescription;
    }// getItemDescription()

    /**
     * accède au poids de l'item
     * 
     * @return aWeight
     */
    public int getItemWeight() {
        return this.aWeight;
    }// getItemWeight()

}
