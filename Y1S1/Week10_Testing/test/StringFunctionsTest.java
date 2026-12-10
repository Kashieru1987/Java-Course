import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringFunctionsTest {

	@Test
	@DisplayName("Reverse Test (Standard, length 1)")
	void reverseLength1() {
		final StringFunctions item = new StringFunctions("A");
		final String reversed = item.reverse();
		assertEquals("A", reversed);
	}

	@Test
	@DisplayName("Reverse Test (Standard, length 4)")
	void reverseLength4() {
		final StringFunctions item = new StringFunctions("ABCD");
		final String reversed = item.reverse();
		assertEquals("DCBA", reversed);
	}

	@Test
	@DisplayName("Reverse Test (Standard, length 5)")
	void reverseLength5() {
		final StringFunctions item = new StringFunctions("ABCDE");
		final String reversed = item.reverse();
		assertEquals("EDCBA", reversed);
	}

	@Test
	@DisplayName("Reverse Test (Empty)")
	void reverseEmpty() {
		final StringFunctions item = new StringFunctions("");
		final String reversed = item.reverse();
		assertEquals("", reversed);
	}

	@Test
	@DisplayName("Palindrome Test (length 1)")
	void isPanlindromeLength1() {
		final StringFunctions item = new StringFunctions("A");
		assertTrue(item.isPanlindrome());
	}


	@Test
	@DisplayName("Palindrome Test (length 4)")
	void isPanlindromeLength4() {
		final StringFunctions item = new StringFunctions("ABBA");
		assertTrue(item.isPanlindrome());
	}

	@Test
	@DisplayName("Palindrome Test (length 5)")
	void isPanlindromeLength5() {
		final StringFunctions item = new StringFunctions("ABCBA");
		assertTrue(item.isPanlindrome());
	}

	@Test
	@DisplayName("Palindrome Test (Empty)")
	void isPanlindromeEmpty() {
		final StringFunctions item = new StringFunctions("ABCBA");
		assertTrue(item.isPanlindrome());
	}

	@Test
	@DisplayName("Palindrome Test (Invalid)")
	void isPanlindromeInvalid() {
		final StringFunctions item = new StringFunctions("ABCDE");
		assertFalse(item.isPanlindrome());
	}

	@Test
	@DisplayName("All Letters Test (Uppercase Alphabet)")
	void isAllLettersUpperAlphabet() {
		assertTrue(StringFunctions.isAllLetters("ABCDEFGHIJKLMNOPQRSTUVWXYZ"));
	}

	@Test
	@DisplayName("All Letters Test (Lowercase Alphabet)")
	void isAllLettersLowerAlphabet() {
		assertTrue(StringFunctions.isAllLetters("abcdefghijklmnopqrstuvwxyz"));
	}

	@Test
	@DisplayName("All Letters Test (numbers)")
	void isAllLettersNumbers() {
		assertTrue(StringFunctions.isAllLetters("1234567890"));
	}

}