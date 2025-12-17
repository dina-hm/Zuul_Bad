
/**
 * Classe Command - une commande du jeu d'aventure Zuul.
 *
 * @author Hamadeh Dina
 */
public class Command {
    private String aCommandWord;
    private String aSecondWord;

    /**
     * constructeur naturel
     * 
     * @param pFirst, pSecond
     */
    public Command(final String pFirst, final String pSecond) {
        this.aCommandWord = pFirst;
        this.aSecondWord = pSecond;
    }

    /**
     * accesseur aCommandWord
     * 
     * @return aCommandWord
     */
    public String getCommandWord() {
        return this.aCommandWord;
    }

    /**
     * accesseur aSecondWord
     * 
     * @return aSecondWord
     */
    public String getSecondWord() {
        return this.aSecondWord;
    }

    /**
     * savoir si il y a un deuxieme mot
     * 
     * @return false, true
     */
    public boolean hasSecondWord() {
        return this.aSecondWord != null;
    }

    /**
     * savoir si le mot est connu
     * 
     * @return true, false
     */
    public boolean isUnknown() {
        return this.aCommandWord == null;
    }
} // Command
