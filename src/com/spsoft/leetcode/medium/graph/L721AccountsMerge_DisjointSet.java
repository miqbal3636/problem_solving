package com.spsoft.leetcode.medium.graph;

import java.util.*;

public class L721AccountsMerge_DisjointSet {
    public class DisjointSet {

        public Map<String, String> parent = new HashMap<>();
        private Map<String, Integer> rank;

        public DisjointSet(Set<String> emails) {
            int n = emails.size();
            parent = new HashMap<>(n);
            rank = new HashMap<>(n);

            for (String email : emails) {
                parent.put(email, email);
                // Default value of rank is null since we are using HashMap, initialize to zero.
                rank.put(email, 0);
            }
            System.out.println("Emails to Parent Map after initialization of Disjoint Set: " + parent);
        }

        public String find(String x) {
            String rep = x;
            if (!parent.get(x).equals(x)) {
                rep = find(parent.get(x));
                parent.put(x, rep); // Path compression
            }
            return rep;
        }

        public void union(String x, String y) {
            String p1 = find(x);
            String p2 = find(y);

            if (!p1.equalsIgnoreCase(p2)) {
                if (rank.get(p1) > rank.get(p2)) {
                    parent.put(p2, p1);
                } else if (rank.get(p1) < rank.get(p2)) {
                    parent.put(p1, p2);
                } else {
                    parent.put(p2, p1);
                    rank.merge(p1, 1, Integer::sum);
                }
            }

        }
    }

    public List<List<String>> accountsMerge(List<List<String>> accounts) {

        Map<String, String> emailToNameMap = new HashMap<>();

        // Map emails to account names
        for (List<String> account : accounts) {
            String accountName = account.get(0);
            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);
                emailToNameMap.putIfAbsent(email, accountName);
            }
        }
        System.out.println("Emails to Account Map: " + emailToNameMap);

        DisjointSet ds = new DisjointSet(emailToNameMap.keySet());

        // union accounts
        for (List<String> account : accounts) {
            String firstEmail = account.get(1);
            for (int i = 2; i < account.size(); i++) {
                ds.union(firstEmail, account.get(i));
            }
        }

        System.out.println("Emails to Parent Map after union Find: "+ ds.parent);

        Map<String, List<String>> mergedEmails = new HashMap<>();


        for(String email: emailToNameMap.keySet()){
            String parent = ds.find(email);
            mergedEmails.putIfAbsent(parent, new ArrayList<String>());
            mergedEmails.get(parent).add(email);
        }

        System.out.println("Merged Accounts without account name: "+ mergedEmails);

        mergedEmails.forEach((parent, emails) -> {
            Collections.sort(emails);
            emails.add(0, emailToNameMap.get(parent));

        });

        System.out.println("Merged Accounts with account name: "+ mergedEmails);

        List<List<String>> mergedAccounts = new ArrayList<>(mergedEmails.values());

        System.out.println("Final Merged Accounts List: "+ mergedEmails.values());


        return mergedAccounts;
    }


    public static void main(String[] args) {
        List<List<String>> accounts = new ArrayList<>();
        /*
        accounts.add(Arrays.asList("JOHN", "J1", "J2"));
        accounts.add(Arrays.asList("JOHN", "J1", "J3"));
        accounts.add(Arrays.asList("JOHN", "J3", "J4"));
        accounts.add(Arrays.asList("JOHN", "J5"));
        accounts.add(Arrays.asList("MARRY", "M1"));
        */

        /*
        accounts.add(Arrays.asList("ALICE", "A1", "A2"));
        accounts.add(Arrays.asList("BOB", "B2", "B3"));
        accounts.add(Arrays.asList("ALICE", "A3", "A4"));
        */
        accounts.add(Arrays.asList("David","d0","d1"));
        accounts.add(Arrays.asList("David","d3","d4"));
        accounts.add(Arrays.asList("David","d4","d5"));
        accounts.add(Arrays.asList("David","d2","d3"));
        accounts.add(Arrays.asList("David","d1","d2"));



        L721AccountsMerge_DisjointSet solution = new L721AccountsMerge_DisjointSet();
        solution.accountsMerge(accounts);


    }


}


