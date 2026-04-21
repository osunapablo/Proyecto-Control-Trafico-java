package simulator.view;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.swing.SwingUtilities;
import javax.swing.table.AbstractTableModel;

import simulator.control.Controller;
import simulator.model.Event;
import simulator.model.Junction;
import simulator.model.Road;
import simulator.model.RoadMap;
import simulator.model.TrafficSimObserver;

public class JunctionsTableModel extends AbstractTableModel implements TrafficSimObserver {

	private static final long serialVersionUID = 1L;

	private Controller _ctrl;
	private List<Junction> _junctions;
	private String[] _colNames = { "Id", "Green", "Queues" };

	public JunctionsTableModel(Controller ctrl) {
		this._ctrl = ctrl;
		_junctions = new ArrayList<Junction>();
		_ctrl.addObserver(this);
	}

	public void reset() {
		if (_junctions.isEmpty()) {
			_junctions.clear();
		}
		fireTableDataChanged();
	}

	@Override
	public String getColumnName(int col) {
		return _colNames[col];
	}

	@Override
	public int getRowCount() {
		return this._junctions == null ? 0 : _junctions.size();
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
			s = _junctions.get(rowIndex).getId();
			break;
		case 1:
			if (_junctions.get(rowIndex).getGreenLightIndex() != -1) {
				s = _junctions.get(rowIndex).getInRoads().get(_junctions.get(rowIndex).getGreenLightIndex()).getId();
			} else {
				s = "NONE";
			}
			break;
		case 2:
			for (Road r : _junctions.get(rowIndex).getInRoads()) {
				if (s == null) {
					s = r.getId() + ":" + _junctions.get(rowIndex).getQueue(r).toString();
				} else {
					s += r.getId() + ":" + _junctions.get(rowIndex).getQueue(r).toString();
				}
			}
			break;
		}
		return s;
	}
	
	public void update(List<Junction> j) {
		SwingUtilities.invokeLater(() -> {
			_junctions = j;
			fireTableDataChanged();

		});
	}

	@Override
	public void onAdvance(RoadMap map, Collection<Event> events, int time) {
		update(map.getJunctions());

	}

	@Override
	public void onEventAdded(RoadMap map, Collection<Event> events, Event e, int time) {
		update(map.getJunctions());

	}

	@Override
	public void onReset(RoadMap map, Collection<Event> events, int time) {
		update(map.getJunctions());

	}

	@Override
	public void onRegister(RoadMap map, Collection<Event> events, int time) {
		update(map.getJunctions());

	}

}
