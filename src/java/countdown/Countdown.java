package countdown;

import countdown.gui.NumbersPanel;

import javax.swing.*;
import java.awt.*;

public class Countdown {
	private JFrame window;
	private JPanel currentMainWindow = null;


	/**
	 * Mainly just a wrapper around event queue
	 * need to use event queue because swing is silly and can have race conditions if you do countdown.gui things outside the countdown.gui thread
	 */
	public Countdown(){
		EventQueue.invokeLater(this::setupWindow);
	}

	/**
	 * Handles the logic for switching between games and the main menu
	 * Should be called from the EventQueue
	 * @param newPanel The JPanel that should be the central focus
	 */
	private void changeMainWindow(JPanel newPanel){
		if (this.currentMainWindow != null){
			this.window.remove(this.currentMainWindow);
		}
		this.currentMainWindow = newPanel;
		this.window.add(newPanel, BorderLayout.CENTER);
		this.window.pack();
		this.window.setVisible(true);
	}

	/**
	 * Sets up and creates the main window for the game to be played in.
	 * Should be called from the EventQueue
	 */
	private void setupWindow(){
		this.window = new JFrame("countdown.Countdown");
		this.window.setSize(300,300);
		this.window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.window.setLayout(new BorderLayout());
	}

	/**
	 * same as constructor, just a wrapper around the silly little event queue thing
	 */
	public void startNumbers(){
		EventQueue.invokeLater(this::startNumbersGUI);
	}

	/**
	 * Helper method that can be run on the swing thread
	 */
	private void startNumbersGUI(){
		this.changeMainWindow(new NumbersPanel(this));
	}

	/**
	 * Method to update the window when its not doing it for some reason
	 */
	public void repaint(){
		this.window.pack();
		this.window.repaint();
		this.window.revalidate();
	}
}
