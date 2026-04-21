package simulator.launcher;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

import javax.swing.SwingUtilities;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;

import simulator.control.Controller;
import simulator.control.CrossLocationObserver;
import simulator.control.SpeedLimitObserver;
import simulator.control.WaitingVehiclesObserver;
import simulator.factories.BalancedLSSBuilder;
import simulator.factories.Builder;
import simulator.factories.BuilderBasedFactory;
import simulator.factories.Factory;
import simulator.model.DequeuingStrategy;
import simulator.model.Event;
import simulator.model.LightSwitchingStrategy;
import simulator.model.TrafficSimulator;
import simulator.view.MainWindow;
import simulator.factories.RoundRobinStrategyBuilder;
import simulator.factories.MostCrowdedStrategyBuilder;
import simulator.factories.MoveAllStrategyBuilder;
import simulator.factories.MoveFirstStrategyBuilder;
import simulator.factories.NewJunctionEventBuilder;
import simulator.factories.NewCityRoadEventBuilder;
import simulator.factories.NewInterCityRoadEventBuilder;
import simulator.factories.NewVehicleEventBuilder;
import simulator.factories.SetWeatherEventBuilder;
import simulator.misc.Pair;
import simulator.factories.SetContClassEventBuilder;
import simulator.factories.CloneVehiclesEventBuilder;
import simulator.factories.SetStrategiesEventBuilder;

public class Main {

	private static String _inFile = null;
	private static String _outFile = null;
	private static Factory<Event> _eventsFactory = null;
	private static int _timeLimit = 10;
	private static String _mode = "gui";
	 private static Pair<String, Integer> _loc = null;

	private static void parseArgs(String[] args) {

		// define the valid command line options
		//
		Options cmdLineOptions = buildOptions();

		// parse the command line as provided in args
		//
		CommandLineParser parser = new DefaultParser();
		try {
			CommandLine line = parser.parse(cmdLineOptions, args);
			parseHelpOption(line, cmdLineOptions);
			parseModeOption(line);
			parseInFileOption(line);
			parseOutFileOption(line);
			parseTickOption(line);
			parseLocation(line);
			// if there are some remaining arguments, then something wrong is
			// provided in the command line!
			//
			String[] remaining = line.getArgs();
			if (remaining.length > 0) {
				String error = "Illegal arguments:";
				for (String o : remaining)
					error += (" " + o);
				throw new ParseException(error);
			}

		} catch (ParseException e) {
			System.err.println(e.getLocalizedMessage());
			System.exit(1);
		}

	}

	private static Options buildOptions() {
		Options cmdLineOptions = new Options();

		cmdLineOptions.addOption(Option.builder("i").longOpt("input").hasArg().desc("Events input file").build());
		cmdLineOptions.addOption(
				Option.builder("o").longOpt("output").hasArg().desc("Output file, where reports are written.").build());
		cmdLineOptions.addOption(Option.builder("h").longOpt("help").desc("Print this message").build());
		cmdLineOptions.addOption(Option.builder("t").longOpt("ticks").hasArg()
				.desc("Ticks to the simulator's main loop (default\n" + "                     value is 10).").build());
		cmdLineOptions.addOption(Option.builder("m").longOpt("mode").hasArg().desc("Program mode").build());
		cmdLineOptions.addOption(Option.builder("l").longOpt("loc").hasArg().desc("...").build());
		return cmdLineOptions;
	}
	
	private static void parseLocation(CommandLine line) throws ParseException {
		 String l = line.getOptionValue("l");
		 if (l != null) {
		 try {
		 int i = l.lastIndexOf(':');
		 _loc = new Pair<>(l.substring(0, i), Integer.parseInt(l.substring(i + 1)));
		 } catch (Exception e) {
		 throw new ParseException("Invalid location: " + l);
		 }
		 }
		 }


	private static void parseHelpOption(CommandLine line, Options cmdLineOptions) {
		if (line.hasOption("h")) {
			HelpFormatter formatter = new HelpFormatter();
			formatter.printHelp(Main.class.getCanonicalName(), cmdLineOptions, true);
			System.exit(0);
		}
	}

