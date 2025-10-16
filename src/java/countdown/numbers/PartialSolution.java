package countdown.numbers;
import java.util.*;

public class PartialSolution {
	private PartialSolution leftSide = null;
	private PartialSolution rightSide = null;
	private String operator;
	public final int total;
	public final List<Integer> numbersAvailable;

	// Constructor for combined expressions
	public PartialSolution(PartialSolution left, PartialSolution right, String operator, int total, List<Integer> remaining) {
		this.leftSide = left;
		this.rightSide = right;
		this.operator = operator;
		this.total = total;
		this.numbersAvailable = remaining;
	}

	/**
	 * Starts a node from a given number
	 * Used at the very start of countdown
	 *
	 * @param number The number which is the first number of this sequence
	 * @param allNumbers The array of numbers that we are building from
	 */
	public PartialSolution(int number, int[] allNumbers) {
		List<Integer> others = new ArrayList<>();
		for (int n : allNumbers) others.add(n);
		others.remove(Integer.valueOf(number));

		this.total = number;
		this.numbersAvailable = others;
	}

	/**
	 *  Find all permutations from the current partial solution
	 *
	 * @return a List of all permutations of the current PartialSolution
	 */
	public List<PartialSolution> findSolutions() {
		List<PartialSolution> next = new ArrayList<>();

		for (int n : numbersAvailable) {
			// Create the right-side PartialSolution using one remaining number
			List<Integer> newRemaining = new ArrayList<>(numbersAvailable);
			newRemaining.remove(Integer.valueOf(n));

			// Now generate all possible arithmetic operations
			List<Integer> remaining = new ArrayList<>(newRemaining);

			// Silly evil hack. Don't need to have an array on the right side as it is not used anyway
			int[] dummyArray = {n};
			PartialSolution right = new PartialSolution(n, dummyArray);

			// ADD
			next.add(new PartialSolution(this, right, "+", this.total + right.total, remaining));

			// SUBTRACT (only positive results)
			if (this.total > right.total)
				next.add(new PartialSolution(this, right, "-", this.total - right.total, remaining));

			// MULTIPLY
			next.add(new PartialSolution(this, right, "*", this.total * right.total, remaining));

			// DIVIDE (only if divides evenly and not dividing by zero)
			if (right.total != 0 && this.total % right.total == 0)
				next.add(new PartialSolution(this, right, "/", this.total / right.total, remaining));
		}

		return next;
	}


	@Override
	public String toString() {
		if (rightSide == null) {
			return String.valueOf(total);
		}
		return "(" + leftSide.toString() + operator + rightSide.toString() + ")";
	}

	/**
	 * A better way to compare if two PartialSolution objects are equal than the default method
	 *
	 * @param other   the reference object with which to compare.
	 * @return True if both PartialSolutions are equal
	 */
	@Override
	public boolean equals(Object other) {
		if (this == other) return true;
		if (!(other instanceof PartialSolution that)) return false;
		return total == that.total && Objects.equals(numbersAvailable, that.numbersAvailable);
	}

	@Override
	public int hashCode() {
		return Objects.hash(total, numbersAvailable.size());
	}
}
