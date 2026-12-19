package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Set<Character> all_keys = new HashSet<>();
		Map<Character, Integer> result = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Character key : map.keySet()) {
				all_keys.add(key);
			}
		}
		for (Character key : all_keys) {
			Map<String, Integer> current = new HashMap<>();
			for (Map<Character, Set<String>> map : mapsList) {
				if (map.containsKey(key)) {
					for (String s : map.get(key)) {
						if (current.get(s) != null) {
							current.put(s, current.get(s) + 1);
						} else {
							current.put(s, 1);
						}
					}
				}
			}
			int best = 0;
			for (int count : current.values()) {
				best = Math.max(best, count);
			}
			result.put(key, best);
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
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Comparator<Integer> bycos = new Comparator<Integer>(){
			@Override
			public int compare(Integer A, Integer B){
				double scoreA = Math.cos(A % p);
            	double scoreB = Math.cos(B % p);
            	return Double.compare(scoreA, scoreB);
			}
		};
		Collections.sort(result, bycos);
		return result;
	}
}
