public class StringFunctions {
	private String memberString;

	public StringFunctions(String memberString) {
		this.memberString = memberString;
	}

	public String reverse() {
		return new StringBuilder(memberString).reverse().toString();
	}

	public boolean isPanlindrome() {
		return memberString.equals(this.reverse());
	}

	public static boolean isAllLetters(String inputString) {
		for(char current : inputString.toCharArray()) {
			final boolean isUppercase = current >= 'A' && current <= 'Z';
			final boolean isLowercase = current >= 'a' && current <= 'z';
			if(!(isUppercase || isLowercase))
				return false;
		}
		return true;
	}

	public void setMemberString(String memberString) {
		this.memberString = memberString;
	}

	public String getMemberString() {
		return this.memberString;
	}

}
