package simulator.factories;

import org.json.JSONObject;
import simulator.model.LightSwitchingStrategy;
import simulator.model.RoundRobinStrategy;

public class RoundRobinStrategyBuilder extends Builder<LightSwitchingStrategy> {

	public RoundRobinStrategyBuilder() {
		super("round_robin_lss", "A round robin strategy");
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
		return new RoundRobinStrategy(timeslot);
	}

}
