package simulator.factories;

import org.json.JSONObject;

import simulator.model.DequeuingStrategy;
import simulator.model.Event;
import simulator.model.LightSwitchingStrategy;
import simulator.model.SetStrategiesEvent;

public class SetStrategiesEventBuilder extends Builder<Event> {

	private Factory<LightSwitchingStrategy> _lssFactory;
	private Factory<DequeuingStrategy> _dqsFactory;
	
	public SetStrategiesEventBuilder(Factory<LightSwitchingStrategy> lssFactory, Factory<DequeuingStrategy> dqsFactory) {
		super("set_strategies", "A set strategies class");
		this._dqsFactory = dqsFactory;
		this._lssFactory = lssFactory;
	}

	@Override
	protected void fillInData(JSONObject o) {
		o.put("time", "The time at which the event is executed");
		o.put("id", "The identificator of the Junction that you want to change");
		o.put("lss","The lightSwitchingStrategie that you want to implement");
		o.put("dqs","The dequeuing stretegie you want to implement");
	}

	@Override
	protected Event create_instance(JSONObject data) throws IllegalArgumentException{
		int time = data.getInt("time");
		String id = data.getString("id");
		LightSwitchingStrategy lss = null;
		DequeuingStrategy dqs = null;
		if(data.has("lss")||data.has("dqs")) {
			if(data.has("lss")) lss = this._lssFactory.create_instance(data.getJSONObject("lss"));
			if(data.has("dqs")) dqs = this._dqsFactory.create_instance(data.getJSONObject("dqs"));
		}else {
			throw new IllegalArgumentException("The JSON does not have a satrategy");
		}
		
		return new SetStrategiesEvent(time, id, lss, dqs);
	}
}
