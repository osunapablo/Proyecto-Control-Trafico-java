package simulator.model;

import java.util.List;

import simulator.misc.Pair;

public class SetWeatherEvent extends Event {

	private List<Pair<String, Weather>> _ws;	//(id_carretera, tiempo)

	public SetWeatherEvent(int time, List<Pair<String, Weather>> ws) throws IllegalArgumentException {
		super(time);
		if (ws != null) {
			this._ws = ws;
		} else {
			throw new IllegalArgumentException("Illegal argument in SetWeatherEvent construct");
		}
	}

	@Override
	void execute(RoadMap map) throws IllegalArgumentException {
		for (Pair<String, Weather> p : this._ws) {
			Road r = map.getRoad(p.getFirst());
			if (r != null) {
				r.setWeather(p.getSecond());
			} else {
				throw new IllegalArgumentException("Illegal argument in execute");
			}
		}

	}
	
	
	@Override
	public String toString() {
		String s = "Change weather [(" + _ws.get(0).getFirst()+","+_ws.get(0).getSecond().name()+")";
		for(int i=1;i<_ws.size();++i) {
			s += ", (" + _ws.get(i).getFirst()+","+_ws.get(i).getSecond().name()+")";
		}
		s += "]";
		return s;
	}
}
