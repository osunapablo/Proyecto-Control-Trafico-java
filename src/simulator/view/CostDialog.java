package simulator.view;

import java.awt.Dimension;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

import simulator.control.Controller;
import simulator.model.Vehicle;

public class CostDialog extends JDialog {

	private static final long serialVersionUID = 1L;
	
	private Controller _ctrl;
	private List<String> _vehiclesStringList;
	private String[] _vehicles;
	private List<Vehicle> _vehicleList;
	private JComboBox<String> _vehiclesCombo;
	private JComboBox<Object> _usersCombo;
	private JButton _calculate;
	private String _selectedVehicle;
	private int _costePeaje;
	private CostTableModel _tableModel;
	
	public CostDialog(Controller ctrl) {
		super((Frame) null, true); 
		this._ctrl = ctrl;
		initGUI();
		this._vehicleList = new ArrayList<Vehicle>();
	}
	
	private void initGUI() {

		setTitle("Cáculo Peage");

		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		setContentPane(mainPanel);

		JPanel viewsPanel = new JPanel();
		viewsPanel.setLayout(new BoxLayout(viewsPanel, BoxLayout.X_AXIS));
		viewsPanel.setAlignmentX(CENTER_ALIGNMENT);
		mainPanel.add(viewsPanel);

		mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));

		JLabel vehicles = new JLabel("Vehicles:  ");
		viewsPanel.add(vehicles);
		
		this._vehiclesStringList = new ArrayList<String>();
		this._vehiclesCombo = new JComboBox<>();
		this._vehiclesCombo.setMaximumSize(new Dimension(80, 20));
		this._vehiclesCombo.setMinimumSize(new Dimension(80, 20));
		this._vehiclesCombo.setPreferredSize(new Dimension(80, 20));

		viewsPanel.add(this._vehiclesCombo);

		JLabel ocupantes = new JLabel(" Ocupantes:  ");
		viewsPanel.add(ocupantes);
		this._usersCombo = new JComboBox<>();
		 for(int i=1; i<7; ++i) {
			 this._usersCombo.addItem(i);
		 }
		this._usersCombo.setMaximumSize(new Dimension(80, 20));
		this._usersCombo.setMinimumSize(new Dimension(80, 20));
		this._usersCombo.setPreferredSize(new Dimension(80, 20));
		viewsPanel.add(this._usersCombo);
		
		this._tableModel = new CostTableModel(_ctrl);
		JTable costTable = new JTable(this._tableModel);
		costTable.setMaximumSize(new Dimension (400, 80));
		costTable.setMinimumSize(new Dimension (400, 80));
		costTable.setPreferredSize(new Dimension (400, 80));
		
		costTable.setBackground(getBackground());
		JTableHeader tableHeader = costTable.getTableHeader();
        DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) tableHeader.getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        JScrollPane scrollPane = new JScrollPane(costTable);	//Se mete en un ScrollPane para que se muestren los titulos
		mainPanel.add(scrollPane);
		
		JPanel buttonsPanel = new JPanel();
		buttonsPanel.setAlignmentX(CENTER_ALIGNMENT);
		mainPanel.add(buttonsPanel);

		this._calculate = new JButton("Cáculo Peage");
		this._calculate.addActionListener(new CalculateListener());
		buttonsPanel.add(this._calculate);

		setPreferredSize(new Dimension(450, 200));
		pack();
		setResizable(false);
		setVisible(false);
	}
	
	public void open(List<Vehicle> vehicles, MainWindow mainWind) {
		
		this._vehicleList = vehicles;
		this._vehiclesStringList.clear();
		for (Vehicle v : vehicles) {
			this._vehiclesStringList.add(v.getId());
		}
		if (!this._vehiclesStringList.isEmpty()) { // If the vehicle list is empty the spinnerModel crashes
			this._vehicles = this._vehiclesStringList.toArray(new String[0]);
			DefaultComboBoxModel<String> comboModel = new DefaultComboBoxModel<>(this._vehicles);
			this._vehiclesCombo.setModel(comboModel);
		}
		this._tableModel.reset();
		
		this.setLocationRelativeTo(mainWind);
		setVisible(true);
	}
	
	String getSelectedVehicle() {
		return (String) this._vehiclesCombo.getSelectedItem();
	}

	int getSelectedUsers() {
		return (Integer) this._usersCombo.getSelectedItem();
	}
	
	class CalculateListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent arg0) {
			_selectedVehicle = getSelectedVehicle();
			Vehicle v = null;
			for (Vehicle veh : _vehicleList) {
			    if (veh.getId().equals(_selectedVehicle)) {
			        v = veh;
			        break;
			    }
			}
			if (v != null) {
			_costePeaje = (v.getTotalDistanceTraveled() * (v.getContClass() + 1)) / getSelectedUsers();
			_tableModel.setVehicleCost(_selectedVehicle, _costePeaje);
			_tableModel.fireTableDataChanged();
			}
		}
	}
}
