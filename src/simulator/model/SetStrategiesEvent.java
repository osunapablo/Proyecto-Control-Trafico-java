package simulator.model;

public class SetStrategiesEvent extends Event {

	private String _id; //Id de Junction
	private LightSwitchingStrategy _lss;
	private DequeuingStrategy _dqs;

	public SetStrategiesEvent(int time, String id, LightSwitchingStrategy lss, DequeuingStrategy dqs) throws IllegalArgumentException {
		super(time);
		if (id != null) {
			this._id = id;
			this._dqs = dqs;
			this._lss = lss;
		} else {
			throw new IllegalArgumentException("Illegal argument in SetStrategiesEvent construct");
		}
	}

	@Override
	void execute(RoadMap map) throws IllegalArgumentException {
		
			Junction j = map.getJunction(this._id);
			if (j != null) {
				if(_dqs!=null) j.set_dqs(_dqs);
				if(_lss!=null) j.set_lss(_lss);
			} else {
				throw new IllegalArgumentException("Illegal argument in execute");
			}
		

	}
	
	@Override
	public String toString() {
		String s = "set_strategies"+_id;
		return s;
	}

}
