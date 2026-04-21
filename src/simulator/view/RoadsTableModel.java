package simulator.view;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.swing.SwingUtilities;
import javax.swing.table.AbstractTableModel;

import simulator.control.Controller;
import simulator.model.Event;
import simulator.model.Road;
import simulator.model.RoadMap;
import simulator.model.TrafficSimObserver;

public class RoadsTableModel extends AbstractTableModel implements TrafficSimObserver {

	private static final long serialVersionUID = 1L;

	private Controller _ctrl;
	private List<Road> _roads;
	private String[] _colNames = { "Id", "Length", "Weather", "Max.Speed", "Speed Limit", "Total CO2", "CO2 Limit" };

	RoadsTableModel(Controller ctrl) {
		this._ctrl = ctrl;
		this._roads = new ArrayList<Road>();
		_ctrl.addObserver(this);
	}

	public void reset() {
		if (!_roads.isEmpty()) {
			_roads.clear();
		}
		fireTableDataChanged();
	}

	@Override
	public String getColumnName(int col) {
		return _colNames[col];
	}

	@Override
	public int getRowCount() {
		return _roads == null ? 0 : _roads.size();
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
			s = _roads.get(rowIndex).getId();
			break;
		case 1:
			s = _roads.get(rowIndex).getLength();
			break;
		case 2:
			s = _roads.get(rowIndex).getWeather().toString();
			break;
		case 3:
			s = _roads.get(rowIndex).getMaxSpeed();
			break;
		case 4:
			s = _roads.get(rowIndex).getSpeedLimit();
			break;
		case 5:
			s = _roads.get(rowIndex).getTotalCO2();
			break;
		case 6:
			s = _roads.get(rowIndex).getContLimit();
			break;
		}
		return s;
	}

	public void update(List<Road> r) {
		SwingUtilities.invokeLater(() -> {
			_roads = r;
			fireTableDataChanged();

		});
	}

	@Override
	public void onAdvance(RoadMap map, Collection<Event> events, int time) {
		update(map.getRoads());

	}

	@Override
	public void onEventAdded(RoadMap map, Collection<Event> events, Event e, int time) {
		update(map.getRoads());

	}

	@Override
	public void onReset(RoadMap map, Collection<Event> events, int time) {
		reset();
		update(map.getRoads());

	}

	@Override
	public void onRegister(RoadMap map, Collection<Event> events, int time) {
		update(map.getRoads());

	}

}
