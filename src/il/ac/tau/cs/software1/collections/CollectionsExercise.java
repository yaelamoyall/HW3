package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// For every character: how many dictionaries map it to each string
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c : dict.keySet()) {
				if (!counts.containsKey(c)) {
					counts.put(c, new HashMap<>());
				}
				Map<String, Integer> inner = counts.get(c);
				for (String s : dict.get(c)) {
					inner.put(s, inner.getOrDefault(s, 0) + 1);
				}
			}
		}

		// The largest count of every character (0 if it is mapped only to empty sets)
		Map<Character, Integer> result = new HashMap<>();
		for (Character c : counts.keySet()) {
			if (counts.get(c).isEmpty()) {
				result.put(c, 0);
			} else {
				result.put(c, Collections.max(counts.get(c).values()));
			}
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		Comparator<Integer> rule = new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		};
		List<Integer> sorted = new ArrayList<>(lst);
		Collections.sort(sorted, rule);
		return sorted;
	}
}
