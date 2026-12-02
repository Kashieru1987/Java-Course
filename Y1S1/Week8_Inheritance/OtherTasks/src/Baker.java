public class Baker extends TradesPerson {

	public final String specialty;

	public Baker(String name, String trade, int wage, String specialty) {
		super(name, "Baker", wage);
		this.specialty = specialty;
	}

	public void makes() {
	}

}
