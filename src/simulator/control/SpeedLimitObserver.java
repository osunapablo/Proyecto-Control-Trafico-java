package simulator.control;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import simulator.model.Event;
import simulator.model.Road;
import simulator.model.RoadMap;
import simulator.model.Vehicle;
import simulator.model.TrafficSimObserver;

public class SpeedLimitObserver implements TrafficSimObserver {
	
	private static final int SPEED_LIMIT = 50;
	private Map<String, Map<String, Integer>> _roadMap = new HashMap<>();	//Road, Vehicle, Speed
	
	
	@Override
	public void onAdvance(RoadMap map, Collection<Event> events, int time) {
		for(Road r : map.getRoads()) {
			String r_id = r.getId();
			Map<String, Integer> vehicles = this._roadMap.getOrDefault(r_id, new HashMap<>());	//Importante el getOrDefault
			for(Vehicle v: r.getVehicles()) {
				int speed = v.getSpeed();
				if(speed >= SPEED_LIMIT) {
					if(vehicles.containsKey(v.getId())) {
						if(speed > vehicles.get(v.getId())) {
							vehicles.put(v.getId(), speed);
						}
					}else {
						vehicles.put(v.getId(), speed);
					}
						
				}
			}
			this._roadMap.put(r.getId(), vehicles);
		}
	}

	@Override
	public void onEventAdded(RoadMap map, Collection<Event> events, Event e, int time) {
		
	}

	@Override
	public void onReset(RoadMap map, Collection<Event> events, int time) {
		this._roadMap.clear();	//No estoy seguro de si hace falta hacer un clear de cada mapa interno dentro de roadMap
	}

	@Override
	public void onRegister(RoadMap map, Collection<Event> events, int time) {
		this._roadMap.clear();
		
	}
	
	public void printSpeeds() {
		List<String> roads = new ArrayList<>(this._roadMap.keySet());
		Collections.sort(roads);
		
		for(String r: roads) {
			System.out.print(r+": [");
			Map<String, Integer> vehiclesMap = this._roadMap.get(r);
			List<String> vehicles = new ArrayList<>(vehiclesMap.keySet());
			Collections.sort(vehicles);
			for(int i=0; i<vehicles.size(); ++i) {
				String v = vehicles.get(i);
				System.out.print(v +":"+ vehiclesMap.get(v));
				if(i != vehicles.size() - 1) {
					System.out.print(", ");
				}
			}
			System.out.println("]");
		}
	}

}
