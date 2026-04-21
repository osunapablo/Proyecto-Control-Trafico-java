package simulator.view;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.Collection;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import simulator.control.Controller;
import simulator.model.Event;
import simulator.model.RoadMap;
import simulator.model.TrafficSimObserver;

public class StatusBar extends JPanel implements TrafficSimObserver {
	
	private static final long serialVersionUID = 1L;
	
	private Controller _ctrl;
	private JLabel _time;
	private JLabel _eventAdded;
	
	public StatusBar(Controller ctrl) {
		_ctrl = ctrl;
		initGUI();
		_ctrl.addObserver(this);
	}
	
	private void initGUI() {
		this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
		
		JPanel time = new JPanel(new FlowLayout(FlowLayout.LEFT,5,5));	//Usa un flow para que deje espacio entre los dos
		this.add(time);
		this._time = new JLabel("Time: 0");
		time.add(this._time);
		JPanel event = new JPanel(new FlowLayout(FlowLayout.LEFT,5,5));
		this.add(event);
		this._eventAdded = new JLabel();
	    _eventAdded.setText("No event added");
		event.add(this._eventAdded);
		
		this.add(Box.createRigidArea(new Dimension(700,0)));	//Usa el area rígida para empujar por la izquierada los flows y obligar a que se pegue un poco
	}
	
	@Override
	public void onAdvance(RoadMap map, Collection<Event> events, int time) {
		this._time.setText("Time: "+time);
	}

	@Override
	public void onEventAdded(RoadMap map, Collection<Event> events, Event e, int time) {
		this._time.setText("Time: "+time);
		this._eventAdded.setText("Event added ("+e.toString()+")");
	}

	@Override
	public void onReset(RoadMap map, Collection<Event> events, int time) {
		this._time.setText("Time: "+time);

	}

	@Override
	public void onRegister(RoadMap map, Collection<Event> events, int time) {
		this._time.setText("Time: "+time);

	}

}
