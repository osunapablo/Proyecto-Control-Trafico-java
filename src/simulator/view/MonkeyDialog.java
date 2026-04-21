package simulator.view;

import java.awt.Dimension;
import java.awt.Frame;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

public class MonkeyDialog extends JDialog{

	
	private int _status;
	private JTextField _leyendTF;
	private JSpinner _leyendSpinner;
	private JTextField _rivalTF;
	private JSpinner _rivalSpinner;
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public MonkeyDialog(){
		super((Frame) null, true);
		initGUI();
	}

	private void initGUI() {
		this._status = 0;
		
		this.setTitle("Monkey War");
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		this.setContentPane(mainPanel);
		
		JLabel helpMsg = new JLabel(
				"<html>Introduce your MonkeyLeyend name.");
		helpMsg.setAlignmentX(CENTER_ALIGNMENT);

		mainPanel.add(helpMsg);
		
		mainPanel.add(Box.createRigidArea(new Dimension (0,10)));
		
		JPanel leyend = new JPanel();
		leyend.setLayout(new BoxLayout(leyend, BoxLayout.X_AXIS));
		leyend.setAlignmentX(CENTER_ALIGNMENT);
		
		this.add(leyend);
		
		JLabel leyendText = new JLabel("Leyend: ");
		leyend.add(leyendText);
		
		this._leyendTF = new JTextField(20);
		this._leyendTF.setMaximumSize(new Dimension(200,20));
		this._leyendTF.setPreferredSize(new Dimension(200, 20));
		this._leyendTF.setMinimumSize(new Dimension(200, 20));
		leyend.add(_leyendTF);
		
		//leyend.add(Box.createRigidArea(new Dimension(10,0)));
		
		JLabel forcePointTextL = new JLabel(" Force Points: ");
		leyend.add(forcePointTextL);
		
		this._leyendSpinner = new JSpinner(new SpinnerNumberModel(10, 1, 100, 1));
		this._leyendSpinner.setMaximumSize(new Dimension(80, 20));
		this._leyendSpinner.setMinimumSize(new Dimension(80, 20));
		this._leyendSpinner.setPreferredSize(new Dimension(80, 20));
		leyend.add(this._leyendSpinner);
		
		
		this.add(Box.createRigidArea(new Dimension(0,40)));
		
		//PARTE DE RIVAL
		JLabel rivalHlpMsg = new JLabel("<html>Introduce your MonkeyRival name.");
		rivalHlpMsg.setAlignmentX(CENTER_ALIGNMENT);
		this.add(rivalHlpMsg);
		
		this.add(Box.createRigidArea(new Dimension(0,10)));
		
		JPanel rival = new JPanel();
		rival.setLayout(new BoxLayout(rival, BoxLayout.X_AXIS));
		rival.setAlignmentX(CENTER_ALIGNMENT);
		
		this.add(rival);
		
		JLabel RivalText = new JLabel("Rival: ");
		rival.add(RivalText);
		
		this._rivalTF = new JTextField(20);
		this._rivalTF.setMaximumSize(new Dimension(200,20));
		this._rivalTF.setPreferredSize(new Dimension(200, 20));
		this._rivalTF.setMinimumSize(new Dimension(200, 20));
		rival.add(_rivalTF);
		
		//rival.add(Box.createRigidArea(new Dimension(10,0)));
		
		JLabel forcePointTextR = new JLabel(" Force Points: ");
		rival.add(forcePointTextR);
		
		this._rivalSpinner = new JSpinner(new SpinnerNumberModel(10, 1, 100, 1));
		this._rivalSpinner.setMaximumSize(new Dimension(80, 20));
		this._rivalSpinner.setMinimumSize(new Dimension(80, 20));
		this._rivalSpinner.setPreferredSize(new Dimension(80, 20));
		rival.add(this._rivalSpinner);
		
		this.add(Box.createRigidArea(new Dimension(0,20)));
		
		JPanel buttonsPanel = new JPanel();
		buttonsPanel.setAlignmentX(CENTER_ALIGNMENT);
		mainPanel.add(buttonsPanel);
		
		JButton cancelButton = new JButton("Cancel");
		cancelButton.addActionListener((e) -> {
			this._status = 0;
			setVisible(false);
		});
		buttonsPanel.add(cancelButton);

		JButton okButton = new JButton("OK");
		okButton.addActionListener((e) -> {
			this._status = 1;
			MonkeyDialog.this.setVisible(false);
		});
		buttonsPanel.add(okButton);
		
		this.setPreferredSize(new Dimension(450, 300));
		this.pack();
		this.setResizable(false);
		this.setVisible(false);
	}
	
	int open(MainWindow mainWind) {
		this._status = 0;
		
		this.setLocationRelativeTo(mainWind);
		this.setVisible(true);
		
		return this._status;
	}
	String getLeyendName() {
		return this._leyendTF.getText();
	}
	
	int getSelectedLeyendForce(){
		return (Integer)this._leyendSpinner.getValue();
	}
	
	String getRivalName() {
		return this._rivalTF.getText();
	}
	
	int getSelectedRivalForce() {
		return (Integer)this._rivalSpinner.getValue();
	}
}
