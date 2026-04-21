package simulator.view;

import java.awt.Dimension;
import java.awt.Frame;
import java.awt.MediaTracker;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ImagenDialog extends JDialog{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private JLabel _puntos;
	private JLabel _imagenLabel;
	
	public ImagenDialog(){
		super((Frame) null, "Monkey Winner", true);
		initGUI();
	}

	private void initGUI() {
		
		JPanel mainPanel = new JPanel();
		this.setContentPane(mainPanel);
		mainPanel.setLayout( new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		
		this._imagenLabel = new JLabel();
		mainPanel.add(_imagenLabel);
		
		this._puntos = new JLabel();
		mainPanel.add(_puntos);
		
		this.setPreferredSize(new Dimension(700, 700));
		this.pack();
		this.setResizable(false);
		this.setVisible(false);
	}
	
	int open(MainWindow mainWind, int winnerPoints, String imageString) throws IllegalArgumentException {
		
		ImageIcon icon = new ImageIcon(imageString);
		if (icon.getIconWidth() == -1 || icon.getImageLoadStatus() != MediaTracker.COMPLETE) {
		    throw new IllegalArgumentException("No se pudo cargar la imagen: archivo no encontrado o inválido.");
		}
		this._imagenLabel.setIcon(icon);
		if(winnerPoints>=0) {
			this._puntos.setText("WINNER POINTS: "+winnerPoints);
		}else {
			this._puntos.setText("EMPATE TÉCNICO POR IGUALDAD DE PUNTOS");
		}
		this.setLocationRelativeTo(mainWind);
		setVisible(true);
		
		return 1;
	}
}
