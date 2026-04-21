package simulator.control;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import simulator.model.Event;
import simulator.model.RoadMap;
import simulator.model.Vehicle;
import simulator.model.VehicleStatus;
import simulator.model.TrafficSimObserver;

public class WaitingVehiclesObserver implements TrafficSimObserver {
	
	private Map<String,Integer> _waitTicks = new HashMap<>();
	private Map<String, VehicleStatus> _lastStatus = new HashMap<>();
	
	@Override
	public void onAdvance(RoadMap map, Collection<Event> events, int time) {
		for(Vehicle v : map.getVehilces()) {
			String id = v.getId();
			VehicleStatus previousStatus = this._lastStatus.get(id);
			VehicleStatus actualStatus = v.getStatus();
			
			if(previousStatus == VehicleStatus.WAITING && actualStatus == VehicleStatus.WAITING) {
				this._waitTicks.put(id, this._waitTicks.getOrDefault(id, 0) + 1);	//getOrDefault te devuelve el valor asociado y si no tiene valor asociado te devuelve el que le hayas insertado tu
			}
			this._lastStatus.put(id, actualStatus);
		}
	}

	@Override
	public void onEventAdded(RoadMap map, Collection<Event> events, Event e, int time) {
		
	}

	@Override
	public void onReset(RoadMap map, Collection<Event> events, int time) {
		this._lastStatus.clear();
		this._waitTicks.clear();
	}

	@Override
	public void onRegister(RoadMap map, Collection<Event> events, int time) {
		this._lastStatus.clear();
		for(Vehicle v: map.getVehilces()) {
			this._lastStatus.put(v.getId(), v.getStatus());
		}
	}
	
	public void printWaitingTicks() {
		List<String> vs = new ArrayList<>(this._waitTicks.keySet());	//El key set sirve para apartir de un mapa q te devuelva un set
		Collections.sort(vs);	//Te ordena la lista
		for(String v : vs) {
			System.out.println("("+v+":"+this._waitTicks.get(v)+")");
		}
	}

}
