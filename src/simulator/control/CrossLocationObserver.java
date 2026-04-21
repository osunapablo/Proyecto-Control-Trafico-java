package simulator.control;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import simulator.misc.Pair;
import simulator.model.Event;
import simulator.model.Road;
import simulator.model.RoadMap;
import simulator.model.Vehicle;
import simulator.model.TrafficSimObserver;

public class CrossLocationObserver implements TrafficSimObserver {
	
	private Controller _ctrl;
	private int _location;
	private String _road;
	private int _count;
	private Map<Vehicle, Integer> _locations = new HashMap<>();
	
	public CrossLocationObserver(Controller ctrl, Pair<String, Integer> loc) {
		this._ctrl = ctrl;
		this._ctrl.addObserver(this);
		this._location = loc.getSecond();
		this._road = loc.getFirst();
	}
	
	@Override
	public void onAdvance(RoadMap map, Collection<Event> events, int time) {
		Road r = map.getRoad(_road);
		for(Vehicle v : r.getVehicles()) {
			int post = v.getLocation();
			if(!this._locations.containsKey(v)) {
				this._locations.put(v, post);
			}
			int previous = this._locations.get(v);
			if(previous < this._location && post >= this._location) {
				this._count++;
			}
			this._locations.put(v, post);			
		}
	}

	@Override
	public void onEventAdded(RoadMap map, Collection<Event> events, Event e, int time) {
		
	}

	@Override
	public void onReset(RoadMap map, Collection<Event> events, int time) {
		this._locations.clear();
		this._count = 0;
	}

	@Override
	public void onRegister(RoadMap map, Collection<Event> events, int time) {
		this._locations.clear();
	}
	
	public void printNumberCrossed() {
		System.out.println("La localozación "+this._location+" de la carretera "+ this._road+" ha sido cruzada " + this._count + " veces");
	}

}
