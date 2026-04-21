package simulator.factories;

import org.json.JSONObject;

import simulator.model.BalancedLSS;
import simulator.model.LightSwitchingStrategy;

public class BalancedLSSBuilder extends Builder<LightSwitchingStrategy> {

	private Factory<LightSwitchingStrategy> _lssFactory;

	public BalancedLSSBuilder() {
		super("balanced_lss", "A balanced strategy");
	}

	@Override
	protected void fillInData(JSONObject o) {
		o.put("N", "Parameter of diference");
		o.put("ls1", "First LightSwitchingStrategy");
		o.put("ls2", "Second LightSwitchingStrategy");
	}

	@Override
	protected LightSwitchingStrategy create_instance(JSONObject data) {
		int n = 1;
		if (data.has("N")) {
			n = data.getInt("N");
		}
		LightSwitchingStrategy ls1 = this._lssFactory.create_instance(data.getJSONObject("ls1"));
		LightSwitchingStrategy ls2 = this._lssFactory.create_instance(data.getJSONObject("ls2"));
		return new BalancedLSS(n, ls1, ls2);
	}

	public void setFactory(Factory<LightSwitchingStrategy> lssFactory) {
		this._lssFactory = lssFactory;
	}

}
