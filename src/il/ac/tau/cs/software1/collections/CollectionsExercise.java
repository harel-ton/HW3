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
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Character key : map.keySet()) {
				Map<String, Integer> frequencies = counts.computeIfAbsent(key, k -> new HashMap<>());
				for (String str : map.get(key)) {
					frequencies.put(str, frequencies.getOrDefault(str, 0) + 1);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Character key : counts.keySet()) {
			Map<String, Integer> frequencies = counts.get(key);
			result.put(key, frequencies.isEmpty() ? 0 : Collections.max(frequencies.values()));
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Comparator<Integer> byCosine = (a, b) ->
			Double.compare(Math.cos(a % p), Math.cos(b % p));
		Collections.sort(result, byCosine);
		return result;
	}
}
