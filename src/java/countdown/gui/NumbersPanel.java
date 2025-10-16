package countdown.gui;
import countdown.Countdown;
import countdown.numbers.PartialSolution;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class NumbersPanel extends JPanel{
	private final Countdown game;
	private final JPanel buttonPanel;

	private final List<Integer> bigNumbers;
	private final List<Integer> smallNumbers;
	private final NumberSquarePanel targetNumber;

	private final NumberSquarePanel[] numbers = {null,null,null,null,null,null};
	private int currentNumberIndex = 0;

	public NumbersPanel(Countdown game){
		super(new BorderLayout());

		// Have to add parent panel so the square doesn't get stretched to be the width of the frame
		JPanel targetNumberPanel = new JPanel();
		this.targetNumber = new NumberSquarePanel(100,150);
		targetNumberPanel.add(targetNumber);
		this.add(targetNumberPanel, BorderLayout.NORTH);

		this.game = game;
		JPanel numbersDisplay = new JPanel();
		this.add(numbersDisplay, BorderLayout.CENTER);
		for (int i = 0; i < 6; i++){
			this.numbers[i] = new NumberSquarePanel(100,80);
			numbersDisplay.add(this.numbers[i]);
		}

		Integer[] bigNumbersArr = {25,50,75,100};
		this.bigNumbers = new ArrayList<>(Arrays.asList(bigNumbersArr));
		Integer[] smallNumbersArr = {1,1,2,2,3,3,4,4,5,5,6,6,7,7,8,8,9,9,10,10};
		this.smallNumbers = new ArrayList<>(Arrays.asList(smallNumbersArr));

		this.buttonPanel = new JPanel();
		JButton addSmallButton = new JButton("Add Small");
		addSmallButton.addActionListener(e -> EventQueue.invokeLater(this::addSmall));
		this.buttonPanel.add(addSmallButton);


		JButton addBigButton = new JButton("Add Big");
		addBigButton.addActionListener(e -> EventQueue.invokeLater(this::addBig));
		this.buttonPanel.add(addBigButton);
		this.add(this.buttonPanel, BorderLayout.SOUTH);
	}

	private void addBig(){
		if (this.bigNumbers.isEmpty() && this.currentNumberIndex >= 6){
			throw new RuntimeException("Malformed addBig");
		}

		int rand = new Random().nextInt(this.bigNumbers.size());
		//weird hacky typecast because java is angry at me
		this.numbers[this.currentNumberIndex].setNumber(this.bigNumbers.get(rand));
		this.bigNumbers.remove(rand);
		this.currentNumberIndex++;

		// We are finished number selection
		if (this.currentNumberIndex >= 6){
			finishNumberSelection();
		}
		// Remove the bigs button if we've selected all the bigs
		else if (this.bigNumbers.isEmpty()) {
			this.buttonPanel.remove(1);
		}
		EventQueue.invokeLater(game::repaint);
	}

	private void addSmall(){
		if (this.currentNumberIndex >= 6){
			throw new RuntimeException("Malformed addSmall");
		}

		int rand = new Random().nextInt(this.smallNumbers.size());
		//weird hacky typecast because java is angry at me
		this.numbers[this.currentNumberIndex].setNumber(this.smallNumbers.get(rand));
		this.smallNumbers.remove(rand);
		this.currentNumberIndex++;
		EventQueue.invokeLater(game::repaint);

		// We are finished number selection
		if (this.currentNumberIndex >= 6){
			finishNumberSelection();
		}
	}

	private void finishNumberSelection(){
		this.remove(2);
		int target = new Random().nextInt(1,999);
		this.targetNumber.setNumber(target);

		JProgressBar progressBar = new JProgressBar();
		progressBar.setValue(100);
		this.add(progressBar,BorderLayout.SOUTH);

		// Triggers the change of the progres bar
		Timer timer = new Timer(300, e -> {
			int value = progressBar.getValue() - 1;
			progressBar.setValue(value);
			//EventQueue.invokeLater(game::repaint);
		});

		// Stops the progress bar and moves on when it hits the end
		progressBar.addChangeListener(e -> {
			if (progressBar.getValue() == 0) {
				timer.stop();
			}
		});

		timer.start();
	}


}
