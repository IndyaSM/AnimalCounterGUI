package animalCounter;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class AnimalCounterGUI extends JFrame {
	
	// Animal objects
	private Alligator alligator;
	private Sheep sheep;
	
	// GUI components
	private JTextField alligatorField;
	private JTextField sheepField;
	private JButton addAlligatorButton;
	private JButton addSheepButton;
	private JButton resetButton;
	
	public AnimalCounterGUI() {
		// Create animal objects
		alligator = new Alligator(sheep);
		sheep = new Sheep();
		
		// Window settings
		setTitle("Animal Counter");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(350, 200);
		setLocationRelativeTo(null);
		
		// ----- NORTH: title label -----
		JLabel titleLabel = new JLabel("Welcome to the Animal Counter", JLabel.CENTER);
				add(titleLabel, BorderLayout.NORTH);
				
				// ----- CENTER: counts -----
				JPanel centerPanel = new JPanel(new GridLayout(2, 2, 5, 5));
		
		JLabel alligatorLabel = new JLabel("Alligators:");
		alligatorField = new JTextField("0");
		alligatorField.setEditable(false);;
		
		JLabel sheepLabel = new JLabel("Sheep:");
		sheepField = new JTextField("0");
		sheepField.setEditable(false);;
		
		centerPanel.add(alligatorLabel);
		centerPanel.add(alligatorField);
		centerPanel.add(sheepLabel);
		centerPanel.add(sheepField);
		
		add(centerPanel, BorderLayout.CENTER);
		
		// ----- SOUTH: buttons -----
		JPanel buttonPanel = new JPanel();
		
		addAlligatorButton = new JButton("Add Alligator");
		addSheepButton = new JButton("Add Sheep");
		resetButton = new JButton("Reset");
		
		buttonPanel.add(addAlligatorButton);
		buttonPanel.add(addSheepButton);
		buttonPanel.add(resetButton);
		
		add(buttonPanel, BorderLayout.SOUTH);
		
		// ----- Button actions -----
		
		// Add Alligator
		addAlligatorButton.addActionListener(e -> {
			alligator.incrementCount();
			alligatorField.setText(String.valueOf(alligator.getCount()));
			
			// STEP 5: if alligators exceed sheep
			if (alligator.getCount() > sheep.getCount()) {
				JOptionPane.showMessageDialog(
					this,
					"Please add more sheep for the hungry alligators"
				);
			}
		});
		
		// Add Sheep
		addSheepButton.addActionListener(e -> {
			sheep.incrementCount();
			sheepField.setText(String.valueOf(sheep.getCount()));
			
			// STEP 5: check again in case counts changed
			if (alligator.getCount() > sheep.getCount()) {
				JOptionPane.showMessageDialog(
						this,
						"Please add more sheep for the hungry alligators"
				);
			}
		});
		
		// Reset counts
		resetButton.addActionListener(e -> {
			alligator.resetCount();
			sheep.resetCount();
			
				alligatorField.setText(String.valueOf(alligator.getCount()));
				sheepField.setText(String.valueOf(sheep.getCount()));
				
				// STEP 5: when alligators are zero
				JOptionPane.showMessageDialog(
						this,
						"No alligators now so the sheep are safe"
				);
		});
		
		setVisible(true);
	}
}