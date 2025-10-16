package countdown.numbers;

import java.util.*;


public class NumberGame {
	public final int[] numbers;
	public final int target;
	private boolean solved = false;
	private boolean hasSolution = false;
	private PartialSolution bestSolution = null;
	private int bestDifference = Integer.MAX_VALUE;

	/**
	 * Constructs a new NumberGame instance
	 *
	 * @param numbers the numbers chosen for the game
	 * @param target the target to reach
	 */
	public NumberGame(int[] numbers, int target) {
		this.numbers = numbers;
		this.target = target;
	}

	/**
	 * Initiates solving the Countdown Numbers game using a recursive search
	 * Using a priority queue to get to the solve faster
	 */
	public void solve() {
		solved = true;

		// Use a priority queue as a sort of heuristic to get to the solve faster
		PriorityQueue<PartialSolution> queue = new PriorityQueue<>(
				Comparator.comparingInt(p -> Math.abs(p.total - target))
		);

		// Seed with initial numbers
		for (int n : numbers) {
			queue.add(new PartialSolution(n, numbers));
		}

		search(queue);
		hasSolution = (bestDifference == 0);
	}

	/**
	 * Recursively explores all combinations of PartialSolutions
	 * Uses a PriorityQueue to have a more focused search
	 *
	 * @param queue The current queue of partial results
	 */
	public void search(PriorityQueue<PartialSolution> queue) {
		Set<PartialSolution> visited = new HashSet<>();

		while (!queue.isEmpty()) {
			PartialSolution current = queue.poll();

			if (visited.contains(current)) continue;
			visited.add(current);

			int diff = Math.abs(current.total - target);
			if (diff < bestDifference) {
				bestDifference = diff;
				bestSolution = current;
				if (diff == 0) return; // exact match
			}

			queue.addAll(current.findSolutions());

			// Skip if no remaining numbers to combine
			if (current.numbersAvailable.isEmpty()) continue;
		}
	}


	/**
	 * Returns whether a solution exists (exactly matches the target)
	 * Triggers solving if it hasn't been done yet
	 *
	 * @return true if an exact solution was found, false otherwise
	 */
	public boolean hasSolution() {
		if (!solved) {
			solve();
		}
		return hasSolution;
	}

	/**
	 * Getter for the best solution found
	 * Triggers solving if it hasn't been done already
	 *
	 * @return The best solution's PartialSolution object
	 */
	public PartialSolution getBestSolution(){
		if (!solved) solve();
		return this.bestSolution;
	}

	/**
	 * Getter for the best difference (number between target and best solve)
	 * Triggers solving if it hasn't been done already
	 *
	 * @return The int of the best solution
	 */
	public int getBestDifference() {
		if (!solved) solve();
		return bestDifference;
	}
}
