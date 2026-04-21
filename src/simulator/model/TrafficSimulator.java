package simulator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

import org.json.JSONObject;

public class TrafficSimulator implements Observable<TrafficSimObserver> {

	RoadMap _roadMap;
	Queue<Event> _events;
	int _time;
	private List<TrafficSimObserver> _observers;

	public TrafficSimulator() {
		_roadMap = new RoadMap();
		_events = new PriorityQueue<>();
		_time = 0;
		_observers = new ArrayList<TrafficSimObserver>();
	}

	public void addEvent(Event e) throws IllegalArgumentException {
		if (e.getTime() > this._time) {
			this._events.add(e);
			for (TrafficSimObserver obs : this._observers) {
				obs.onEventAdded(_roadMap, _events, e, _time);
			}
		} else {
			throw new IllegalArgumentException("Illegal argument in addEvent");
		}
	}

	public void advance() {
		++this._time;
		while (this._events.peek() != null && this._events.peek().getTime() == this._time) {
			Event e = this._events.poll();
			e.execute(this._roadMap);
		}
		for (Junction j : this._roadMap.getJunctions()) {	//importante avanzar de primero los cruces y despues las carreteras
			j.advance(_time);
		}
		for (Road r : this._roadMap.getRoads()) {
			r.advance(_time);
		}
		for (TrafficSimObserver obs : this._observers) {
			obs.onAdvance(_roadMap, _events, _time);
		}
	}

	public void reset() {
		this._events.clear();
		this._roadMap.reset();
		this._time = 0;
		for (TrafficSimObserver obs : this._observers) {
			obs.onReset(_roadMap, _events, _time);
		}
	}

	public JSONObject report() {
		JSONObject json = new JSONObject();
		json.put("time", this._time);
		json.put("state", this._roadMap.report());
		return json;
	}

	@Override
	public void addObserver(TrafficSimObserver o) {
		this._observers.add(o);
		for (TrafficSimObserver obs : this._observers) { // No se si addObserver es a lo que se refiere con Registrarse
			obs.onRegister(_roadMap, _events, _time);
		}

	}

	@Override
	public void removeObserver(TrafficSimObserver o) {
		this._observers.remove(o);

	}

}
