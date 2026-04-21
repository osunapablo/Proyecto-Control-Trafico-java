package simulator.factories;

import org.json.JSONObject;
import simulator.model.LightSwitchingStrategy;
import simulator.model.MostCrowdedStrategy;

public class MostCrowdedStrategyBuilder extends Builder<LightSwitchingStrategy> {

	public MostCrowdedStrategyBuilder() {
		super("most_crowded_lss", "A most crowded strategy");
	}

	@Override
	protected void fillInData(JSONObject o) {
		o.put("timeslot", "The timeslot");
	}

	@Override
	protected LightSwitchingStrategy create_instance(JSONObject data) {
		int timeslot = 1;
		if (data.has("timeslot")) {
			timeslot = data.getInt("timeslot");
		}
		return new MostCrowdedStrategy(timeslot);
	}
}
