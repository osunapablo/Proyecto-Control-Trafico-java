package simulator.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.io.File;
import java.io.IOException;
import java.util.Collection;

import javax.imageio.ImageIO;
import javax.swing.JComponent;
import javax.swing.SwingUtilities;

import simulator.control.Controller;
import simulator.model.Event;
import simulator.model.Road;
import simulator.model.RoadMap;
import simulator.model.TrafficSimObserver;
import simulator.model.Vehicle;
import simulator.model.Weather;

public class MapByRoadComponent extends JComponent implements TrafficSimObserver {

	private static final long serialVersionUID = 1L;

	private static final int _JRADIUS = 10;

	private static final Color _BG_COLOR = Color.WHITE;
	private static final Color _JUNCTION_COLOR = Color.BLUE;
	private static final Color _JUNCTION_LABEL_COLOR = new Color(200, 100, 0);
	private static final Color _GREEN_LIGHT_COLOR = Color.GREEN;
	private static final Color _RED_LIGHT_COLOR = Color.RED;

	private RoadMap _map;

	private Image _car;
	private Image _sun;
	private Image _storm;
	private Image _wind;
	private Image _cloud;
	private Image _rain;
	private Image _cont0;
	private Image _cont1;
	private Image _cont2;
	private Image _cont3;
	private Image _cont4;
	private Image _cont5;

	MapByRoadComponent(Controller ctrl){
		setPreferredSize(new Dimension (300, 200));
		initGUI();
		ctrl.addObserver(this);
	}

	private void initGUI() {
		_car = loadImage("car.png");
		_sun = loadImage("sun.png");
		_storm = loadImage("storm.png");
		_wind = loadImage("wind.png");
		_cloud = loadImage("cloud.png");
		_rain = loadImage("rain.png");
		_cont0 = loadImage("cont_0.png");
		_cont1 = loadImage("cont_1.png");
		_cont2 = loadImage("cont_2.png");
		_cont3 = loadImage("cont_3.png");
		_cont4 = loadImage("cont_4.png");
		_cont5 = loadImage("cont_5.png");

	}

	private Image loadImage(String img) {
		Image i = null;
		try {
			return ImageIO.read(new File("resources/icons/" + img));
		} catch (IOException e) {
		}
		return i;
	}

	public void paintComponent(Graphics graphics) {
		super.paintComponent(graphics);
		Graphics2D g = (Graphics2D) graphics;
		g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

		// clear with a background color
		g.setColor(_BG_COLOR);
		g.clearRect(0, 0, getWidth(), getHeight());

		if (_map == null || _map.getJunctions().size() == 0) {
			g.setColor(Color.red);
			g.drawString("No map yet!", getWidth() / 2 - 50, getHeight() / 2);
		} else {
			drawMap(g);
		}
	}

	private void drawMap(Graphics g) {
		for (Road r : _map.getRoads()) {

			int x1 = 50;
			int y = (_map.getRoads().indexOf(r)+1)*50;
			int x2 = getWidth()-100;
			
			g.setColor(Color.black);
			
			g.drawLine(x1, y, x2, y);

			g.setColor(_JUNCTION_COLOR);
			g.fillOval(x1 - _JRADIUS / 2, y - _JRADIUS / 2, _JRADIUS, _JRADIUS);

			Color juncColor = _RED_LIGHT_COLOR;
			int idx = r.getDest().getGreenLightIndex();
			if (idx != -1 && r.equals(r.getDest().getInRoads().get(idx))) {
				juncColor = _GREEN_LIGHT_COLOR;
			}

			g.setColor(juncColor);
			g.fillOval(x2 - _JRADIUS / 2, y - _JRADIUS / 2, _JRADIUS, _JRADIUS);

			// draw the junction's identifier at (x,y)
			g.setColor(_JUNCTION_LABEL_COLOR);
			g.drawString(r.getSrc().getId(), x1, y - 10);
			g.drawString(r.getDest().getId(), x2, y - 10);

			
			for(Vehicle v : r.getVehicles()) {
				int A = v.getLocation();
				int B = r.getLength();
				int x = x1 + (int) ((x2 - x1) * ((double) A / (double) B));
				
				int vLabelColor = (int) (25.0 * (10.0 - (double) v.getContClass()));
				g.setColor(new Color(0, vLabelColor, 0));

				// draw an image of a car (with circle as background) and it identifier
				g.drawImage(_car, x, y - 6, 16, 16, this);
				g.drawString(v.getId(), x, y - 8);
			}
			
			g.setColor(Color.black);
			g.drawString(r.getId(), 25, y);
			
			Image weather = _sun;
			
			if(r.getWeather() == Weather.CLOUDY) {
				weather = _cloud;
			}else if(r.getWeather() == Weather.RAINY) {
				weather = _rain;
			}else if (r.getWeather() == Weather.STORM) {
				weather = _storm;
			}else if (r.getWeather() == Weather.WINDY) {
				weather = _wind;
			}
			g.drawImage(weather, x2 + 15, y -16, 32, 32, this);
			
			int A = r.getTotalCO2();
			int B = r.getContLimit();
			int C = (int) Math.floor(Math.min((double) A/(1.0 + (double) B),1.0) / 0.19);
			
			Image cont = _cont0;
			
			if(C == 1) {
				cont = _cont1;
			}else if (C == 2) {
				cont = _cont2;
			}else if (C == 3) {
				cont = _cont3;
			}else if (C == 4) {
				cont = _cont4;
			}else if (C == 5) {
				cont = _cont5;
			}
			
			g.drawImage(cont, x2 + 50, y -16, 32, 32, this);

		}
	}

	public void update(RoadMap map) {
		SwingUtilities.invokeLater(() -> {
			_map = map;
			repaint();
		});
	}

	@Override
	public void onAdvance(RoadMap map, Collection<Event> events, int time) {
		update(map);

	}

	@Override
	public void onEventAdded(RoadMap map, Collection<Event> events, Event e, int time) {
		update(map);

	}

	@Override
	public void onReset(RoadMap map, Collection<Event> events, int time) {
		update(map);

	}

	@Override
	public void onRegister(RoadMap map, Collection<Event> events, int time) {
		update(map);

	}

}
