package simulator.model;

import java.util.List;

public class BalancedLSS implements LightSwitchingStrategy {

	private int _n;
	private LightSwitchingStrategy _ls1;
	private LightSwitchingStrategy _ls2;

	public BalancedLSS(int n, LightSwitchingStrategy ls1, LightSwitchingStrategy ls2) {
		this._n = n;
		this._ls1 = ls1;
		this._ls2 = ls2;
	}

	@Override
	public int chooseNextGreen(List<Road> roads, List<List<Vehicle>> qs, int currGreen, int lastSwitchingTime,
			int currTime) {
		if (roads.isEmpty()) {
			return -1;
		} else {
			int max=0;
			int min= Integer.MAX_VALUE;
			for(List<Vehicle> q : qs) {	//Me gustaría hacerlo con un while pero no se quemo hacer un while each
										//Otra es meterle un break pero no lo veo necesario
				if(q.size()!=0) {
					if(q.size()>max) max = q.size();
					if(q.size()<min) min = q.size();
				}
			}
			if(max - min > _n) {
				return _ls2.chooseNextGreen(roads, qs, currGreen, lastSwitchingTime, currTime);
			}else {
				return _ls1.chooseNextGreen(roads, qs, currGreen, lastSwitchingTime, currTime);
			}
		}
	}

}
