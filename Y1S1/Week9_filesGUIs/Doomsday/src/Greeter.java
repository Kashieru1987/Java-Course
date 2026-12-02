import javax.swing.*;
import java.awt.event.*;

public class Greeter {
	public static void main(String args[]) {
		// create an instance of JFrame - a swing window
		JFrame f = new JFrame("Greeter");
		f.setSize(300, 200);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		// add an instance of MyPanel
		f.add(new GreeterPanel());

		f.setVisible(true);
	}
}



