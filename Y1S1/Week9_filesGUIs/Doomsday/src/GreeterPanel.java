import javax.swing.*;

public class GreeterPanel extends JPanel {
	final JLabel outLabel;
	final JTextField inField;
	final JLabel inFieldLabel;
	final JButton greetButton;
	final JButton byeButton;

	public GreeterPanel() {
		outLabel = new JLabel("");
		inFieldLabel = new JLabel("Name:");
		inField = new JTextField(20);

		greetButton = new JButton("Greet!");
		greetButton.addActionListener(event -> {
			final String name = inField.getText();
			outLabel.setText("Hello, " + name);
			if(!isAlphabetical(name))
				outLabel.setText(outLabel.getText() + " , that's an interesting name");
		});

		byeButton = new JButton("Bye!");
		byeButton.addActionListener(event -> {
			outLabel.setText("Bye, " + inField.getText());
		});

		this.add(inFieldLabel);
		this.add(inField);
		this.add(greetButton);
		this.add(byeButton);
		this.add(outLabel);
	}

	// should an empty string be alphabetical?
	private boolean isAlphabetical(String name) {
		for (int i = 0; i < name.length(); i++) {
			char c = name.charAt(i);
			if (!((c == ' ') || (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')))
				return false;
		}
		return true;
	}
}
