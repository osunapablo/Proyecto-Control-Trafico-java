package simulator.view;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.swing.SwingUtilities;
import javax.swing.table.AbstractTableModel;

import simulator.control.Controller;
import simulator.model.Event;
import simulator.model.RoadMap;
import simulator.model.TrafficSimObserver;
import simulator.model.Vehicle;
import simulator.model.VehicleStatus;

public class VehiclesTableModel extends AbstractTableModel implements TrafficSimObserver {

	private static final long serialVersionUID = 1L;

	private Controller _ctrl;
	private List<Vehicle> _vehicles;
	private String[] _colNames = { "Id", "Location", "Itinerary", "CO2 Class", "Max. Speed", "Speed", "Total CO2",
			"Distance" };

	public VehiclesTableModel(Controller ctrl) {
		this._ctrl = ctrl;
		this._vehicles = new ArrayList<Vehicle>();
		_ctrl.addObserver(this);
	}

	public void reset() {
		if (!_vehicles.isEmpty()) {
			_vehicles.clear();
		}
		fireTableDataChanged();
	}

	@Override
	public String getColumnName(int col) {
		return _colNames[col];
	}

	@Override
	public int getRowCount() {
		return _vehicles == null ? 0 : _vehicles.size();
	}

	@Override
	public int getColumnCount() {
		return _colNames.length;
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		Object s = null;
		switch (columnIndex) {
		case 0:
			s = _vehicles.get(rowIndex).getId();
			break;
		case 1:
			if (_vehicles.get(rowIndex).getStatus().equals(VehicleStatus.PENDING)) {	
				s = "Pending";
			} else if (_vehicles.get(rowIndex).getStatus().equals(VehicleStatus.TRAVELING)) {
				s = _vehicles.get(rowIndex).getRoad().getId() + ":" + _vehicles.get(rowIndex).getLocation();
			} else if (_vehicles.get(rowIndex).getStatus().equals(VehicleStatus.WAITING)) {
				s = "Waiting:" + _vehicles.get(rowIndex).getRoad().getDest().getId();
			} else if (_vehicles.get(rowIndex).getStatus().equals(VehicleStatus.ARRIVED)) {
				s = "Arrived";
			}
			
			break;
		case 2:
			s = _vehicles.get(rowIndex).getItinerary().toString();
			break;
		case 3:
			s = _vehicles.get(rowIndex).getContClass();
			break;
		case 4:
			s = _vehicles.get(rowIndex).getMaxSpeed();
			break;
		case 5:
			s = _vehicles.get(rowIndex).getSpeed();
			break;
		case 6:
			s = _vehicles.get(rowIndex).getTotalCO2();
			break;
		case 7:
			s = _vehicles.get(rowIndex).getTotalDistanceTraveled();
			break;
		}
		return s;
	}

	public void update(List<Vehicle> v) {
		SwingUtilities.invokeLater(() -> {
			_vehicles = v;
			fireTableDataChanged();

		});
	}

	@Override
	public void onAdvance(RoadMap map, Collection<Event> events, int time) {
		update(map.getVehilces());

	}

	@Override
	public void onEventAdded(RoadMap map, Collection<Event> events, Event e, int time) {
		update(map.getVehilces());

	}

	@Override
	public void onReset(RoadMap map, Collection<Event> events, int time) {
		reset();
		update(map.getVehilces());

	}

	@Override
	public void onRegister(RoadMap map, Collection<Event> events, int time) {
		update(map.getVehilces());

	}

}
