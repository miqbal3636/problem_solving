package com.spsoft;

import java.util.*;

public class Test {

    Map<String,String> accountNameMap = new HashMap<>();
    Map<String,List<String>> adjListMap = new HashMap<>();
    Set<String> visited = new HashSet<>();

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        List<List<String>> results = new ArrayList<>();
        // associate all emails with their accountName
        for(List<String> accountList : accounts) {
            String accountName = accountList.get(0);
            for(int i=1; i < accountList.size(); i++){
                String email = accountList.get(i);
                if(!accountNameMap.containsKey(email))
                    accountNameMap.put(email,accountName);
            }
        }
        //initialize all emails with empty adjacency list
        for(String email : accountNameMap.keySet()){
            adjListMap.put(email,new ArrayList<>());
        }

        System.out.println("Account Name Map: "+ accountNameMap);

        for(List<String> accountList : accounts) {
            String accountName = accountList.get(0);
            String firstAccount = accountList.get(1);
            List<String> adjList = adjListMap.get(firstAccount);
            for(int i=2; i < accountList.size(); i++){
                adjList.add(accountList.get(i));
                adjListMap.get(accountList.get(i)).add(firstAccount);
            }
        }

        accountNameMap.keySet().forEach(
            account -> {
                List<String> accountGroup = new ArrayList<>();
                if(!visited.contains(account))
                {
                    dfs(account,accountGroup);
                    List<String> emailsForAccount = new ArrayList<>();
                    emailsForAccount.add(accountNameMap.get(account));
                    Collections.sort(accountGroup);
                    emailsForAccount.addAll(accountGroup);
                    results.add(emailsForAccount);

                }

            }
        );

        System.out.println(results);

        return results;

    }

    public void dfs(String u, List<String> accountGroup){
        //System.out.println(u);
        accountGroup.add(u);
        visited.add(u);
        for(String v : adjListMap.get(u)){
            if(!visited.contains(v)){
                dfs(v, accountGroup);
            }

        }

    }

    public static void main(String args[]){
        List<List<String>> accounts = new ArrayList<>();
        accounts.add(Arrays.asList("JOHN","J1","J2"));
        accounts.add(Arrays.asList("JOHN","J1","J3"));
        accounts.add(Arrays.asList("JOHN","J3","J4"));
        accounts.add(Arrays.asList("JOHN","J5"));
        accounts.add(Arrays.asList("MARRY","M1"));
        Test test = new Test();
        test.accountsMerge(accounts);
    }
}
