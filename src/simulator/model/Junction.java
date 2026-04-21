package simulator.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

public class Junction extends SimulatedObject {

	private List<Road> _inRoads;
	private Map<Junction, Road> _outRoadByJunction;
	private List<List<Vehicle>> _queues;
	private Map<Road, List<Vehicle>> _queueByRoad;
	private int _greenLightIndex; // -1 indicates no road has a green light
	private int _lastSwitchingTime; // Initial value set to 0
	private LightSwitchingStrategy _lss;
	private DequeuingStrategy _dqs;
	private int _xCoor;
	private int _yCoor;

	Junction(String id, LightSwitchingStrategy lsStrategy, DequeuingStrategy dqStrategy, int xCoor, int yCoor)
			throws IllegalArgumentException {
		super(id);
		if (lsStrategy != null && dqStrategy != null && xCoor >= 0 && yCoor >= 0) {
			this._lss = lsStrategy;
			this._dqs = dqStrategy;
			this._xCoor = xCoor;
			this._yCoor = yCoor;
			this._inRoads = new ArrayList<Road>();
			this._outRoadByJunction = new HashMap<Junction, Road>();//(JunctionDestino, carretera q une) //No ordenado
			this._queues = new ArrayList<List<Vehicle>>();
			this._queueByRoad = new HashMap<Road, List<Vehicle>>();		//NO ordenado
			this._greenLightIndex = -1;
			this._lastSwitchingTime = 0;
		} else {
			throw new IllegalArgumentException("Illegal argument in Junction construct");
		}
	}

	// Adds the road r to the Junction, if the road is not an incoming road throws
	// an exception
	void addIncommingRoad(Road r) throws IllegalArgumentException {
		if (r.getDest() == this) {
			this._inRoads.add(r);
			List<Vehicle> vl = new ArrayList<Vehicle>();
			this._queues.add(vl);
			this._queueByRoad.put(r, vl);
		} else {
			throw new IllegalArgumentException("Illegal argument in addIncommingRoad");
		}
	}

	// Adds the road r to the Junction, if the road is already in the junction or
	// its not an outgoing road
	// throws an exception
	void addOutGoingRoad(Road r) throws IllegalArgumentException {
		if (!this._outRoadByJunction.containsKey(r.getDest()) && r.getSrc() == this) {
			this._outRoadByJunction.put(r.getDest(), r);
		} else {
			throw new IllegalArgumentException("Illegal argument in addOutGoingRoad");
		}
	}

	// Enters the vehicle v into its road queue
	void enter(Vehicle v) {
		this._queueByRoad.get(v.getRoad()).add(v);
	}

	// Returns the road from the current junction to the junction j
	Road roadTo(Junction j) {
		return this._outRoadByJunction.get(j);
	}

	// Lets the vehicles of the queue from the road with the green light to move
	// onto the next road and
	// selects the next road with the green light
	void advance(int currTime) {
		if (this._greenLightIndex != -1) {
			List<Vehicle> q = this._queueByRoad.get(this._inRoads.get(this._greenLightIndex));
			List<Vehicle> l = this._dqs.dequeue(q);
			for (Vehicle v : l) {
				v.moveToNextRoad();
				q.remove(v);
			}
		}
		int index = this._lss.chooseNextGreen(_inRoads, _queues, _greenLightIndex, _lastSwitchingTime, currTime);
		if (index != this._greenLightIndex) {
			this._greenLightIndex = index;
			this._lastSwitchingTime = currTime;
		}
	}

	public JSONObject report() {
		JSONObject json = new JSONObject();
		json.put("id", super.getId());
		if (this._greenLightIndex != -1) {
			json.put("green", this._inRoads.get(_greenLightIndex).getId());
		} else {
			json.put("green", "none");
		}
		JSONArray queues = new JSONArray();
		for (Road r : this._inRoads) {
			JSONObject Q = new JSONObject();
			Q.put("road", r.getId());
			JSONArray vl = new JSONArray();
			for (Vehicle v : this._queueByRoad.get(r)) {
				vl.put(v.getId());
			}
			Q.put("vehicles", vl);
			queues.put(Q);
		}
		json.put("queues", queues);
		return json;
	}

	public int getX() {
		return this._xCoor;
	}

	public int getY() {
		return this._yCoor;
	}

	public int getGreenLightIndex() {
		return this._greenLightIndex;
	}

	public List<Road> getInRoads() {
		return this._inRoads;
	}
	
	public List<Vehicle> getQueue(Road r){
		return this._queueByRoad.get(r);
	}
	
	public void set_dqs(DequeuingStrategy dqs) throws IllegalArgumentException{
		if(dqs == null) {
			throw new IllegalArgumentException("El valor del la dqs es erroneo");
		}
		this._dqs = dqs;
	}
	
	public void set_lss(LightSwitchingStrategy lss) throws IllegalArgumentException{
		if(lss == null) {
			throw new IllegalArgumentException("El valor del la dqs es erroneo");
		}
		this._lss = lss;
	}

}
