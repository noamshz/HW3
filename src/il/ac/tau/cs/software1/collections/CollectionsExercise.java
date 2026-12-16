package il.ac.tau.cs.software1.collections;

import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) {
		Set<Character> allKeys = new HashSet<>();
		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character c : dict.keySet()) {
				allKeys.add(c);
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Character c : allKeys) {
			Map<String, Integer> counts = new HashMap<>();
			int maxCount = 0;

			for (Map<Character, Set<String>> dict : mapsList) {
				if (dict.containsKey(c)) {
					for (String s : dict.get(c)) {
						int count;
						if (counts.containsKey(s)) {
							count = counts.get(s) + 1;
						} else {
							count = 1;
						}
						counts.put(s, count);

						if (count > maxCount) {
							maxCount = count;
						}
					}
				}
			}

			result.put(c, maxCount);
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */

	private static class WeirdComparator implements Comparator<Integer> {
		private int p;

		public WeirdComparator(int p) {
			this.p = p;
		}

		@Override
		public int compare(Integer a, Integer b) {
			double cosA = Math.cos(a % p);
			double cosB = Math.cos(b % p);
			return Double.compare(cosA, cosB);
		}
	}

	public static List<Integer> weirdSort(List<Integer> lst, int p) {
		List<Integer> result = new java.util.ArrayList<>(lst);
		Collections.sort(result, new WeirdComparator(p));
		return result;	
	}
}
