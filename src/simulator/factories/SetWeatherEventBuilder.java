package simulator.factories;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import simulator.misc.Pair;
import simulator.model.Event;
import simulator.model.SetWeatherEvent;
import simulator.model.Weather;

public class SetWeatherEventBuilder extends Builder<Event> {

	public SetWeatherEventBuilder() {
		super("set_weather", "A set weather");
	}

	@Override
	protected void fillInData(JSONObject o) {
		o.put("time", "The time at which the event is executed");
		o.put("info", "Weather forecast of each road");
	}

	@Override
	protected Event create_instance(JSONObject data) {
		int time = data.getInt("time");
		JSONArray aux = data.getJSONArray("info");
		List<Pair<String, Weather>> ws = new ArrayList<>();
		for (int i = 0; i < aux.length(); ++i) {
			String road = aux.getJSONObject(i).getString("road");
			Weather weather = Weather.valueOf(aux.getJSONObject(i).getString("weather"));
			Pair<String, Weather> p = new Pair<String, Weather>(road, weather);
			ws.add(p);
		}
		return new SetWeatherEvent(time, ws);
	}
}
