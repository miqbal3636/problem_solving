package com.spsoft.leetcode.medium.graph;

import com.spsoft.Test;

import java.util.*;
import java.util.stream.IntStream;

public class L721AccountsMerge_DFS {
    Map<String, String> emailToNameMap = new HashMap<>();
    Map<String, List<String>> emailGraph = new HashMap<>();
    Set<String> visitedEmails = new HashSet<>();

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        List<List<String>> mergedAccounts = new ArrayList<>();

        // Map emails to account names using foreach
        for (List<String> account : accounts) {
            String accountName = account.get(0);
            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);
                emailToNameMap.putIfAbsent(email, accountName);
            }
        }

        // Initialize graph with empty adjacency lists
        emailToNameMap.keySet().forEach(email -> emailGraph.put(email, new ArrayList<>()));

        // Build bi-directional email graph
        for (List<String> account : accounts) {
            String firstEmail = account.get(1);
            for (int i = 2; i < account.size(); i++) {
                String email = account.get(i);
                emailGraph.get(firstEmail).add(email);
                emailGraph.get(email).add(firstEmail);
            }
        }

        accounts.forEach(account ->{
            IntStream.range(2,account.size()).forEach(index ->{
                emailGraph.get(account.get(1)).add(account.get(index));
                emailGraph.get(account.get(index)).add(account.get(1));
            });
        });

        // Traverse graph using DFS to find connected components
        for (String email : emailToNameMap.keySet()) {
            if (!visitedEmails.contains(email)) {
                List<String> connectedEmails = new ArrayList<>();

                dfs(email, connectedEmails);

                Collections.sort(connectedEmails);

                List<String> accountGroup = new ArrayList<>();
                accountGroup.add(emailToNameMap.get(email));
                accountGroup.addAll(connectedEmails);
                mergedAccounts.add(accountGroup);
            }
        }

        return mergedAccounts;
    }

    public void dfs(String email, List<String> connectedEmails) {
        connectedEmails.add(email);
        visitedEmails.add(email);
        for (String neighbor : emailGraph.get(email)) {
            if (!visitedEmails.contains(neighbor)) {
                dfs(neighbor, connectedEmails);
            }
        }
    }

    public static void main(String[] args) {
        List<List<String>> accounts = new ArrayList<>();
        accounts.add(Arrays.asList("JOHN", "J1", "J2"));
        accounts.add(Arrays.asList("JOHN", "J1", "J3"));
        accounts.add(Arrays.asList("JOHN", "J3", "J4"));
        accounts.add(Arrays.asList("JOHN", "J5"));
        accounts.add(Arrays.asList("MARRY", "M1"));

        L721AccountsMerge_DFS solution = new L721AccountsMerge_DFS();
        System.out.println(solution.accountsMerge(accounts));

    }
}
