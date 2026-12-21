package com.spsoft.interview;

import java.util.*;
/*
    Double Verify
    given two lists of String where each string represents a website visited by users. Find two list match or not.
    List<String> userListA  = Array.asList("abc","cnn","msn","abc");
    List<String> userListB  = Array.asList("abc","cnn","msn","abc");

 */


public class MatchTwoList {
    List<String> userListA = Arrays.asList("abc", "cnn", "msn", "abc");
    List<String> userListB = Arrays.asList("abc", "cnn", "msn", "abc");

    public static boolean compareLists(List<String> listA, List<String> listB) {
        if (listA == null && listB == null) {
            return true;
        }
        if (listA == null || listB == null) {
            return false;
        }
        if (listA.size() != listB.size()) {
            return false;
        }
        Map<String, Integer> frequencyMapA = new HashMap<>();
        Map<String, Integer> frequencyMapB = new HashMap<>();
        for (String website : listA) {
            frequencyMapA.put(website, frequencyMapA.getOrDefault(website, 0) + 1);
        }
        for (String website : listB) {
            frequencyMapB.put(website, frequencyMapB.getOrDefault(website, 0) + 1);
        }

        Set<String> distinctElements = new HashSet<>(frequencyMapA.keySet());
        distinctElements.addAll(frequencyMapB.keySet());
        for (String element : distinctElements) {
            if (!frequencyMapA.containsKey(element) || !frequencyMapB.containsKey(element) || !frequencyMapA.get(element).equals(frequencyMapB.get(element))) {
                return false;
            }
        }
        return true;
    }
}
