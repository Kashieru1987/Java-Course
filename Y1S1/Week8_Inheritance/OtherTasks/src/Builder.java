import java.util.Arrays;

public class Builder extends TradesPerson {

	public final String[] tools;

	public Builder(String name, int wage, String specialty) {
		super(name, "Builder", wage);

		final String[] tools = new String[] {
				"Crowbar",
				"Wrench",
				"Screwdriver",
				"Wire cutters",
				"Multitool",
				"Welding Tool",
				"Welding Mask"
		};

		this.tools = tools;
	}

	public Builder(String name, int wage, String specialty, String... tools) {
		super(name, "Builder", wage);
		this.tools = tools;
	}

	public void uses() {
		for(String tool : tools) {
			System.out.println(name + " uses " + tool + "!");
		}
	}

	@Override
	public String toString() {
		return "Builder{" +
				"name='" + name + '\'' +
				", trade='" + trade + '\'' +
				", wage=" + wage +
				", tools=" + Arrays.toString(tools) +
				'}';
	}
}
