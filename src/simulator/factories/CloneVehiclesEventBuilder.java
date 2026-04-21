package simulator.factories;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import simulator.model.CloneVehiclesEvent;
import simulator.model.Event;

public class CloneVehiclesEventBuilder extends Builder<Event> {

	public CloneVehiclesEventBuilder() {
		super("clone_vehicles", "Clones vehicles");
	}

	@Override
	protected void fillInData(JSONObject o) {
		o.put("time", "The time at which the event is executed");
		o.put("ids", "The id of the vehicles that should be cloned");
		}

	@Override
	protected Event create_instance(JSONObject data) {
		int time = data.getInt("time");
		JSONArray aux = data.getJSONArray("ids");
		List<String> idList = new ArrayList<String>();
		for (int i = 0; i < aux.length(); ++i) {
			idList.add(aux.getString(i));
		}

		return new CloneVehiclesEvent(time, idList);
	}
	
}
