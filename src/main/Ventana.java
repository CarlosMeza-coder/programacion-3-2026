package main;

import java.awt.Toolkit;

import javax.swing.JFrame;

public class Ventana extends JFrame {
	
	public Ventana() {
		setSize(500, 500);	
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocation (200,100);
		setResizable(false);
		setTitle("Oxxo Madero ");
		setLocationRelativeTo(null);		
		Panelito panelon = new Panelito();
		add(panelon);
		
		setVisible(true);
	}

}
