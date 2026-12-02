import javax.swing.*;
import java.awt.event.*;

public class Greeter extends JFrame {
	public static void main(String[] args) {
		// create an instance of JFrame - a swing window
		new Greeter();
	}

	public Greeter() {
		this.setTitle("Greeter");
		this.setSize(300, 200);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		// add an instance of MyPanel
		this.add(new GreeterPanel());

		this.setVisible(true);
	}
}



