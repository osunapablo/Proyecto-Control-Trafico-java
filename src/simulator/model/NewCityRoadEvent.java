package simulator.model;

public class NewCityRoadEvent extends NewRoadEvent {

	public NewCityRoadEvent(int time, String id, String srcJun, String destJunc, int length, int co2Limit, int maxSpeed,
			Weather weather) {
		super(time, id, srcJun, destJunc, length, co2Limit, maxSpeed, weather);
	}

	@Override
	void execute(RoadMap map) {
		Junction src = map.getJunction(this.getSrc());
		Junction dest = map.getJunction(this.getDest());
		CityRoad cr = new CityRoad(this.getId(), src, dest, this.getMaxSpeed(), this.getContLimit(), this.getLength(),
				this.getWeather());
		map.addRoad(cr);
	}

}
