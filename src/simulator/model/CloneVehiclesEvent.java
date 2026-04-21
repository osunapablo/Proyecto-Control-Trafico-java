package simulator.model;

import java.util.ArrayList;
import java.util.List;

public class CloneVehiclesEvent extends Event {

	private List<String>_vehicleList;
	
	public CloneVehiclesEvent(int time, List<String> vehicleList) {
		super(time);
		this._vehicleList = vehicleList;	//En teoría ni hace falta comprobar que no esté vacía
	}

	@Override
	void execute(RoadMap map) throws IllegalArgumentException{
		
		for (String s :this._vehicleList) {
			Vehicle v = map.getVehicle(s);
			if(v!=null) {
				String id = v.getId()+"_clone";
				if(map.getVehicle(id) == null) {	//Para comprobar si hay un clon busca en el mapa con el nombre que tendría el clon
					
					int maxSpeed = v.getMaxSpeed();
					int contClass = v.getContClass();
					List<Junction> it = new ArrayList<Junction>(v.getItinerary());
					Vehicle vc = new Vehicle(id, maxSpeed, contClass, it);
					map.addVehicle(vc);
					
					vc.moveToNextRoad();//No se si realmente hace falta
				}else {
					throw new IllegalArgumentException("Illegal argument in execute: vehicle is already cloned");
				}
			}else {
				throw new IllegalArgumentException("Illegal argument in execute: vehicle not found");
			}
		}
		
	}

	@Override
	public String toString() {
		return "Clone Vehicles " + this._vehicleList;
	}

}
