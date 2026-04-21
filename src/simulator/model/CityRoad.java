package simulator.model;

public class CityRoad extends Road {

	CityRoad(String id, Junction srcJunc, Junction destJunc, int maxSpeed, int contLimit, int length, Weather weather)
			throws IllegalArgumentException {
		super(id, srcJunc, destJunc, maxSpeed, contLimit, length, weather);
	}

	@Override
	void reduceTotalContamination() {
		int x = 2;
		if (super.getWeather() == Weather.WINDY || super.getWeather() == Weather.STORM) {
			x = 10;
		}
		if (super.getTotalCO2() - x < 0) {
			super._cO2 = 0;
		} else {
			super._cO2 -= x;
		}
	}

	@Override
	void updateSpeedLimit() {
		super._actSpeedLimit = super.getMaxSpeed();
	}

	@Override
	int calculateVehicleSpeed(Vehicle v) {
		int s = super.getSpeedLimit();
		int f = v.getContClass();
		int speed = ((11 - f) * s) / 11;
		return speed;
	}

}
