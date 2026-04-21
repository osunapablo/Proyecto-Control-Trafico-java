package simulator.model;

public class InterCityRoad extends Road {

	InterCityRoad(String id, Junction srcJunc, Junction destJunc, int maxSpeed, int contLimit, int length,
			Weather weather) throws IllegalArgumentException {
		super(id, srcJunc, destJunc, maxSpeed, contLimit, length, weather);
	}

	@Override
	void reduceTotalContamination() {
		int tc = super._cO2;
		int x = 0;
		if (super.getWeather() == Weather.SUNNY) {
			x = 2;
		} else if (super.getWeather() == Weather.CLOUDY) {
			x = 3;
		} else if (super.getWeather() == Weather.RAINY) {
			x = 10;
		} else if (super.getWeather() == Weather.WINDY) {
			x = 15;
		} else {
			x = 20;
		}
		super._cO2 = ((100 - x) * tc) / 100;
	}

	@Override
	void updateSpeedLimit() {
		if (super.getTotalCO2() > super.getContLimit()) {
			super._actSpeedLimit = super.getMaxSpeed() / 2;
		} else {
			super._actSpeedLimit = super.getMaxSpeed();
		}
	}

	@Override
	int calculateVehicleSpeed(Vehicle v) {
		int speed = super.getSpeedLimit();
		if (super.getWeather() == Weather.STORM) {
			speed = (super.getSpeedLimit() * 8) / 10;
		}
		return speed;
	}

}
