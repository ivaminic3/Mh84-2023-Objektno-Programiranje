package geometry;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Iterator;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Drawing {

	public static void main(String[] args) {
		Drawing drawing = new Drawing();
		JFrame frame = new JFrame();
		
		frame.setSize(800,600);
		frame.setLocationRelativeTo(null);
		frame.setContentPane(drawing);
		frame.setVisible(true);
		
		
	}

}
