package simulator.model;

import java.util.List;

public class MostCrowdedStrategy implements LightSwitchingStrategy {

	private int timeSlot;

	public MostCrowdedStrategy(int timeSlot) {
		this.timeSlot = timeSlot;
	}

	@Override
	public int chooseNextGreen(List<Road> roads, List<List<Vehicle>> qs, int currGreen, int lastSwitchingTime,
			int currTime) {
		if (roads.isEmpty()) {
			return -1;
		} else if (currGreen == -1) {
			int iMax = 0;
			for (int i = 1; i < qs.size(); ++i) {
				if (qs.get(i).size() > qs.get(iMax).size()) {
					iMax = i;
				}
			}
			return iMax;
		} else if (currTime - lastSwitchingTime < this.timeSlot) {
			return currGreen;
		} else {
			int iMax = (currGreen + 1) % roads.size();
			for (int i = 0; i < roads.size(); ++i) {
				int index = (currGreen + 1 + i) % roads.size();	//Para que haga un for redondo ya q currGreen puede estar en el medio
				if (qs.get(index).size() > qs.get(iMax).size()) {
					iMax = index;
				}
			}
			return iMax;
		}
	}

}
