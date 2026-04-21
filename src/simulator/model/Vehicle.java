package simulator.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.json.JSONObject;

public class Vehicle extends SimulatedObject implements Comparable<Vehicle> {

	private List<Junction> _itinerary;
	private int _maxSpeed;
	private int _actSpeed;
	private VehicleStatus _state;
	private Road _road; // Set to null if not in a road
	private int _location; // The start of the road is location 0
	private int _contClass; // A number between 0 y 10 (both inclusive)
	private int _cO2;
	private int _totalDistTraveled;

	Vehicle(String id, int maxSpeed, int contClass, List<Junction> itinerary) throws IllegalArgumentException {
		super(id);
		if (maxSpeed > 0 && contClass >= 0 && contClass <= 10 && itinerary.size() >= 2) {
			this._maxSpeed = maxSpeed;
			this._contClass = contClass;
			this._itinerary = Collections.unmodifiableList(new ArrayList<>(itinerary));
			this._actSpeed = 0;
			this._state = VehicleStatus.PENDING;
			this._road = null;
			this._location = 0;
			this._cO2 = 0;
			this._totalDistTraveled = 0;
		} else {
			throw new IllegalArgumentException("Illegal argument in Vehicle construct");
		}
	}

	@Override
	public int compareTo(Vehicle v) {	//para el comparable dos vehículos son iguales si tienen la misma pos
		if (this._location == v.getLocation())
			return 0;
		else if (this._location < v.getLocation())
			return -1;	
		else
			return 1;
	}

	// Sets vehicle actual speed to value s, if s exceeds the max speed value
	// sets the vehicle actual speed to the max speed value. If s is negative then
	// throws an exception
	void setSpeed(int s) throws IllegalArgumentException {
		if (s >= 0) {
			if (this._state == VehicleStatus.TRAVELING) {
				if (this._maxSpeed < s) {
					this._actSpeed = this._maxSpeed;
				} else {
					this._actSpeed = s;
				}
			}
		} else {
			throw new IllegalArgumentException("Illegal argument in setSpeed");
		}
	}

	// Sets the contamination class to value c, if c is not a value between
	// 0 and 10 (both inclusive) throws an exception
	public void setContClass(int c) throws IllegalArgumentException {
		if (c >= 0 && c <= 10) {
			this._contClass = c;
		} else {
			throw new IllegalArgumentException("Illegal argument in setContClass");
		}
	}

	// Advances the vehicle location its current speed 1 tick, only advances if the
	// state is set to "TRAVELING", it also
	// updates the total co2 produced by the vehicle and the road
	void advance(int currTime) {
		if (this._state == VehicleStatus.TRAVELING) {
			int oldLocation = this._location;
			this._location += this._actSpeed;
			if (this._location > this._road.getLength()) {
				this._location = this._road.getLength();
			}
			int d = this._location - oldLocation;
			this._totalDistTraveled += d;
			int c = d * this._contClass;
			this._cO2 += c;
			this._road.addContamination(c);
			if (this._location == this._road.getLength()) {
				this.setStatus(VehicleStatus.WAITING);
				this._road.getDest().enter(this);
			}
		}
	}

	// Used to make the vehicles enter the next road in their itinerary whenever
	// they reach the next junction or
	// enters their first junction
	void moveToNextRoad() throws IllegalArgumentException {
		if (this._state == VehicleStatus.PENDING || this._state == VehicleStatus.WAITING) {
			if (this._road != null) {
				this._road.exit(this);
				if (this._itinerary.get(this._itinerary.size() - 1) == this._road.getDest()) {
					this.setStatus(VehicleStatus.ARRIVED);
					this._road = null;
				} else {
					int index = this._itinerary.indexOf(this._road.getDest());
					this._road = this._itinerary.get(index).roadTo(this._itinerary.get(index + 1));
					this.setStatus(VehicleStatus.TRAVELING);
					this._location = 0;
					this._road.enter(this);
				}
			} else {
				this._road = this._itinerary.get(0).roadTo(this._itinerary.get(1));
				this.setStatus(VehicleStatus.TRAVELING);
				this._location = 0;
				this._road.enter(this);
			}

		} else {
			throw new IllegalArgumentException("Illegal calling of moveToNextRoad");
		}
	}

	public JSONObject report() {
		JSONObject json = new JSONObject();
		json.put("id", super.getId());
		json.put("speed", this._actSpeed);
		json.put("distance", this._totalDistTraveled);
		json.put("co2", this._cO2);
		json.put("class", this._contClass);
		json.put("status", this._state.toString());
		if (this._state != VehicleStatus.PENDING && this._state != VehicleStatus.ARRIVED) {
			json.put("road", this._road.getId());
			json.put("location", this._location);
		}
		return json;
	}

	public int getLocation() {
		return this._location;
	}

	public int getSpeed() {
		return this._actSpeed;
	}

	public int getMaxSpeed() {
		return this._maxSpeed;
	}

	public int getContClass() {
		return this._contClass;
	}

	public VehicleStatus getStatus() {
		return this._state;
	}

	public int getTotalCO2() {
		return this._cO2;
	}
	
	public int getTotalDistanceTraveled() {
		return this._totalDistTraveled;
	}
	
	public List<Junction> getItinerary() {
		return Collections.unmodifiableList(this._itinerary);	//Importante el unmodificable
	}

	public Road getRoad() {
		return this._road;
	}

	private void setStatus(VehicleStatus status) {
		this._state = status;
		if (status != VehicleStatus.TRAVELING) {
			this._actSpeed = 0;
		}
	}

}
