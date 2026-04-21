package simulator.model;

import java.util.List;

import simulator.misc.Pair;

public class SetContClassEvent extends Event {

	private List<Pair<String, Integer>> _cs;	//(id_vehicle, contClass)

	public SetContClassEvent(int time, List<Pair<String, Integer>> cs) throws IllegalArgumentException {
		super(time);
		if (cs != null) {
			this._cs = cs;
		} else {
			throw new IllegalArgumentException("Illegal argument in SetContClassEvent construct");
		}
	}

	@Override
	void execute(RoadMap map) throws IllegalArgumentException {
		for (Pair<String, Integer> p : this._cs) {
			Vehicle v = map.getVehicle(p.getFirst());
			if (v != null) {
				v.setContClass(p.getSecond());
			} else {
				throw new IllegalArgumentException("Illegal argument in execute");
			}
		}

	}
	
	@Override
	public String toString() {
		String s = "Change CO2 class [(" + _cs.get(0).getFirst()+","+_cs.get(0).getSecond()+")";
		for(int i = 1;i<_cs.size();++i) {
			s += ", (" + _cs.get(i).getFirst()+","+_cs.get(i).getSecond()+")";
		}
		s += "]";
		return s;
	}

}
