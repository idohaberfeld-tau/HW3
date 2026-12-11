package il.ac.tau.cs.software1.collections;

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
		// TODO: implement
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c : dict.keySet()) {
				Map<String, Integer> stringCounts = counts.get(c);
				if (stringCounts == null) {
					stringCounts = new HashMap<>();
					counts.put(c, stringCounts);
				}

				for (String s : dict.get(c)) {
					Integer currentCount = stringCounts.get(s);
					if (currentCount == null) {
						stringCounts.put(s, 1);
					} else {
						stringCounts.put(s, currentCount + 1);
					}
				}
			}
		}
		Map<Character, Integer> result = new HashMap<>();
		for (Character c : counts.keySet()) {
			Map<String, Integer> stringCounts = counts.get(c);
			int maxCount = 0;
			for (String s : stringCounts.keySet()) {
				int count = stringCounts.get(s);
				if (count > maxCount) {
					maxCount = count;
				}
			}
			result.put(c, maxCount);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		return null;
	}
}
