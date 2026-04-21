package simulator.view;


import java.awt.Dimension;
import java.awt.Frame;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

import simulator.model.Vehicle;

class ChangeCO2ClassDialog extends JDialog {

	private static final long serialVersionUID = 1L;

	private int _status;
	private List<String> _vehiclesList;
	private String[] _vehicles;
	private JComboBox<String> _vehicleCombo;
	private JComboBox<Object> _CO2classCombo;
	private JSpinner _ticksSpinner;

	public ChangeCO2ClassDialog() {
		super((Frame) null, true);
		initGUI();
	}

	private void initGUI() {
		
		this._status = 0;

		this.setTitle("Change CO2 Class");

		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		this.setContentPane(mainPanel);

		JLabel helpMsg = new JLabel(
				"<html>Schedule an event to change the CO2 class of a vehicle after a given<br>number of simulation ticks from now.");
		helpMsg.setAlignmentX(CENTER_ALIGNMENT);

		mainPanel.add(helpMsg);

		mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

		JPanel viewsPanel = new JPanel();
		viewsPanel.setLayout(new BoxLayout(viewsPanel, BoxLayout.X_AXIS));
		viewsPanel.setAlignmentX(CENTER_ALIGNMENT);
		mainPanel.add(viewsPanel);

		mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

		JPanel buttonsPanel = new JPanel();
		buttonsPanel.setAlignmentX(CENTER_ALIGNMENT);
		mainPanel.add(buttonsPanel);

		JLabel vehicles = new JLabel("Vehicle:  ");
		viewsPanel.add(vehicles);

		this._vehiclesList = new ArrayList<String>();
		this._vehicleCombo = new JComboBox<String>();
		this._vehicleCombo.setMaximumSize(new Dimension(80, 40));
		this._vehicleCombo.setMinimumSize(new Dimension(80, 40));
		this._vehicleCombo.setPreferredSize(new Dimension(80, 40));

		viewsPanel.add(this._vehicleCombo);

		JLabel CO2class = new JLabel("  CO2 Class:  ");
		viewsPanel.add(CO2class);
		
		this._CO2classCombo = new JComboBox<>();
		for (int i = 1; i <= 10; i++) {
		    this._CO2classCombo.addItem(i); // Añade Integer, no Strings
		}
		this._CO2classCombo.setMaximumSize(new Dimension(80, 40));
		this._CO2classCombo.setMinimumSize(new Dimension(80, 40));
		this._CO2classCombo.setPreferredSize(new Dimension(80, 40));

		viewsPanel.add(this._CO2classCombo);

		JLabel tick = new JLabel("  Ticks:  ");
		viewsPanel.add(tick);

		this._ticksSpinner = new JSpinner(new SpinnerNumberModel(10, 1, 100, 1));
		this._ticksSpinner.setMaximumSize(new Dimension(80, 40));
		this._ticksSpinner.setMinimumSize(new Dimension(80, 40));
		this._ticksSpinner.setPreferredSize(new Dimension(80, 40));

		viewsPanel.add(this._ticksSpinner);

		JButton cancelButton = new JButton("Cancel");
		cancelButton.addActionListener((e) -> {
			this._status = 0;
			setVisible(false);
		});
		buttonsPanel.add(cancelButton);

		JButton okButton = new JButton("OK");
		okButton.addActionListener((e) -> {
			this._status = 1;
			ChangeCO2ClassDialog.this.setVisible(false);
		});
		buttonsPanel.add(okButton);

		this.setPreferredSize(new Dimension(450, 200));
		this.pack();
		this.setResizable(false);
		this.setVisible(false);
	}

	public int open(List<Vehicle> vehicles, MainWindow mainWind) {
		this._status = 0;
		
		this._vehiclesList.clear();
		for (Vehicle v : vehicles) {
			this._vehiclesList.add(v.getId());
		}
		if (!this._vehiclesList.isEmpty()) { // If the vehicle list is empty the spinnerModel crashes
			this._vehicles = this._vehiclesList.toArray(new String[0]);
			DefaultComboBoxModel<String> comboModel = new DefaultComboBoxModel<>(this._vehicles);
			this._vehicleCombo.setModel(comboModel);	//Para cambiarle el modelo de datos de enteros a la lista de vehículos
		}
		this.setLocationRelativeTo(mainWind); // ← lo centra respecto al valor que le pasas como parámetro
		setVisible(true);
		return _status;
	}

	String getSelectedVehicle() {
		return (String) this._vehicleCombo.getSelectedItem();
	}

	int getSelectedClass() {
		return (Integer) this._CO2classCombo.getSelectedItem();
	}

	int getSelectedTick() {
		return (Integer) this._ticksSpinner.getValue();
	}
}