	private static void parseInFileOption(CommandLine line) throws ParseException {
		_inFile = line.getOptionValue("i");
		if (_inFile == null && !_mode.equals("gui")) {
			throw new ParseException("An events file is missing");
		}
	}

	private static void parseOutFileOption(CommandLine line) throws ParseException {
		if (!_mode.equals("gui")) {
			_outFile = line.getOptionValue("o");
		}
	}

	private static void parseTickOption(CommandLine line) throws ParseException {
		String t = line.getOptionValue("t");
		if (t != null) {
			_timeLimit = Integer.parseInt(t);
		}
	}

	private static void parseModeOption(CommandLine line) throws ParseException {
		String m = line.getOptionValue("m");
		if (m != null) {
			if (m.equals("gui") || m.equals("console")) {
				_mode = m;
			} else {
				throw new ParseException("Invalid program mode");
			}
		}
	}

	private static void initFactories() {
		List<Builder<LightSwitchingStrategy>> lsbs = new ArrayList<>();
		lsbs.add(new RoundRobinStrategyBuilder());
		lsbs.add(new MostCrowdedStrategyBuilder());
		BalancedLSSBuilder balancedLSSBuilder = new BalancedLSSBuilder();
		lsbs.add(balancedLSSBuilder);
		Factory<LightSwitchingStrategy> lssFactory = new BuilderBasedFactory<>(lsbs);
		balancedLSSBuilder.setFactory(lssFactory);
		

		List<Builder<DequeuingStrategy>> dqbs = new ArrayList<>();
		dqbs.add(new MoveFirstStrategyBuilder());
		dqbs.add(new MoveAllStrategyBuilder());
		Factory<DequeuingStrategy> dqsFactory = new BuilderBasedFactory<>(dqbs);
		
		

		// initialize the events factory
		List<Builder<Event>> ebs = new ArrayList<>();
		ebs.add(new NewJunctionEventBuilder(lssFactory, dqsFactory));
		ebs.add(new NewCityRoadEventBuilder());
		ebs.add(new NewInterCityRoadEventBuilder());
		ebs.add(new NewVehicleEventBuilder());
		ebs.add(new SetWeatherEventBuilder());
		ebs.add(new SetContClassEventBuilder());
		ebs.add(new CloneVehiclesEventBuilder());
		ebs.add(new SetStrategiesEventBuilder(lssFactory, dqsFactory));
		Factory<Event> eventsFactory = new BuilderBasedFactory<>(ebs);
		_eventsFactory = eventsFactory;

	}

	private static void startBatchMode() throws IOException {
		InputStream input = new FileInputStream(_inFile);
		OutputStream outputStream = System.out;
		if (_outFile != null) {
			outputStream = new FileOutputStream(_outFile);
		}
		TrafficSimulator ts = new TrafficSimulator();
		Controller c = new Controller(ts, _eventsFactory);
		c.loadEvents(input);
		input.close();
		WaitingVehiclesObserver wvo = new WaitingVehiclesObserver();
		c.addObserver(wvo);	//Se añade el observador justo antes de la llamada al run
		CrossLocationObserver clo = new CrossLocationObserver(c, _loc);
		SpeedLimitObserver slo = new SpeedLimitObserver();
		c.addObserver(slo);
		c.run(_timeLimit, outputStream);
		slo.printSpeeds();
		clo.printNumberCrossed();
		wvo.printWaitingTicks();
	}

	private static void startGUIMode() throws IOException {
		TrafficSimulator ts = new TrafficSimulator();
		Controller c = new Controller(ts, _eventsFactory);
		if (_inFile != null) {
			InputStream input = new FileInputStream(_inFile);
			c.loadEvents(input);
			input.close();
		}
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				new MainWindow(c);
			}
		});
	}

	private static void start(String[] args) throws IOException {
		initFactories();
		parseArgs(args);
		if (_mode.equals("console")) {
			startBatchMode();
		} else {
			startGUIMode();
		}
	}

	// example command lines:
	//
	// -i resources/examples/ex1.json
	// -i resources/examples/ex1.json -t 300
	// -i resources/examples/ex1.json -o resources/tmp/ex1.out.json
	// --help

	public static void main(String[] args) {
		try {
			start(args);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
