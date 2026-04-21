package simulator.view;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import javax.swing.table.AbstractTableModel;
import simulator.control.Controller;
import simulator.model.Event;
import simulator.model.RoadMap;
import simulator.model.TrafficSimObserver;
import simulator.model.Vehicle;
import simulator.model.Weather;

public class CostTableModel extends AbstractTableModel implements TrafficSimObserver {
	
	private static final long serialVersionUID = 1L;
	
	private Controller _ctrl;
	private String _vehicle;
	private int _costePeaje;
	private int _bonificacion;
	private Map<String, Integer> _ticksMalTiempo;
	private String[] _colNames = {"Vehicle","Coste Peaje","Bonificación","Total Peaje"};
	
	public CostTableModel(Controller ctrl) {
		this._ticksMalTiempo = new HashMap<String, Integer>();
		this._ctrl = ctrl;
		_ctrl.addObserver(this);
	}
	
	public void reset() {
		_vehicle = null;
		this._ticksMalTiempo.clear();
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
		return _vehicle == null ? 0 : 1;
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
			s = this._vehicle;
			break;
		case 1:
			s = this._costePeaje;
			break;
		case 2:
			this._bonificacion = this._ticksMalTiempo.getOrDefault(_vehicle, 0) * 10;
			s = this._bonificacion;
			break;
		case 3: 
			s = Math.max(0,this._costePeaje - this._bonificacion);
		}
		return s;
	}
	
	public void update(RoadMap map) {
		for(Vehicle v : map.getVehilces()) {
			Weather w = v.getRoad().getWeather();
			if(w == Weather.RAINY || w == Weather.STORM || w == Weather.WINDY) this._ticksMalTiempo.put(v.getId(), _ticksMalTiempo.getOrDefault(v.getId(), 0) + 1);
		}
	}
	
	public void setVehicleCost(String vehicle, int costePeaje) {
		this._vehicle = vehicle;
		this._costePeaje = costePeaje;
	}
	
	

	@Override
	public void onAdvance(RoadMap map, Collection<Event> events, int time) {
		update(map);

	}

	@Override
	public void onEventAdded(RoadMap map, Collection<Event> events, Event e, int time) {
		
	}

	@Override
	public void onReset(RoadMap map, Collection<Event> events, int time) {
		reset();
	}

	@Override
	public void onRegister(RoadMap map, Collection<Event> events, int time) {
		
	}

}
