import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GreeterPanel extends JPanel {
	final JLabel outLabel;
	final JTextField inField;
	final JLabel inFieldLabel;
	final JButton greetButton;
	final JButton byeButton;

	final JTextField fieldNum1;
	final JTextField fieldNum2;

	final JButton buttonAdd;
	final JButton buttonSubtract;
	final JButton buttonMultiply;
	final JButton buttonDivide;

	final JLabel labelResult;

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

		fieldNum1 = new JTextField(20);
		fieldNum2 = new JTextField(20);

		labelResult = new JLabel("Result: 0.0");

		buttonAdd = new JButton("+");
		buttonAdd.addActionListener(event -> {
			final double num1 = getDouble(fieldNum1);
			final double num2 = getDouble(fieldNum2);
			labelResult.setText("Result: " + (num1 + num2));
		});
		buttonSubtract = new JButton("-");
		buttonSubtract.addActionListener(event -> {
			final double num1 = getDouble(fieldNum1);
			final double num2 = getDouble(fieldNum2);
			labelResult.setText("Result: " + (num1 - num2));
		});
		buttonMultiply = new JButton("x");
		buttonMultiply.addActionListener(event -> {
			final double num1 = getDouble(fieldNum1);
			final double num2 = getDouble(fieldNum2);
			labelResult.setText("Result: " + (num1 * num2));
		});
		buttonDivide = new JButton("/");
		buttonDivide.addActionListener(event -> {
			final double num1 = getDouble(fieldNum1);
			final double num2 = getDouble(fieldNum2);
			labelResult.setText("Result: " + (num1 / num2));
		});

		final ActionListener al = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {

			}
		};

		this.add(inFieldLabel);
		this.add(inField);
		this.add(greetButton);
		this.add(byeButton);
		this.add(outLabel);

		final Container numBox = Box.createVerticalBox();
		numBox.add(new JLabel("Num1: "));
		numBox.add(fieldNum1);
		numBox.add(new JLabel("Num2: "));
		numBox.add(fieldNum2);

		final Container operatorBox = Box.createHorizontalBox();
		operatorBox.add(buttonAdd);
		operatorBox.add(buttonSubtract);
		operatorBox.add(buttonMultiply);
		operatorBox.add(buttonDivide);

		numBox.add(operatorBox);
		numBox.add(labelResult);

		this.add(numBox);
	}

	private boolean isAlphabetical(String name) {
		for (int i = 0; i < name.length(); i++) {
			char c = name.charAt(i);
			if (!((c == ' ') || (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')))
				return false;
		}
		return true;
	}

	private double getDouble(JTextField textField) {
		if(textField == null)
			return 0;

		final String text = textField.getText();
		return isDouble(text) ? Double.parseDouble(text) : 0;
	}

	private boolean isDouble(String input) {
		if(input == null)
			return false;

		try {
			Double.parseDouble(input);
			return true;
		} catch (NumberFormatException nfe) {
			return false;
		}
	}

}
