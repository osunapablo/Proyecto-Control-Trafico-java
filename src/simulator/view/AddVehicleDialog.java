package simulator.view;

import java.awt.Dimension;
import java.awt.Frame;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

public class AddVehicleDialog extends JDialog {

	private static final long serialVersionUID = 1L;
	
	private int _status;
	private JComboBox<Object> _co2Combo;
	private JSpinner _ticksSpinner;
	private JSpinner _maxVSpinner;
	private JTextField _identText;
	private JTextField _itineraryText;
	
	public AddVehicleDialog() {
		super((Frame) null, true);
		initGUI();
	}
	
	private void initGUI() {
		
		this._status = 0;

		setTitle("Add a new vehicle");

		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		setContentPane(mainPanel);

		JLabel helpMsg = new JLabel(
				"<html>Fill in the vehicle's information, and click the <b>Add</b> button.");
		helpMsg.setAlignmentX(CENTER_ALIGNMENT);

		mainPanel.add(helpMsg);

		mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
		
		JPanel ticksPanel = new JPanel();
		ticksPanel.setLayout(new BoxLayout(ticksPanel, BoxLayout.X_AXIS));
		ticksPanel.setAlignmentX(CENTER_ALIGNMENT);
		mainPanel.add(ticksPanel);
		
		mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));
		
		JPanel identPanel = new JPanel();
		identPanel.setLayout(new BoxLayout(identPanel, BoxLayout.X_AXIS));
		identPanel.setAlignmentX(CENTER_ALIGNMENT);
		mainPanel.add(identPanel);
		
		mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));
		
		JPanel itineraryPanel = new JPanel();
		itineraryPanel.setLayout(new BoxLayout(itineraryPanel, BoxLayout.X_AXIS));
		itineraryPanel.setAlignmentX(CENTER_ALIGNMENT);
		mainPanel.add(itineraryPanel);
		
		mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));
		
		JPanel co2Panel = new JPanel();
		co2Panel.setLayout(new BoxLayout(co2Panel, BoxLayout.X_AXIS));
		co2Panel.setAlignmentX(CENTER_ALIGNMENT);
		mainPanel.add(co2Panel);
		
		mainPanel.add(Box.createRigidArea(new Dimension(0, 5)));
		
		JPanel maxSPanel = new JPanel();
		maxSPanel.setLayout(new BoxLayout(maxSPanel, BoxLayout.X_AXIS));
		maxSPanel.setAlignmentX(CENTER_ALIGNMENT);
		mainPanel.add(maxSPanel);
		
		mainPanel.add(Box.createRigidArea(new Dimension(0, 25)));

		JPanel buttonsPanel = new JPanel();
		buttonsPanel.setAlignmentX(CENTER_ALIGNMENT);
		mainPanel.add(buttonsPanel);

		//Ahora comienza la impementación de cada panel
		
		//TickPanel
		JLabel tick = new JLabel("Ticks from now:");
		ticksPanel.add(tick);
		
		ticksPanel.add(Box.createHorizontalGlue());

		this._ticksSpinner = new JSpinner(new SpinnerNumberModel(10, 1, 100, 1));
		this._ticksSpinner.setMaximumSize(new Dimension(120, 20));
		this._ticksSpinner.setMinimumSize(new Dimension(120, 20));
		this._ticksSpinner.setPreferredSize(new Dimension(120, 20));
		ticksPanel.add(this._ticksSpinner);
		
		//IdentPanel
		JLabel ident= new JLabel("Identifier:");
		identPanel.add(ident);
		
		identPanel.add(Box.createHorizontalGlue());
		
		this._identText = new JTextField();
		this._identText.setMaximumSize(new Dimension(120, 20));
		this._identText.setMinimumSize(new Dimension(120, 20));
		this._identText.setPreferredSize(new Dimension(120, 20));
		identPanel.add(this._identText);
		
		//IdentPanel
		JLabel itinarary= new JLabel("Itinerary:");
		itineraryPanel.add(itinarary);
			
		itineraryPanel.add(Box.createHorizontalGlue());
		
		this._itineraryText = new JTextField();
		this._itineraryText.setMaximumSize(new Dimension(120, 20));
		this._itineraryText.setMinimumSize(new Dimension(120, 20));
		this._itineraryText.setPreferredSize(new Dimension(120, 20));
		itineraryPanel.add(this._itineraryText);
		
		//co2Panel
		JLabel co2= new JLabel("CO2 Class:");
		co2Panel.add(co2);
			
		co2Panel.add(Box.createHorizontalGlue());
				
		this._co2Combo = new JComboBox<>();
		for (int i = 1; i <= 10; i++) {
		    this._co2Combo.addItem(i); // Añade Integer, no Strings
		}

		this._co2Combo.setMaximumSize(new Dimension(120, 20));
		this._co2Combo.setMinimumSize(new Dimension(120, 20));
		this._co2Combo.setPreferredSize(new Dimension(120, 20));

		co2Panel.add(this._co2Combo);
		
		//TickPanel
		JLabel maxS = new JLabel("Maximum Speed:");
		maxSPanel.add(maxS);
				
		maxSPanel.add(Box.createHorizontalGlue());

		this._maxVSpinner = new JSpinner(new SpinnerNumberModel(70, 1, 120, 1));
		this._maxVSpinner.setMaximumSize(new Dimension(120, 20));
		this._maxVSpinner.setMinimumSize(new Dimension(120, 20));
		this._maxVSpinner.setPreferredSize(new Dimension(120, 20));
		maxSPanel.add(this._maxVSpinner);

		//El Panel de Botones
		JButton cancelButton = new JButton("Cancel");
		cancelButton.addActionListener((e) -> {
			this._status = 0;
			setVisible(false);
		});
		buttonsPanel.add(cancelButton);

		buttonsPanel.add(Box.createRigidArea(new Dimension(10, 0)));
		
		JButton okButton = new JButton("OK");
		okButton.addActionListener((e) -> {
			this._status = 1;
			AddVehicleDialog.this.setVisible(false);
		});
		buttonsPanel.add(okButton);

		setPreferredSize(new Dimension(350, 300));
		pack();
		setResizable(false);
		setVisible(false);
	}
	
	public int open(MainWindow mainWind) {
		this._status = 0;
		
		this.setLocationRelativeTo(mainWind);
		setVisible(true);
		return _status;
	}
	
	String getItinerary() throws NullPointerException{
		return this._itineraryText.getText();
	}

	String getIdentifier() throws NullPointerException{
		return this._identText.getText();
	}
	
	int getSelectedco2() {
		return (Integer) this._co2Combo.getSelectedItem();
	}

	int getSelectedTick() {
		return (Integer) this._ticksSpinner.getValue();
	}
	
	int getSelectedmaxS() {
		return (Integer) this._maxVSpinner.getValue();
	}
}
