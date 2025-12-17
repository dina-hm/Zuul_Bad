/**
 * Classe Game - le moteur du jeu d'aventure Zuul.
 * 
 * @author Hamadeh Dina
 */
public class Game {
    private UserInterface aGui;
    private GameEngine aEngine;

    /**
     * Create the game and initialise its internal map.
     */
    public Game() {
        this.aEngine = new GameEngine();
        this.aGui = new UserInterface(this.aEngine);
        this.aEngine.setGui(this.aGui);
    }// Game()

}// Game
