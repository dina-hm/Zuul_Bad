import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JScrollPane;
import javax.swing.JPanel;
import javax.swing.ImageIcon;

import java.awt.BorderLayout;
import java.awt.Dimension;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import java.net.URL;
import javax.swing.JButton;
import java.awt.GridLayout;

/**
 * THis class implements a simple graphical user interface with a text entry
 * area, a text output area and an optional image.
 * 
 * @author Michael Kolling
 * @version 2008.03.30 + 2013.09.15 + 2023.05.10
 */
public class UserInterface implements ActionListener {
    private GameEngine aEngine;
    private JFrame aMyFrame;
    private JTextField aEntryField;
    private JTextArea aLog;
    private JLabel aImage;

    private JButton aButtonNorth;
    private JButton aButtonSouth;
    private JButton aButtonEast;
    private JButton aButtonWest;
    private JButton aButtonUp;
    private JButton aButtonDown;
    private JButton aButtonHelp;
    private JButton aButtonQuit;
    private JButton aButtonBack;
    private JPanel aPanelEast;

    /**
     * Construct a UserInterface. As a parameter, a Game Engine
     * (an object processing and executing the game commands) is
     * needed.
     * 
     * @param pGameEngine The GameEngine object implementing the game logic.
     */
    public UserInterface(final GameEngine pGameEngine) {
        this.aEngine = pGameEngine;
        this.createGUI();
    } // UserInterface(.)

    /**
     * Print out some text into the text area.
     * 
     * @param pText the text to print
     */
    public void print(final String pText) {
        this.aLog.append(pText);
        this.aLog.setCaretPosition(this.aLog.getDocument().getLength());
    } // print(.)

    /**
     * Print out some text into the text area, followed by a line break.
     * 
     * @param pText the text to print
     */
    public void println(final String pText) {
        this.print(pText + "\n");
    } // println(.)

    /**
     * Show an image file in the interface.
     * 
     * @param pImageName the name of the image file to be shown
     */
    public void showImage(final String pImageName) {
        String vImagePath = "" + pImageName; // to change the directory
        URL vImageURL = this.getClass().getClassLoader().getResource(vImagePath);
        if (vImageURL == null)
            System.out.println("Image not found : " + vImagePath);
        else {
            ImageIcon vIcon = new ImageIcon(vImageURL);
            this.aImage.setIcon(vIcon);
            this.aMyFrame.pack();
        }
    } // showImage(.)

    /**
     * Set up graphical user interface.
     */
    private void createGUI() {
        this.aMyFrame = new JFrame("that time I had to escape a sect"); // change the title !
        this.aEntryField = new JTextField(34);

        this.aLog = new JTextArea();
        this.aLog.setEditable(false);
        JScrollPane vListScroller = new JScrollPane(this.aLog);
        vListScroller.setPreferredSize(new Dimension(200, 200));
        vListScroller.setMinimumSize(new Dimension(100, 100));

        this.aImage = new JLabel();
        JPanel vPanel = new JPanel();

        vPanel.setLayout(new BorderLayout()); // ==> only five places
        vPanel.add(this.aImage, BorderLayout.NORTH);
        vPanel.add(vListScroller, BorderLayout.CENTER);
        vPanel.add(this.aEntryField, BorderLayout.SOUTH);

        // creation of the buttons
        this.aButtonNorth = new JButton("go north");
        this.aButtonSouth = new JButton("go south");
        this.aButtonEast = new JButton("go east");
        this.aButtonWest = new JButton("go west");
        this.aButtonUp = new JButton("go up");
        this.aButtonDown = new JButton("go down");
        this.aButtonHelp = new JButton("help");
        this.aButtonQuit = new JButton("quit");
        this.aButtonBack = new JButton("back");

        // panel for the buttons
        this.aPanelEast = new JPanel();
        this.aPanelEast.setLayout(new GridLayout(3, 3));
        this.aPanelEast.add(this.aButtonBack);
        this.aPanelEast.add(this.aButtonNorth);
        this.aPanelEast.add(this.aButtonUp);
        this.aPanelEast.add(this.aButtonWest);
        this.aPanelEast.add(this.aButtonHelp);
        this.aPanelEast.add(this.aButtonEast);
        this.aPanelEast.add(this.aButtonQuit);
        this.aPanelEast.add(this.aButtonSouth);
        this.aPanelEast.add(this.aButtonDown);

        // add some event listeners to some components
        this.aButtonBack.addActionListener(this);
        this.aButtonNorth.addActionListener(this);
        this.aButtonUp.addActionListener(this);
        this.aButtonEast.addActionListener(this);
        this.aButtonHelp.addActionListener(this);
        this.aButtonWest.addActionListener(this);
        this.aButtonQuit.addActionListener(this);
        this.aButtonSouth.addActionListener(this);
        this.aButtonDown.addActionListener(this);

        vPanel.add(this.aPanelEast, BorderLayout.EAST);
        this.aEntryField.addActionListener(this);
        this.aMyFrame.getContentPane().add(vPanel, BorderLayout.CENTER);

        // to end program when window is closed
        this.aMyFrame.addWindowListener(new WindowAdapter() { // anonymous class
            // @Override
            public void windowClosing(final WindowEvent pE) {
                System.exit(0);
            }
        });

        this.aMyFrame.pack();
        this.aMyFrame.setVisible(true);
        this.aEntryField.requestFocus();
    } // createGUI()

    /**
     * Actionlistener interface for entry textfield.
     * 
     * @param pE The ActionEvent.
     */
    // @Override
    public void actionPerformed(final ActionEvent pE) {
        // no need to check the type of action at the moment
        // because there is only one possible action (text input) :

        if (pE.getSource() == aButtonNorth) {
            this.aEngine.interpretCommand("go north");
        } else if (pE.getSource() == aButtonSouth) {
            this.aEngine.interpretCommand("go south");
        } else if (pE.getSource() == aButtonEast) {
            this.aEngine.interpretCommand("go east");
        } else if (pE.getSource() == aButtonWest) {
            this.aEngine.interpretCommand("go west");
        } else if (pE.getSource() == aButtonUp) {
            this.aEngine.interpretCommand("go up");
        } else if (pE.getSource() == aButtonDown) {
            this.aEngine.interpretCommand("go down");
        } else if (pE.getSource() == aButtonHelp) {
            this.aEngine.interpretCommand("help");
        } else if (pE.getSource() == aButtonQuit) {
            this.aEngine.interpretCommand("quit");
        } else if (pE.getSource() == aButtonBack) {
            this.aEngine.interpretCommand("back");
        } else {
            this.processCommand();
        }
    } // actionPerformed(.)

    /**
     * A command has been entered in the entry field.
     * Read the command and do whatever is necessary to process it.
     */
    private void processCommand() {
        String vInput = this.aEntryField.getText();
        this.aEntryField.setText("");

        this.aEngine.interpretCommand(vInput);
    } // processCommand()

    /**
     * Enable or disable input in the entry field.
     * 
     * @param pOnOff True to enable, false to disable.
     */
    public void enable(final boolean pOnOff) {
        this.aEntryField.setEditable(pOnOff); // enable/disable
        if (pOnOff == true) { // enable
            this.aEntryField.getCaret().setBlinkRate(500); // cursor blink
            this.aEntryField.addActionListener(this); // reacts to entry
        } else { // disable
            this.aEntryField.getCaret().setBlinkRate(0); // cursor won't blink
            this.aEntryField.removeActionListener(this); // won't react to entry
        }
    } // enable(.)

}// UserInterface