package simulator.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public abstract class Road extends SimulatedObject {

	private Junction _srcJunc;
	private Junction _destJunc;
	private int _lenght;
	private int _maxSpeed;
	protected int _actSpeedLimit; // Initial value is set to the max speed
	private int _contLimit;
	private Weather _weather;
	protected int _cO2;
	private List<Vehicle> _vehicles; // Ordered by vehicle location descending

	Road(String id, Junction srcJunc, Junction destJunc, int maxSpeed, int contLimit, int length, Weather weather)
			throws IllegalArgumentException {
		super(id);
		if (maxSpeed > 0 && contLimit >= 0 && length > 0 && srcJunc != null && destJunc != null && weather != null) {
			this._srcJunc = srcJunc;
			this._destJunc = destJunc;
			this._maxSpeed = maxSpeed;
			this._actSpeedLimit = maxSpeed;
			this._lenght = length;
			this._contLimit = contLimit;
			this._weather = weather;
			this._cO2 = 0;
			this._vehicles = new ArrayList<Vehicle>();
			this._srcJunc.addOutGoingRoad(this);
			this._destJunc.addIncommingRoad(this);
		} else {
			throw new IllegalArgumentException("Illegal argument in Road construct");
		}
	}

	// Enters the vehicle v into the road
	void enter(Vehicle v) throws IllegalArgumentException {
		if (v.getLocation() == 0 && v.getSpeed() == 0) {
			this._vehicles.add(v);
		} else {
			throw new IllegalArgumentException("Illegal argument in enter");
		}
	}

	// Exits vehicle v from the road
	void exit(Vehicle v) {
		this._vehicles.remove(v);
	}

	// Sets road weather to value w
	void setWeather(Weather w) throws IllegalArgumentException {
		if (w != null) {
			this._weather = w;
		} else {
			throw new IllegalArgumentException("Illegal argument in weather");
		}
	}

	// Adds c to the total CO2 of the road
	void addContamination(int c) throws IllegalArgumentException {
		if (c >= 0) {
			this._cO2 += c;
		} else {
			throw new IllegalArgumentException("Illegal argument in addContamination");
		}
	}

	// Reduces the CO2 from the road
	abstract void reduceTotalContamination();

	// Updates the speed limit of the road
	abstract void updateSpeedLimit();

	// Calculate the speed of vehicle v
	abstract int calculateVehicleSpeed(Vehicle v);

	// Updates the contamination and speed limit of the road and vehicles
	// and for each vehicle advances inside of the road according to their speed.
	// The vehicle list is sorted in this method
	void advance(int currTime) {
		this.reduceTotalContamination();
		this.updateSpeedLimit();
		for (Vehicle v : this._vehicles) {
			v.setSpeed(this.calculateVehicleSpeed(v));
			v.advance(currTime);
		}
		Collections.sort(this._vehicles, Collections.reverseOrder());	//En reverse order pq así avanza antes el último y luego el primero??
	}

	public JSONObject report() {
		JSONObject json = new JSONObject();
		json.put("id", super.getId());
		json.put("speedlimit", this._actSpeedLimit);
		json.put("weather", this._weather.toString());
		json.put("co2", this._cO2);
		JSONArray vehiclesArray = new JSONArray();
		for (Vehicle v : this._vehicles) {
			vehiclesArray.put(v.getId());
		}
		json.put("vehicles", vehiclesArray);
		return json;
	}

	public int getLength() {
		return this._lenght;
	}

	public Junction getDest() {
		return this._destJunc;
	}

	public Junction getSrc() {
		return this._srcJunc;
	}

	public Weather getWeather() {
		return this._weather;
	}

	public int getContLimit() {
		return this._contLimit;
	}

	public int getMaxSpeed() {
		return this._maxSpeed;
	}

	public int getTotalCO2() {
		return this._cO2;
	}

	public int getSpeedLimit() {
		return this._actSpeedLimit;
	}

	public List<Vehicle> getVehicles() {
		return Collections.unmodifiableList(this._vehicles);
	}

}
