package simulator.view;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JToolBar;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

import simulator.control.Controller;
import simulator.misc.Pair;
import simulator.model.Event;
import simulator.model.NewVehicleEvent;
import simulator.model.RoadMap;
import simulator.model.SetContClassEvent;
import simulator.model.SetWeatherEvent;
import simulator.model.TrafficSimObserver;
import simulator.model.Weather;

public class ControlPanel extends JPanel implements TrafficSimObserver {

	private static final long serialVersionUID = 1L;

	private Controller _ctrl;
	private JButton _load;
	private JButton _changeClass;
	private JButton _changeWeather;
	private JButton _run;
	private JButton _stop;
	private JButton _exit;
	private JButton _monkey;
	private JButton _cost;
	private JButton _addVehicle;
	private JSpinner _ticks;
	private JFileChooser _fileChooser;
	
	private AddVehicleDialog _addVehicleDialog;
	private ChangeCO2ClassDialog _changeCO2Dialog;
	private ChangeWeatherDialog _changeWDialog;
	private MonkeyDialog _monkeyDialog;
	private ImagenDialog _imagenDialog;
	private CostDialog _costDialog;
	private JToolBar _bar1;
	private MainWindow _mainWind;
	

	private boolean _stopped;
	
	private RoadMap _map;
	private int _time;

	public ControlPanel(Controller ctrl, MainWindow mainWind) {
		this._ctrl = ctrl;
		this._mainWind = mainWind;	//Creo q no rompo encapsulación pasando la ventana principal hasta abajo 
		this._stopped = true;
		this._fileChooser = new JFileChooser();
		File ini = new File("C:\\Users\\34674\\eclipse-workspace\\proyectoParaExamen\\resources\\examples"); // Quitarlo: "C:\\Users\\34674\\eclipse-workspace\\proyectoParaExamen\\resources\\examples"
		_fileChooser.setCurrentDirectory(ini);
		this._changeCO2Dialog = new ChangeCO2ClassDialog();	//MUY IMPORTANTE inicializar los diálogos
		this._changeWDialog = new ChangeWeatherDialog();
		this._monkeyDialog = new MonkeyDialog();
		this._imagenDialog = new ImagenDialog();
		this._costDialog = new CostDialog(_ctrl);
		this._addVehicleDialog = new AddVehicleDialog();
		initGUI();
		ctrl.addObserver(this);
	}

	private void initGUI() {
		this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
		
		this._bar1 = new JToolBar();
		this._bar1.setFloatable(false);
		this.add(this._bar1);

		
		this._load = new JButton();
		this._load.setToolTipText("Load a file");
		this._load.addActionListener(new LoadListener());
		this._load.setIcon(new ImageIcon("resources/icons/open.png"));
		this._bar1.add(this._load);
		
		this._bar1.addSeparator();

		this._changeClass = new JButton();
		this._changeClass.setToolTipText("Changes contamination class of a vehicle");
		this._changeClass.addActionListener(new ChangeClassListener());
		this._changeClass.setIcon(new ImageIcon("resources/icons/co2class.png"));
		this._bar1.add(this._changeClass);
		this._changeWeather = new JButton();
		this._changeWeather.setToolTipText("Changes the weather of a road");
		this._changeWeather.addActionListener(new ChangeWeatherListener());
		this._changeWeather.setIcon(new ImageIcon("resources/icons/weather.png"));
		this._bar1.add(this._changeWeather);

		this._bar1.addSeparator();
		
		this._run = new JButton();
		this._run.setToolTipText("Runs the simulation for selected ticks");
		this._run.addActionListener(new RunListener());
		this._run.setIcon(new ImageIcon("resources/icons/run.png"));
		this._bar1.add(this._run);
		this._stop = new JButton();
		this._stop.setToolTipText("Stops current ongoing simulation");
		this._stop.addActionListener(new StopListener());
		this._stop.setIcon(new ImageIcon("resources/icons/stop.png"));
		this._bar1.add(this._stop);
		
		this._bar1.addSeparator();
		this._monkey = new JButton();
		this._monkey.setToolTipText("Monkey Alarm");
		this._monkey.addActionListener(new MonkeyListener());
		this._monkey.setIcon(new ImageIcon("resources/icons/monkey.png"));
		this._bar1.add(_monkey);
		
		this._cost = new JButton();
		this._cost.setToolTipText("Calculates vehicles Cost");
		this._cost.addActionListener(new CostListener());
		this._cost.setIcon(new ImageIcon("resources/icons/cost.jpg"));
		this._bar1.add(_cost);
		this._addVehicle = new JButton();
		this._addVehicle.setToolTipText("Add a new vehicle");
		this._addVehicle.addActionListener(new AddVehicleListener());
		this._addVehicle.setIcon(new ImageIcon("resources/icons/car_front.png"));
		this._bar1.add(this._addVehicle);		
		
		this._bar1.addSeparator();
		
		this._bar1.add(new JLabel("Ticks: "));
		this._ticks = new JSpinner(new SpinnerNumberModel(10, 1, 10000, 1));
		this._ticks.setMaximumSize(new Dimension(80, 40));
		this._ticks.setMinimumSize(new Dimension(80, 40));
		this._ticks.setPreferredSize(new Dimension(80, 40));
		this._bar1.add(this._ticks);

		this._bar1.add(Box.createHorizontalGlue());

		this._bar1.addSeparator();
		this._exit = new JButton();
		this._exit.setToolTipText("Exits simulator");
		this._exit.addActionListener(new ExitListener());
		this._exit.setIcon(new ImageIcon("resources/icons/exit.png"));
		this._bar1.add(this._exit);
	}

