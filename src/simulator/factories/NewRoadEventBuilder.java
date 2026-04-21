package simulator.factories;

import org.json.JSONObject;

import simulator.model.Event;

public abstract class NewRoadEventBuilder extends Builder<Event> {

	public NewRoadEventBuilder(String typeTag, String desc) {
		super(typeTag, desc);
	}

	@Override
	protected void fillInData(JSONObject o) {
		o.put("time", "The time at which the event is executed");
		o.put("id", "Road id");
		o.put("src", "Source junction id");
		o.put("dest", "Destination junction id");
		o.put("length", "Road's length");
		o.put("co2limit", "Max contamination of the road");
		o.put("maxspeed", "Max speed permited in the road");
		o.put("weather", "Road's weather");
	}

	@Override
	protected abstract Event create_instance(JSONObject data);

}
