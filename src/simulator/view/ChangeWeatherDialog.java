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

import simulator.model.Road;
import simulator.model.Weather;

public class ChangeWeatherDialog extends JDialog {

	private static final long serialVersionUID = 1L;
	
	private int _status;
	private List<String> _roadsList;
	private List<String> _weathersList;
	private String[] _weathers;
	private String[] _roads;
	private JComboBox<String> _roadCombo;
	private JComboBox<String> _weatherCombo;
	private JSpinner _ticksSpinner;
	
	public ChangeWeatherDialog() {
		super((Frame) null, true);
		this._weathersList = new ArrayList<String>();
		Weather[] we = Weather.values();
		for(Weather w: we) {
			this._weathersList.add(w.name());
		} 
		initGUI();
	}
	
	private void initGUI() {
		
		this._status = 0;

		setTitle("Change Road Weather");

		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		setContentPane(mainPanel);

		JLabel helpMsg = new JLabel(
				"<html>Schedule an event to change the weather of a road after a given number<br>of simulation ticks from now.");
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

		JLabel road = new JLabel("Road:  ");
		viewsPanel.add(road);

		this._roadsList = new ArrayList<String>();
		this._roadCombo = new JComboBox<>();
		this._roadCombo.setMaximumSize(new Dimension(80, 40));
		this._roadCombo.setMinimumSize(new Dimension(80, 40));
		this._roadCombo.setPreferredSize(new Dimension(80, 40));

		viewsPanel.add(this._roadCombo);

		JLabel weather = new JLabel("  Weather:  ");
		viewsPanel.add(weather);
		this._weathers = _weathersList.toArray(new String[0]);
		this._weatherCombo = new JComboBox<>(this._weathers);
		 
		this._weatherCombo.setMaximumSize(new Dimension(80, 40));
		this._weatherCombo.setMinimumSize(new Dimension(80, 40));
		this._weatherCombo.setPreferredSize(new Dimension(80, 40));
		 
		

		viewsPanel.add(this._weatherCombo);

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
			ChangeWeatherDialog.this.setVisible(false);
		});
		buttonsPanel.add(okButton);

		setPreferredSize(new Dimension(450, 200));
		pack();
		setResizable(false);
		setVisible(false);
	}
	
	public int open(List<Road> roads, MainWindow mainWind) {
		this._status = 0;
		
		this._roadsList.clear();
		for (Road r : roads) {
			this._roadsList.add(r.getId());
		}
		if (!this._roadsList.isEmpty()) { // If the vehicle list is empty the spinnerModel crashes
			this._roads = this._roadsList.toArray(new String[0]);
			DefaultComboBoxModel<String> comboModel = new DefaultComboBoxModel<>(this._roads);
			this._roadCombo.setModel(comboModel);
		}
		this.setLocationRelativeTo(mainWind);
		setVisible(true);
		return _status;
	}
	
	String getSelectedRoad() {
		return (String) this._roadCombo.getSelectedItem();
	}

	String getSelectedWeather() {
		return (String) this._weatherCombo.getSelectedItem();
	}

	int getSelectedTick() {
		return (Integer) this._ticksSpinner.getValue();
	}
}
