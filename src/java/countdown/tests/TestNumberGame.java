package countdown.tests;

import countdown.numbers.NumberGame;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestNumberGame {
	/**
	 * Simple countdown example with exact solution
	 */
	@Test
	public void testExactSolutionFound() {
		int[] numbers = {25, 50, 75, 100, 3, 6};
		int target = 952;

		NumberGame game = new NumberGame(numbers, target);
		game.solve();

		assertTrue(game.hasSolution(), "An exact solution should exist");
		assertEquals(target, game.getBestSolution().total);
	}

	/**
	 * Case where an exact solution does not exist (should return the closest possible)
	 */
	@Test
	public void testClosestSolutionWhenNoExact() {
		int[] numbers = {25, 100, 50, 75, 4, 10 };
		int target = 551;  // impossible to reach exactly with Countdown rules

		NumberGame game = new NumberGame(numbers, target);
		game.solve();

		assertFalse(game.hasSolution(), "No exact solution should exist");
		assertTrue(Math.abs(game.getBestSolution().total - target) < 10,
				"Closest solution should be within 10 of target");
	}

	/**
	 * Test that smaller sets of numbers still solve correctly
	 */
	@Test
	public void testSmallSetSolution() {
		int[] numbers = {2, 3, 4};
		int target = 14;

		NumberGame game = new NumberGame(numbers, target);
		game.solve();

		assertEquals(0, game.getBestDifference());
		assertTrue(game.hasSolution());
		assertEquals(target, game.getBestSolution().total);
	}

	/**
	 * Test with duplicate numbers
	 */
	@Test
	public void testDuplicateNumbers() {
		int[] numbers = {5, 5, 5, 5, 5, 5};
		int target = 30;

		NumberGame game = new NumberGame(numbers, target);
		game.solve();

		assertEquals(target, game.getBestSolution().total);
		assertTrue(game.hasSolution());
	}

	@Test
	public void testNoSolveHasSolution() {
		int[] numbers = {25, 3, 7, 100, 3, 6};
		int target = 675;

		NumberGame game = new NumberGame(numbers, target);

		assertTrue(game.hasSolution(), "An exact solution should exist");
		assertEquals(target, game.getBestSolution().total);
	}

	@Test
	public void testNoSolveGetBestSolution() {
		int[] numbers = {10, 3, 7, 100, 3, 6};
		int target = 391;

		NumberGame game = new NumberGame(numbers, target);
		assertEquals(target, game.getBestSolution().total);
	}

	@Test
	public void testNoSolveGetBestDifference() {
		int[] numbers = {10, 3, 7, 100, 3, 6};
		int target = 392;

		NumberGame game = new NumberGame(numbers, target);
		assertEquals(1, game.getBestDifference());
	}
}
