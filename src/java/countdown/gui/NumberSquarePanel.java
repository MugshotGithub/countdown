package countdown.gui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class NumberSquarePanel extends JPanel {
	private int number= 0;
	public NumberSquarePanel(int height, int width) {
		super(new GridBagLayout());
		this.setPreferredSize(new Dimension(width, height));
		EventQueue.invokeLater(this::setBorder);
	}

	public void setBorder() {
		this.setBorder(new LineBorder(Color.BLACK,2));
		this.setBackground(Color.WHITE);
		this.repaint();
	}


	public void setNumber(int newNumber){
		if (number == 0){
			number = newNumber;
			EventQueue.invokeLater(this::displayNumber);
		}
		else{
			throw new RuntimeException("Trying to set a number that is already set");
		}
	}

	private void displayNumber(){
		JLabel numberLabel = new JLabel();
		numberLabel.setText(String.valueOf(this.number));
		numberLabel.setFont(new Font("Ariel", Font.BOLD, 36));
		this.add(numberLabel);
		this.repaint();
	}
	
}
