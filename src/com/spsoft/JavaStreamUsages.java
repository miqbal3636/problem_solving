package com.spsoft;
import java.util.*;
import java.util.stream.Stream;

public class JavaStreamUsages {
    List<Integer> list1 = Arrays.asList(1, 2, 3, 4);
    List<Integer> list2 = Arrays.asList(3,4,6,7);

    //Finding common elements between two lists
    private List<Integer> getCommonElementsInTwoLists(List<Integer> list1, List<Integer> list2){
        //Approach 1
        List<Integer> commonValues1 = list1.stream()
                .filter(list2::contains)
                .toList();
        //Approach 2
        Set<Integer> set2 = new HashSet<>(list2);
        List<Integer> commonValues2 = list1.stream()
                .filter(set2::contains)
                .toList();

        //Approach 3
        List<Integer> commonValues3 = list1.stream()
                .filter(e -> list2.stream().anyMatch(e::equals))
                .toList();
        return commonValues3;
    }
    //Find Elements Present in List1 but Not in List2
    private List<Integer> findElementsInList1ButNotInList2(List<Integer> list1, List<Integer> list2){
        return list1.stream()
                .filter(e -> list2.stream().noneMatch(e::equals))
                .toList();
    }
    //combine Two Lists Without Duplicates
    private List<Integer> combineDistinctElements(List<Integer> list1, List<Integer> list2){
        return Stream.concat(list1.stream(),list2.stream())
                .distinct()
                .toList();
    }

    private List<Integer> findDuplicates(List<Integer> list1){
        return list1.stream()
                .filter(e -> Collections.frequency(list1, e) > 1)
                .distinct()
                .toList();
    }

    private List<Integer> mergeIntoSortedList(){
        return Stream.concat(list1.stream(), list2.stream())
                .sorted()
                .toList();
    }

    private int findMaxElementInAList(List<Integer> list1){
        return list1.stream()
                .max(Integer::compareTo)
                .orElseThrow(() -> new RuntimeException("List is empty"));
    }



}
