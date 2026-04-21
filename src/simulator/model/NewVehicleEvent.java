package simulator.model;

import java.util.ArrayList;
import java.util.List;

public class NewVehicleEvent extends Event {

	private String _id;
	private int _maxSpeed;
	private int _contClass;
	private List<String> _itinerary;

	public NewVehicleEvent(int time, String id, int maxSpeed, int contClass, List<String> itinerary) {
		super(time);
		this._id = id;
		this._maxSpeed = maxSpeed;
		this._contClass = contClass;
		this._itinerary = itinerary;
	}

	@Override
	void execute(RoadMap map) {
		List<Junction> it = new ArrayList<Junction>();
		for (int i = 0; i < this._itinerary.size(); ++i) {
			it.add(map.getJunction(this._itinerary.get(i)));
		}
		Vehicle v = new Vehicle(this._id, this._maxSpeed, this._contClass, it);
		map.addVehicle(v);
		v.moveToNextRoad();
	}

	@Override
	public String toString() {
		return "New Vehicle '" + _id + "'";
	}

}
