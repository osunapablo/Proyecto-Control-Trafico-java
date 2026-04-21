package simulator.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

import simulator.control.Controller;

public class MainWindow extends JFrame {

	private static final long serialVersionUID = 1L;
	
	private Controller _ctrl;

	public MainWindow(Controller ctrl) {
		super("Traffic Simulator");
		_ctrl = ctrl;
		initGUI();
	}

	private void initGUI() {
		JPanel mainPanel = new JPanel(new BorderLayout());
		this.setContentPane(mainPanel);

		mainPanel.add(new ControlPanel(_ctrl, this), BorderLayout.PAGE_START);
		mainPanel.add(new StatusBar(_ctrl), BorderLayout.PAGE_END);
		
		JPanel viewsPanel = new JPanel(new GridLayout(1, 2));	//(numFilas, numColumnas) El grid te separa en casillas iguales en funcion del tamaño del total
		mainPanel.add(viewsPanel, BorderLayout.CENTER);			//Se van rellenando los huecos en orden de izquierda a derecha de arriba abajo

		JPanel tablesPanel = new JPanel();
		tablesPanel.setLayout(new BoxLayout(tablesPanel, BoxLayout.Y_AXIS));
		viewsPanel.add(tablesPanel);

		JPanel mapsPanel = new JPanel();
		mapsPanel.setLayout(new BoxLayout(mapsPanel, BoxLayout.Y_AXIS));
		viewsPanel.add(mapsPanel);

		// tables
		JTable events = new JTable(new EventsTableModel(_ctrl));
		this.setCellContentLeft(events);
		JPanel eventsView = createViewPanel(events, "Events");
		eventsView.setPreferredSize(new Dimension(500, 200));
		tablesPanel.add(eventsView);
		
		JTable vehicles = new JTable(new VehiclesTableModel(_ctrl));
		this.setCellContentLeft(vehicles);
		JPanel vehiclesView = createViewPanel(vehicles,"Vehicles");
		vehiclesView.setPreferredSize(new Dimension(500, 200));
		tablesPanel.add(vehiclesView);
		
		JTable roads = new JTable(new RoadsTableModel(_ctrl));
		this.setCellContentLeft(roads);
		JPanel roadsView = createViewPanel(roads, "Roads");
		roadsView.setPreferredSize(new Dimension(500, 200));
		tablesPanel.add(roadsView);
		
		JTable junctions = new JTable(new JunctionsTableModel(_ctrl));
		this.setCellContentLeft(junctions);
		JPanel junctionsView = createViewPanel(junctions,"Junctions");
		junctionsView.setPreferredSize(new Dimension(500, 200));
		tablesPanel.add(junctionsView);
		
		JTable contamination = new JTable(new ContaminationTableModel(_ctrl));
		this.setCellContentLeft(contamination);
		JPanel contaminationView = createViewPanel(contamination, "Contamination");
		contaminationView.setPreferredSize(new Dimension(500, 200));
		tablesPanel.add(contaminationView);
		

		// maps
		JPanel mapView = createViewPanel(new MapComponent(_ctrl), "Map");
		mapView.setPreferredSize(new Dimension(500, 400));
		mapsPanel.add(mapView);
		
		JPanel roadMapView = createViewPanel(new MapByRoadComponent(_ctrl),"Map by Road");
		roadMapView.setPreferredSize(new Dimension(500, 400));
		mapsPanel.add(roadMapView);
		
		this.setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
		this.pack();	//Para que el tamaño de la página se ajuste al tamaño del todo su contenido
		this.setVisible(true);
	}

	private JPanel createViewPanel(JComponent c, String title) {
		JPanel p = new JPanel(new BorderLayout());
		p.setBorder(	//Te pone el título arriba a la izquierda y te genera la linea negra arededor
				BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.black, 1), title, TitledBorder.LEFT, TitledBorder.TOP));
		p.add(new JScrollPane(c));
		return p;
	}
	
	private void setCellContentLeft(JTable table) {
		JTableHeader tableHeader = table.getTableHeader();
        DefaultTableCellRenderer headerRenderer = (DefaultTableCellRenderer) tableHeader.getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(SwingConstants.LEFT);
        table.setShowGrid(false);	//Para que no salgan las lineas de separación dentro de los valores de una misma tabla
	}
	
}
