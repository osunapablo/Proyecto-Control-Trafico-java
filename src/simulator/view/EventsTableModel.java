package simulator.view;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import javax.swing.SwingUtilities;
import javax.swing.table.AbstractTableModel;
import simulator.control.Controller;
import simulator.model.Event;
import simulator.model.RoadMap;
import simulator.model.TrafficSimObserver;

public class EventsTableModel extends AbstractTableModel implements TrafficSimObserver {
	
	private static final long serialVersionUID = 1L;
	
	private Controller _ctrl;
	private int _time;
	private List<Event> _events;
	private String[] _colNames = {"Time","Desc."};
	
	public EventsTableModel(Controller ctrl) {
		this._ctrl = ctrl;
		_events = new ArrayList<Event>();
		_ctrl.addObserver(this);
	}
	
	public void addEvent(Event e) {
		this.removePastEvents();
		_events.add(e);
		Collections.sort(_events);
		// We need to notify changes, otherwise the table does not refresh.
		this.fireTableDataChanged();
	}
	
	public void reset() {
		_events.clear();
		fireTableDataChanged();
	}
	
	@Override
	public boolean isCellEditable(int row, int column) {
		return false;
	}
	
	@Override
	public String getColumnName(int col) {
		return _colNames[col];
	}
	
	@Override
	public int getRowCount() {
		return _events == null ? 0 : _events.size();
	}

	@Override
	public int getColumnCount() {
		return _colNames.length;
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {	//MUY IMPORTANTE EL MÉTODO
		Object s = null;
		switch (columnIndex) {
		case 0:
			s = _events.get(rowIndex).getTime();
			break;
		case 1:
			s = _events.get(rowIndex).toString();
			break;
		}
		return s;
	}
	
	private void removePastEvents() {
		int i = 0;
		while(i < _events.size()) {
			if(_events.get(i).getTime() < _time) {
				_events.remove(i);
			}else {
				++i;
			}
		}
		this.fireTableDataChanged();	//Sirve para decirle a la tabla que se repinte entera
	}
	
	public void update(Event e,int time) {
		SwingUtilities.invokeLater(() -> {
			_time = time;
			addEvent(e);
		});
	}
	
	public void update(int time) {
		SwingUtilities.invokeLater(() -> {
			_time = time;
			removePastEvents();
		});
	}
	

	@Override
	public void onAdvance(RoadMap map, Collection<Event> events, int time) {
		update(time);

	}

	@Override
	public void onEventAdded(RoadMap map, Collection<Event> events, Event e, int time) {
		update(e,time);

	}

	@Override
	public void onReset(RoadMap map, Collection<Event> events, int time) {
		reset();
		update(time);

	}

	@Override
	public void onRegister(RoadMap map, Collection<Event> events, int time) {
		update(time);
		this._events=new ArrayList<Event>(events);		
	}

}
