package simulator.factories;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import simulator.misc.Pair;
import simulator.model.Event;
import simulator.model.SetContClassEvent;

public class SetContClassEventBuilder extends Builder<Event> {

	public SetContClassEventBuilder() {
		super("set_cont_class", "A set cont class");
	}

	@Override
	protected void fillInData(JSONObject o) {
		o.put("time", "The time at which the event is executed");
		o.put("info", "Contamination class for every vehicle");
	}

	@Override
	protected Event create_instance(JSONObject data) {
		int time = data.getInt("time");
		JSONArray aux = data.getJSONArray("info");
		List<Pair<String, Integer>> cs = new ArrayList<>();
		for (int i = 0; i < aux.length(); ++i) {
			String vehicle = aux.getJSONObject(i).getString("vehicle");
			Integer clas = aux.getJSONObject(i).getInt("class");
			Pair<String, Integer> p = new Pair<String, Integer>(vehicle, clas);
			cs.add(p);
		}
		return new SetContClassEvent(time, cs);
	}
}
