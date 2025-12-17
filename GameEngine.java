import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class GameEngine {
    private Parser aParser;
    // private HashMap<String, Room> aRooms;
    private UserInterface aGui;
    private Player aPlayer;
    private Room aRoomDebut;
    // private int aWeight;

    /**
     * constructeur
     */
    public GameEngine() {
        this.aParser = new Parser(); // création du parser
        this.createRooms(); // pièce actuelle = entrée
        // this.aPreviousRoom = new Stack<Room>();
    }

    /**
     * Crée l'interface utilisateur et lance le jeu
     * 
     * @param pUserInterface
     */
    public void setGui(final UserInterface pUserInterface) {
        this.aGui = pUserInterface;
        this.printWelcome();
    }

    /**
     * Affiche un message de bienvenue au début du jeu
     */
    private void printWelcome() {
        this.aGui.print("\n");
        this.aGui.println("Welcome to the World of Zuul!");
        this.aGui.println("World of Zuul is a new, incredibly boring adventure game.");
        this.aGui.println("\n");
        this.aGui.println(
                "After you got together with your girlfriend, ");
        this.aGui.print("you found out that she is actually the daughter of the guru of the village cult.");
        this.aGui.print("\n Out of love for her, you have decided to join the cult,");
        this.aGui.println("\n but you feel that something is wrong with this cult.");
        this.aGui.println(
                "Your goal is to find all the information and evidence of the cult and to flee as soon as possible.");
        this.aGui.println("Otherwise, who knows, maybe you will be the next chosen one.");
        this.aGui.println("\n Type 'help' if you need help.");
        this.aGui.println("You have " + this.aPlayer.getMaxMove() + " moves before you get caught.");
        printLocationInfo();
    }// printWelcome()

    /**
     * Affiche les informations de la pièce actuelle
     */
    private void printLocationInfo() {
        this.aGui.println(this.aPlayer.getCurrentRoom().getLongDescription());
        if (this.aPlayer.getCurrentRoom().getImageName() != null) {
            this.aGui.showImage(this.aPlayer.getCurrentRoom().getImageName());
        }
    }

    /**
     * Affiche les commandes possibles si on a besoin d'aide
     */
    private void printHelp() {
        int MovesLeft = this.aPlayer.getMaxMove() - this.aPlayer.getMoveCount();
        this.aGui.println("Your cammands are: " + this.aParser.showCommandsList());
        this.aGui
                .println("You've made :" + this.aPlayer.getMoveCount() + " moves. You have " + MovesLeft
                        + " moves left.");
        this.aGui.println("Your inventory weight: " + this.aPlayer.getWeight() + "g");
    }// printHelp()

    /**
     * définition de la map du jeu et donc des différentes salles et items
     */
    private void createRooms() {
        // creation des rooms
        // RDC
        Room vHall = new Room("In hall of the residence", "Images/hall.png");
        Room vBureau = new Room("In président\'s office", "Images/bureau.png");
        Room vPieceSecrete = new Room("a room you found in the president's office", "Images/piece_secrete.png");
        Room vPrison = new Room("the futur sacrifice\'s cell, don't get caught ", "Images/prison.png");
        Room vSalleDeCulte = new Room("in the cult room", "Images/salle_de_culte.png");
        Room vSalleDeReunion = new Room("in the meeting Room", "Images/salle_de_reunion.png");

        // sous sol
        Room vCuisine = new Room("in the kitchen", "Images/cuisine.png");
        Room vTorture = new Room("the torture room, do not get caught", "Images/torture.png");

        // premier etage
        Room vCouloir1 = new Room("in the hallway", "Images/couloir1.png");
        Room vCouloir2 = new Room("in the hallway", "Images/couloir2.png");
        Room vRoom1 = new Room("in your girlfriend\'s room", "Images/room1.png");
        Room vRoom2 = new Room("in your room", "Images/room2.png");
        Room vRoom3 = new Room("in the president\'s room", "Images/room3.png");
        // Room vRoom4 = new Room ("in the chosen one\'s room", "Images/room4.jpg");

        // Initialisation des sorties
        // RDC
        vHall.setExits("north", vSalleDeCulte);
        vHall.setExits("west", vSalleDeReunion);
        vHall.setExits("east", vBureau);
        vHall.setExits("up", vCouloir1);

        vBureau.setExits("south", vPieceSecrete);
        vBureau.setExits("west", vHall);
        vBureau.setExits("east", vPrison);

        vSalleDeCulte.setExits("west", vSalleDeReunion);

        vSalleDeReunion.setExits("east", vHall);
        vSalleDeReunion.setExits("down", vCuisine);
        vSalleDeReunion.setExits("north", vSalleDeCulte);

        vPieceSecrete.setExits("south", vBureau);

        vPrison.setExits("west", vBureau);

        // sous sol
        vCuisine.setExits("up", vSalleDeReunion);
        vCuisine.setExits("south", vTorture);

        vTorture.setExits("north", vCuisine);

        // 1er
        vCouloir1.setExits("down", vHall);
        vCouloir1.setExits("north", vCouloir2);
        vCouloir1.setExits("east", vRoom3);
        vCouloir1.setExits("west", vRoom1);
        vCouloir2.setExits("south", vCouloir1);
        vCouloir2.setExits("west", vRoom2);
        vRoom1.setExits("east", vCouloir1);

        vRoom2.setExits("east", vCouloir2);
        vRoom3.setExits("west", vCouloir1);

        // vRoom3.setExits("east", vRoom4);
        // vRoom4.setExits("east", vCouloir1);

        // stockage des items dans les rooms
        Items vDossier = new Items("File", "This file contains the names of the members of the sect since its creation",
                75);
        Items vCle = new Items("Key1", "This key opens the secret room", 100);
        Items vCle2 = new Items("Key2", "This key opens the prison", 100);
        Items vCle3 = new Items("Key3", "This key opens the torture room", 100);
        Items vListe = new Items("List", "This list contains the names of the missing people", 50);
        Items vOrdinateur = new Items("Computer", "Your girlfriend\'s computer contains photos of mising persons ",
                2050);
        Items vTelephone = new Items("Phone", "The president\'s phone does not contain anything suspicious ", 1050);
        Items vCouteau = new Items("Knife", "This knife is used to kill the chosen one", 100);
        Items vPhotos = new Items("Photos",
                "You found photos of the last sacrifice in the sacrificial room, they looked like he was on the verge of death",
                25);
        Items vBracelet = new Items("Bracelet", "It seems like it belonged to the last chosen one...", 150);
        Items vDocuments = new Items("Documents",
                "These documents shows all the procedure to corrupte the members and the futur sacrifice", 75);
        Items vCookie = new Items("cookie",
                "This cookie is magical, it will help you to lift much more than before", 0);
        Items vLunettes = new Items("Glasses", "These glasses will help you to see better", 20);
        Items vBeamer = new Beamer("Beamer", "This beamer will help you to teleport", 1500);

        vHall.addItem("Glasses", vLunettes);
        vBureau.addItem("File", vDossier);
        vBureau.addItem("Key1", vCle);
        vSalleDeReunion.addItem("List", vListe);
        vRoom1.addItem("Computer", vOrdinateur);
        vRoom3.addItem("Phone", vTelephone);
        vRoom3.addItem("Key2", vCle2);
        vTorture.addItem("Photos", vPhotos);
        vSalleDeCulte.addItem("Key3", vCle3);
        vCuisine.addItem("Knife", vCouteau);
        vCuisine.addItem("cookie", vCookie);
        vPrison.addItem("Bracelet", vBracelet);
        vPieceSecrete.addItem("Documents", vDocuments);
        vPieceSecrete.addItem("Beamer", vBeamer);

        // set current room
        this.aPlayer = new Player("Dina", vHall, 3000); // initialisation du joueur
        this.aRoomDebut = vHall;
        // this.aWeight = 0;

    }// creatRooms ()

    /**
     * Aller dans une piece
     * 
     * @param pCommand
     */
    private void goRoom(final Command pCommand) {
        String vDirection = pCommand.getSecondWord();
        if (!pCommand.hasSecondWord()) {
            this.aGui.println("Go where?");
            return;
        } else if (this.aPlayer.getCurrentRoom().getExits(vDirection) == null) {
            this.aGui.println("There is no door!");

        } else {
            this.aPlayer.goRoom(vDirection); // modification de la pièce précédente
            this.aPlayer.incrementerMoveCount();
            printLocationInfo();
        }

    }// goRoom()

    /**
     * @param pCommand
     * 
     */
    public void interpretCommand(final String pCommand) {
        this.aGui.println(">" + pCommand);
        Command vCommand = this.aParser.getCommand(pCommand);

        // boolean vWantToQuit = false;
        if (vCommand.isUnknown()) {
            this.aGui.println("I don't know what you mean...");
            return;
        } else {
            String vCommandWord = vCommand.getCommandWord();
            if (vCommandWord.equals("quit")) {
                if (vCommand.hasSecondWord()) {
                    this.aGui.println("Quit what?");
                    return;
                } else {
                    this.endGame();
                }
            } else if (vCommandWord.equals("help")) {
                this.printHelp();
            } else if (vCommandWord.equals("go")) {
                this.goRoom(vCommand);
            } else if (vCommandWord.equals("look")) {
                this.look(vCommand);
            } else if (vCommandWord.equals("eat")) {
                this.eat(vCommand);
            } else if (vCommandWord.equals("back")) {
                this.back(vCommand);
            } else if (vCommandWord.equals("test")) {
                this.test(vCommand);
            } else if (vCommandWord.equals("take")) {
                this.take(vCommand);
            } else if (vCommandWord.equals("drop")) {
                this.drop(vCommand);
            } else if (vCommandWord.equals("inventory")) {
                this.inventory(vCommand);
            } else if (vCommandWord.equals("charge")) {
                this.charge(vCommand);
            } else if (vCommandWord.equals("fire")) {
                this.fire(vCommand);
            } else if (vCommandWord.equals("win")) {
                this.win();
            }
        }
        this.moveLeft();
    }// processCommand()

    /**
     * Permet de regarder autour de soi
     * 
     * @param pCommand
     */
    private void look(final Command pCommand) {
        if (!pCommand.hasSecondWord()) {
            this.aGui.println(this.aPlayer.getCurrentRoom().getDescription()); // affiche la description de la pièce si
                                                                               // il n'y a pas de second mot
            return;
        }
        String vItem = pCommand.getSecondWord();
        Items vItemToLook = this.aPlayer.getCurrentRoom().getItems(vItem);
        if (vItemToLook == null) {
            this.aGui.println("There is no " + vItem + " to look at in this room!"); // affiche un message si l'item
                                                                                     // n'est pas dans la pièce
            return;
        } else {
            this.aGui
                    .println(vItemToLook.getItemDescription() + ". \n It weight " + vItemToLook.getItemWeight() + "g."); // affiche
            // la
            // description
            // de
            // l'item
            // et le
            // poids
        }

    }// look()

    /**
     * Permet de manger
     * 
     * @param pCommand
     */
    private void eat(final Command pCommand) {
        if (!pCommand.hasSecondWord()) {
            this.aGui.println("Eat what?");
            return;
        }
        String vItem = pCommand.getSecondWord();
        Items vItemToEat = this.aPlayer.getCurrentRoom().getItems(vItem);
        if (vItemToEat == null) {
            this.aGui.println("There is no " + vItem + " to eat in this room!");
            return;
        } else if (vItem.equals("cookie")) {
            this.aGui.println("You ate the " + vItem + "!");
            this.aPlayer.getCurrentRoom().removeItem(vItem, vItemToEat);
            double vWeightMax = this.aPlayer.getWeightMax() * 2;
            this.aGui.println("You are now stronger!");
            this.aGui.println("Your weight max is now " + vWeightMax + "g.");
            this.aPlayer.incrementerMoveCount();
        } else {
            this.aGui.println("You can't eat this!");
        }
    }// eat()

    /**
     * Permet d'aller dans la pièce précédente
     * 
     * @param pCommand
     */
    private void back(final Command pCommand) {
        if (pCommand.hasSecondWord()) {
            this.aGui.println("Back where?");
            return;
        }
        // Room vNextRoom = this.aPreviousRoom;
        if (this.aPlayer.getPreviousRooms().isEmpty()) {
            this.aGui.println("There is no previous room!");
            return;
        } else if (this.aPlayer.trapdoor()) { // si il n'y a pas de trapdoor alors la commande back fontionne
                                              // normalement
            this.aPlayer.back();
            this.aPlayer.incrementerMoveCount();
            this.printLocationInfo();
        } else if (!this.aPlayer.trapdoor()) { // la commande back ne fonctionne pas si il y a une trapdoor
            this.aGui.println("You can't go back! You've been trapped!");
        }

    }// back()

    /**
     * Permet de tester un fichier
     * 
     * @param pCommandFichier
     */
    private void test(final Command pCommandFichier) {
        if (!pCommandFichier.hasSecondWord()) {
            this.aGui.println("Test what?");
            return;
        }
        String vTest = pCommandFichier.getSecondWord();
        try {
            Scanner vScan = new Scanner(new File("" + vTest + ".txt"));
            this.aGui.println("Testing " + vTest + "...");
            while (vScan.hasNextLine()) {
                interpretCommand(vTest);
            }
        } catch (final FileNotFoundException pE) {
            this.aGui.println("File not found");
        }
    }

    /**
     * geter, récupère la pièce en fonction de la description
     * 
     * @param pDescription
     * @return Room ou null si la pièce n'existe pas
     */
    public Room getRoom(final String pDescription) {
        return this.aPlayer.getCurrentRoom().getExits(pDescription);
    }

    /**
     * Permet de prendre un item
     * 
     * @param pCommand
     */
    private void take(final Command pCommand) {

        if (!pCommand.hasSecondWord()) {
            this.aGui.println("Take what?");
            return;
        }
        String vItem = pCommand.getSecondWord();
        Items vItemToTake = this.aPlayer.getCurrentRoom().getItems(vItem);

        if (vItemToTake == null) {
            this.aGui.println("There is no item with this name in this room");
            return;
        } else {
            if (this.aPlayer.isOverWeight(vItemToTake.getItemWeight()) == false) {
                this.aPlayer.takeItem(vItem, vItemToTake);
                this.aPlayer.getCurrentRoom().removeItem(vItem, vItemToTake);
                this.aGui.println("You took " + vItemToTake.getItemDescription());
                this.aPlayer.incrementerMoveCount();
                printLocationInfo();
            } else if (this.aPlayer.isOverWeight(vItemToTake.getItemWeight()) == true) {
                this.aGui.println("You are over weight, you can't take this item");
            }

        }
    }// take()

    /**
     * Permet de déposer un item
     * 
     * @param pCommand
     */
    private void drop(final Command pCommand) {
        if (!pCommand.hasSecondWord()) {
            this.aGui.println("Drop what?");
            return;
        }
        String vItem = pCommand.getSecondWord();
        Items vItemToDrop = this.aPlayer.getItem(vItem);

        if (vItemToDrop == null) {
            this.aGui.println("You don't have any item with this name to drop");
            return;
        }
        this.aPlayer.dropItem(vItemToDrop);
        this.aPlayer.getCurrentRoom().addItem(vItem, vItemToDrop);
        this.aGui.println("You dropped " + vItemToDrop.getItemDescription());
        this.aPlayer.incrementerMoveCount();
        printLocationInfo();

    }// drop()

    /**
     * Permet de regarder dans l'inventaire
     * 
     * @param pCommand
     */
    private void inventory(final Command pCommand) {
        if (pCommand.hasSecondWord()) {
            this.aGui.println("You only have one inventory");
            return;
        }
        double vInventoryWeight = this.aPlayer.getWeight();
        this.aGui.println("You have : ");
        this.aGui.println(this.aPlayer.getInventory().getItemString());
        this.aGui.println("Your inventory weighs " + vInventoryWeight + "g");
    }// inventory()

    private void moveLeft() {
        if (this.aPlayer.getMoveCount() > this.aPlayer.getMaxMove()) {
            // message si on a perdu en dépassant le nombre de mouvement max
            this.aGui.println("You can't move anymore");
            this.aGui.println("You've been caught by the members of the sect, you are now the new sacrifice.");
            this.aGui.println("You chould have been more careful.");
            this.aGui.println("You've lost.");
            this.endGame();
        }
    }

    /**
     * Permet de charger le beamer
     * 
     * @param pCommand
     */
    private void charge(final Command pCommand) {
        if (!pCommand.hasSecondWord()) {
            this.aGui.println("Charge what?");
            return;
        }
        String vItem = pCommand.getSecondWord();
        Items vItemToCharge = this.aPlayer.getItem(vItem);
        if (!vItem.equals("Beamer")) {
            this.aGui.println("You can't charge this item");
            return;
        }
        Beamer vBeam = (Beamer) vItemToCharge;
        if (vBeam == null) {
            this.aGui.println("You don't have this item");
            return;
        }
        /*
         * if (vBeam.isCharged()) {
         * this.aGui.println("This item is already charged");
         * return;
         * }
         */
        this.aPlayer.charge(vBeam);
        this.aGui.println("You charged the beamer");
    }// charge()

    /**
     * Permet de tirer avec le beamer
     * 
     * @param pCommand
     */
    private void fire(final Command pCommand) {
        if (!pCommand.hasSecondWord()) {
            this.aGui.println("Fire what?");
            return;
        }
        String vItem = pCommand.getSecondWord();
        Items vItemToFire = this.aPlayer.getItem(vItem);
        if (!vItem.equals("Beamer")) {
            this.aGui.println("You can't fire this item");
            return;
        }
        Beamer vBeam = (Beamer) vItemToFire;
        if (vBeam == null) {
            this.aGui.println("You don't have this item");
            return;
        }
        if (!vBeam.isCharged()) {
            this.aGui.println("This item is not charged");
            return;
        }
        this.aPlayer.fire(vBeam);
        this.aGui.println("You fired the beamer");
        printLocationInfo();
    }// fire()

    public void win() {
        Room vRoom = this.aPlayer.getCurrentRoom();

        if (vRoom == this.aRoomDebut) {
            if (this.aPlayer.getInventory().containsItem("File")
                    && this.aPlayer.getInventory().containsItem("Documents")
                    && this.aPlayer.getInventory().containsItem("Bracelet")
                    && this.aPlayer.getInventory().containsItem("List")
                    && this.aPlayer.getInventory().containsItem("Knife")
                    && this.aPlayer.getInventory().containsItem("Photos")
                    && this.aPlayer.getInventory().containsItem("Computer")) {
                this.aGui.showImage("Images/fin.png");
                this.aGui.println("You've managed to escape from the cult with all the proofs.");
                this.aGui.println(
                        "Thanks to you, there are no more disappearances and the families of the victims have been able to mourn in peace.");
                this.aGui.println("The president of the sect has been arrested and the sect has been dissolved.");
                this.aGui.println("Unfortunately your girlfriend was also arrested for complicity.");
                this.aGui.println(
                        "The former sacrifices were all your ex-girlfriend's old lover, but they were not as lucky as you and could not escape in time. ");
                this.endGame();
            } else {
                this.aGui.println(
                        "You can't escape yet, you don't have all the proves. Hurry up, you don't have much time.");
            }
        } else {
            this.aGui.println("You can't go out here.");
        }
    }

    private void endGame() {
        aGui.println("Thank you for playing.  Good bye.");
        aGui.enable(false);
    }// endGame()
}