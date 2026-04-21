package simulator.view;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.swing.SwingUtilities;
import javax.swing.table.AbstractTableModel;

import simulator.control.Controller;
import simulator.misc.Pair;
import simulator.model.Event;
import simulator.model.Road;
import simulator.model.RoadMap;
import simulator.model.TrafficSimObserver;
import simulator.model.Vehicle;

public class ContaminationTableModel extends AbstractTableModel implements TrafficSimObserver {

	private static final long serialVersionUID = 1L;

	private Controller _ctrl;
	private List<Pair<Integer, Pair<String, String>>> _data; //Time-MRC-MVC
	private String[] _colNames = { "Time", "Max. Road Cont", "Max. Vehicle Cont" };
	private int _ticks;

	public ContaminationTableModel(Controller ctrl) {
		this._ctrl = ctrl;
		_data = new ArrayList<Pair<Integer, Pair<String, String>>>();
		_ticks = 0;
		_ctrl.addObserver(this);
	}

	public void reset() {
		if (!_data.isEmpty()) {
			_data.clear();
			_ticks = 0;
		}
		fireTableDataChanged();
	}

	@Override
	public String getColumnName(int col) {
		return _colNames[col];
	}

	@Override
	public int getRowCount() {
		return this._data == null ? 0 : _data.size();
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
			s = _data.get(rowIndex).getFirst();
			break;
		case 1:
			s = _data.get(rowIndex).getSecond().getFirst();		//Max Road Cont
			break;
		case 2:
			s = _data.get(rowIndex).getSecond().getSecond();	//Max Vehicle Cont
			break;
		}
		return s;
	}
	
	public void update(List<Vehicle> v, List<Road> r) {
		
		SwingUtilities.invokeLater(() -> {
			String mrc = this.calculateMRC(r);
			String mvc = this.calculateMVC(v);
			this._ticks++;
			fireTableDataChanged();
			Pair<Integer, Pair<String, String>> datos = new Pair<Integer, Pair<String, String>> (_ticks, new Pair<String, String>(mrc,mvc));
			//Pair datos = <_ticks, <mrc, mvc>>
			this._data.add(datos);

		});
	}
	
	public String calculateMRC(List<Road> roads){
		int maxCont = -1;
		String mr = "";
		for(Road r : roads) {
			if(r.getTotalCO2()> maxCont) {
				maxCont = r.getTotalCO2();
				mr = r.getId();
			}
		}
		
		return mr+":"+maxCont;
	}
	
	public String calculateMVC(List<Vehicle> vehicles){
		int maxCont = -1;
		String mv = "";
		for(Vehicle v : vehicles) {
			if(v.getTotalCO2()> maxCont) {
				maxCont = v.getTotalCO2();
				mv = v.getId();
			}
		}
		
		return mv+":"+maxCont;
	}

	@Override
	public void onAdvance(RoadMap map, Collection<Event> events, int time) {
		update(map.getVehilces(), map.getRoads());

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
		reset();
	}

}
