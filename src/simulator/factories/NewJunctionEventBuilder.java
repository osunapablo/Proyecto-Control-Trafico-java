package simulator.factories;

import org.json.JSONArray;
import org.json.JSONObject;

import simulator.model.DequeuingStrategy;
import simulator.model.Event;
import simulator.model.LightSwitchingStrategy;
import simulator.model.NewJunctionEvent;

public class NewJunctionEventBuilder extends Builder<Event> {

	private Factory<LightSwitchingStrategy> _lssFactory;
	private Factory<DequeuingStrategy> _dqsFactory;

	public NewJunctionEventBuilder(Factory<LightSwitchingStrategy> lssFactory, Factory<DequeuingStrategy> dqsFactory) {
		super("new_junction", "A new junction");
		this._lssFactory = lssFactory;
		this._dqsFactory = dqsFactory;
	}

	@Override
	protected void fillInData(JSONObject o) {
		o.put("time", "The time at which the event is executed");
		o.put("coor", "The junction's coordinates");
		o.put("id", "Junction's id");
		o.put("ls_strategy", "Junction's light switching strategy");
		o.put("dq_strategy", "Junction's dequeing strategy");
	}

	@Override
	protected Event create_instance(JSONObject data) {
		int time = data.getInt("time");
		String id = data.getString("id");
		JSONArray aux = data.getJSONArray("coor");
		int xCoor = aux.getInt(0);
		int yCoor = aux.getInt(1);
		LightSwitchingStrategy lss = this._lssFactory.create_instance(data.getJSONObject("ls_strategy"));
		DequeuingStrategy dqs = this._dqsFactory.create_instance(data.getJSONObject("dq_strategy"));
		return new NewJunctionEvent(time, id, lss, dqs, xCoor, yCoor);
	}

}