	class LoadListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent arg0) {
			int v = _fileChooser.showOpenDialog(null);
			if (v == JFileChooser.APPROVE_OPTION) {
				File file = _fileChooser.getSelectedFile();
				try {
					FileInputStream inputStream = new FileInputStream(file);
					_ctrl.reset();
					_ctrl.loadEvents(inputStream);
				} catch (IOException | IllegalArgumentException e) {
					JOptionPane.showMessageDialog(null,
							"Error: Either the file doesn´t exist or contains illegal arguments", "ERROR",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}

	class ChangeClassListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent arg0) {
			if (!_map.getVehilces().isEmpty()) {
				int n = _changeCO2Dialog.open(_map.getVehilces(), _mainWind);
				if (n == 1) {
					List<Pair<String, Integer>> cs = new ArrayList<Pair<String, Integer>>();
					Pair<String, Integer> pair = new Pair<>(_changeCO2Dialog.getSelectedVehicle(),
							_changeCO2Dialog.getSelectedClass());
					cs.add(pair);
					SetContClassEvent e = new SetContClassEvent(_changeCO2Dialog.getSelectedTick() + _time, cs);
					_ctrl.addEvent(e);
				}
			}
		}
	}

	class ChangeWeatherListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent arg0) {
			if (!_map.getRoads().isEmpty()) {
				int n = _changeWDialog.open(_map.getRoads(), _mainWind);
				if (n == 1) {
					List<Pair<String, Weather>> ws = new ArrayList<Pair<String, Weather>>();
					Pair<String, Weather> pair = new Pair<>(_changeWDialog.getSelectedRoad(),
							Weather.valueOf(_changeWDialog.getSelectedWeather()));
					ws.add(pair);
					SetWeatherEvent e = new SetWeatherEvent(_changeWDialog.getSelectedTick() + _time, ws);
					_ctrl.addEvent(e);
				}
			}
		}
	}

	class RunListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent arg0) {
			_stopped = false;
			
			setEnableToolBars(_stopped);
			run_sim((Integer) _ticks.getValue()); // Integer cast is made because getValue() method of JSpinner returns
			// an object
		}
	}

	class StopListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent arg0) {
			_stopped = true;
			setEnableToolBars(_stopped);
		}
	}

	class ExitListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent arg0) {
			Object[] options = { "Exit", "Cancel" };
			int op = JOptionPane.showOptionDialog(null, "Exit simulator ?", "Possible Options",
					JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null, options, options[1]);
			if (op == JOptionPane.YES_OPTION) {
				System.exit(0);
			}
		}
	}
	
	class MonkeyListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent arg0) {
			
			int n = _monkeyDialog.open(_mainWind);
			if(n==1) {
				String leyend= _monkeyDialog.getLeyendName();
				String rival = _monkeyDialog.getRivalName();
				//if(leyend.equals("MonoLeyenda") && rival.equals("MonoRival")) {
				try {
					int leyendaPoints = _monkeyDialog.getSelectedLeyendForce();
					int rivalPoints = _monkeyDialog.getSelectedRivalForce();
					if(leyendaPoints > rivalPoints) {
						_imagenDialog.open(_mainWind, leyendaPoints, "resources/icons/"+leyend+".jpg");  
					}else {
						if(leyendaPoints < rivalPoints) {
							
							_imagenDialog.open(_mainWind, rivalPoints, "resources/icons/"+rival+".jpg");
						}
						else {
							_imagenDialog.open(_mainWind, -1, "resources/icons/empate.jpg");
						}
					}
					
				} catch (IllegalArgumentException e) {
					JOptionPane.showMessageDialog(null,
							"Error: Either the leyend or the rival doesn´t exist", "ERROR",
							JOptionPane.ERROR_MESSAGE);
				}
				
			}
		}
		
	}
	
	class CostListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent arg0) {
			if (!_map.getVehilces().isEmpty()) {
				_costDialog.open(_map.getVehilces(), _mainWind);
			}
			else {
				JOptionPane.showMessageDialog(null,
						"No hay vehículos cargados en la simulación.", "Información",
						JOptionPane.INFORMATION_MESSAGE);
			}
		}
	}
	
	class AddVehicleListener implements ActionListener {
		@Override
		public void actionPerformed(ActionEvent arg0) {
			if (!_map.getRoads().isEmpty()) {
				int n = _addVehicleDialog.open(_mainWind);
				if (n == 1) {
					int time = _addVehicleDialog.getSelectedTick() + _time;
					String id = _addVehicleDialog.getIdentifier();
					String itString = _addVehicleDialog.getItinerary();
					if(id.isEmpty() || itString.isEmpty()) {
						JOptionPane.showMessageDialog(null,
								"Error: Identifier or Itinerary textfield is not covered", "ERROR",
								JOptionPane.ERROR_MESSAGE);
					}
					else {
						int maxS = _addVehicleDialog.getSelectedmaxS();
						int co2 = _addVehicleDialog.getSelectedco2();
						
						List<String> it = Arrays.asList(itString.split("\\s*,\\s*"));
						NewVehicleEvent e = new NewVehicleEvent(time, id, maxS, co2, it);
						_ctrl.addEvent(e);
					}
				}
			}
		}
	}
	
	private void run_sim(int n) {
		if (n > 0 && !_stopped) {
			try {
				_ctrl.run(1);
				Thread.sleep(75);
				SwingUtilities.invokeLater(() -> run_sim(n - 1));
			} catch (Exception e) {
				JOptionPane.showMessageDialog(null, "An error ocurred while running the simulation", "ERROR",
						JOptionPane.ERROR_MESSAGE);
				_stopped = true;
				setEnableToolBars(_stopped);
			}
		} else {
			_stopped = true;
			setEnableToolBars(_stopped);
		}
	}

	private void setEnableToolBars(boolean bool) { // Stop button has to work so no disabling the 1st tool bar
		
		this._load.setEnabled(bool);
		this._changeClass.setEnabled(bool);
		this._changeWeather.setEnabled(bool);
		this._monkey.setEnabled(bool);
		this._run.setEnabled(bool);
		this._ticks.setEnabled(bool);
		this._addVehicle.setEnabled(bool);
		this._exit.setEnabled(bool); // Because I modified button behavior with action listeners I need to manually
		// disable buttons
	}

	public void update(RoadMap map, int time) {
		SwingUtilities.invokeLater(() -> {
			_map = map;
			_time = time;
		});
	}

	@Override
	public void onAdvance(RoadMap map, Collection<Event> events, int time) {
		update(map, time);
		
	}

	@Override
	public void onEventAdded(RoadMap map, Collection<Event> events, Event e, int time) {
		update(map, time);
	}

	@Override
	public void onReset(RoadMap map, Collection<Event> events, int time) {
		update(map, time);
	}

	@Override
	public void onRegister(RoadMap map, Collection<Event> events, int time) {
		update(map, time);
	}

}
