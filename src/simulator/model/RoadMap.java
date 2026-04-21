package simulator.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

public class RoadMap {

	private List<Vehicle> _vehicles;
	private List<Road> _roads;
	private List<Junction> _junctions;
	private Map<String, Vehicle> _vehiclesMap;
	private Map<String, Road> _roadsMap;
	private Map<String, Junction> _junctionsMap;

	RoadMap() {
		this._vehicles = new ArrayList<Vehicle>();
		this._roads = new ArrayList<Road>();
		this._junctions = new ArrayList<Junction>();
		this._vehiclesMap = new HashMap<String, Vehicle>();
		this._roadsMap = new HashMap<String, Road>();
		this._junctionsMap = new HashMap<String, Junction>();
	}

	void addJunction(Junction j) throws IllegalArgumentException {
		if (!this._junctionsMap.containsKey(j.getId())) {
			this._junctions.add(j);
			this._junctionsMap.put(j.getId(), j);
		} else {
			throw new IllegalArgumentException("Illegal argument in addJunction");
		}
	}

	void addRoad(Road r) throws IllegalArgumentException {
		if (!this._roadsMap.containsKey(r.getId()) && this._junctionsMap.containsValue(r.getSrc())
				&& this._junctionsMap.containsValue(r.getDest())) {
			this._roads.add(r);
			this._roadsMap.put(r.getId(), r);
		} else {
			throw new IllegalArgumentException("Illegal argument in addRoad");
		}
	}

	void addVehicle(Vehicle v) throws IllegalArgumentException {
		if (!this._vehiclesMap.containsKey(v.getId())) {
			boolean valid = true;
			int i = 0;
			List<Junction> jl = v.getItinerary();
			while (i < v.getItinerary().size() - 1 && valid) {
				valid = this._roadsMap.containsValue(jl.get(i).roadTo(jl.get(i + 1)));
				++i;
			}
			if (valid) {
				this._vehicles.add(v);
				this._vehiclesMap.put(v.getId(), v);
			} else {
				throw new IllegalArgumentException("Illegal argument in addVehicle");
			}
		}
	}

	public Junction getJunction(String id) {
		Junction j = null;
		if (this._junctionsMap.containsKey(id)) {
			j = this._junctionsMap.get(id);
		}
		return j;
	}

	public Road getRoad(String id) {
		Road r = null;
		if (this._roadsMap.containsKey(id)) {
			r = this._roadsMap.get(id);
		}
		return r;
	}

	public Vehicle getVehicle(String id) {
		Vehicle v = null;
		if (this._vehiclesMap.containsKey(id)) {
			v = this._vehiclesMap.get(id);
		}
		return v;
	}

	public List<Junction> getJunctions() {
		return Collections.unmodifiableList(this._junctions);	//MUY IMPORTANTE PASAR LAS LISTAS COMO UNMODIFICABLE
	}

	public List<Road> getRoads() {
		return Collections.unmodifiableList(this._roads);
	}

	public List<Vehicle> getVehilces() {
		return Collections.unmodifiableList(this._vehicles);
	}

	void reset() {
		this._junctions.clear();
		this._roads.clear();
		this._vehicles.clear();
		this._junctionsMap.clear();
		this._roadsMap.clear();
		this._vehiclesMap.clear();
	}

	public JSONObject report() {
		JSONObject json = new JSONObject();
		JSONArray jl = new JSONArray();
		for (Junction j : this._junctions) {
			jl.put(j.report());
		}
		json.put("junctions", jl);
		JSONArray rl = new JSONArray();
		for (Road r : this._roads) {
			rl.put(r.report());
		}
		json.put("roads", rl);
		JSONArray vl = new JSONArray();
		for (Vehicle v : this._vehicles) {
			vl.put(v.report());
		}
		json.put("vehicles", vl);
		return json;
	}

}
