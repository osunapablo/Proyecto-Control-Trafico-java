package simulator.model;

public abstract class NewRoadEvent extends Event {

	private String _id;
	private String _srcJunc;
	private String _destJunc;
	private int _length;
	private int _co2Limit;
	private int _maxSpeed;
	private Weather _weather;

	public NewRoadEvent(int time, String id, String srcJun, String destJunc, int length, int co2Limit, int maxSpeed,
			Weather weather) {
		super(time);
		this._id = id;
		this._srcJunc = srcJun;
		this._destJunc = destJunc;
		this._length = length;
		this._co2Limit = co2Limit;
		this._maxSpeed = maxSpeed;
		this._weather = weather;
	}

	@Override
	abstract void execute(RoadMap map);

	String getId() {
		return this._id;
	}

	int getLength() {
		return this._length;
	}

	String getDest() {
		return this._destJunc;
	}

	String getSrc() {
		return this._srcJunc;
	}

	Weather getWeather() {
		return this._weather;
	}

	int getContLimit() {
		return this._co2Limit;
	}

	int getMaxSpeed() {
		return this._maxSpeed;
	}

	@Override
	public String toString() {
		return "New Road '" + _id + "'";
	}

}
