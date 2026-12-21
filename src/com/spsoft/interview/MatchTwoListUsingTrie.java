package com.spsoft.interview;
/*
Double Verify
given two lists of String where each string represents a website visited by users. Find two list match or not.
List<String> userListA  = Arrays.asList("abc","cnn","msn","abc");
List<String> userListB  = Arrays.asList("abc","cnn","msn","abc");
*/

/*
Root
│
├── a
│   └── b
│       └── c (2)
├── c
│   └── n
│       └── n
├── m
    └── s
        └── n

 */



import java.util.*;

public class MatchTwoListUsingTrie {
    private static class TrieNode{
        boolean isWord;
        Character val;
        Map<Character, TrieNode> children;
        public TrieNode(Character val){
            this.val = val;
            children = new HashMap<>();
        }
    }
    TrieNode trie;

    public MatchTwoListUsingTrie(){
        trie = new TrieNode(' ');
    }
    public  void addToTrie(String str){
        TrieNode curr = trie;
        for(char key : str.toCharArray()){
            if(!curr.children.containsKey(key)){
                TrieNode newNode = new TrieNode(key);
                curr.children.put(key,newNode);
                curr = newNode;
            }
            else{
                curr = curr.children.get(key);
            }
        }
        curr.isWord = true;
    }

    public  boolean isExist(String str){
        TrieNode curr = trie;
        for(int i=0; i < str.length(); i++){
            char key = str.charAt(i);
            if(curr.children.containsKey(key)){
                curr = curr.children.get(key);
            }
            else
                return false;
        }
        return curr.isWord;
    }

    public boolean compareListsHelper(List<String> listA, List<String> listB) {
        for(String word: listA){
            addToTrie(word);
        }

        for(String word: listB){
            if(!isExist(word))
            {
                return false;
            }
        }

        return true;
    }

    public boolean compareList(List<String> listA, List<String> listB) {
        if (listA == null && listB == null) {
            return true;
        }
        if (listA == null || listB == null) {
            return false;
        }
        if (listA.size() != listB.size()) {
            return false;
        }

        MatchTwoListUsingTrie m1 = new MatchTwoListUsingTrie();
        MatchTwoListUsingTrie m2 = new MatchTwoListUsingTrie();

        return m1.compareListsHelper(listA,listB) && m2.compareListsHelper(listB,listA);
    }


    public static void main(String args[]){
        List<String> userListA  = Arrays.asList("abc","cnn","msn","abc","abc");
        List<String> userListB  = Arrays.asList("abc","cnn","msn","abc","abc");
        MatchTwoListUsingTrie m = new MatchTwoListUsingTrie();
        System.out.println(m.compareList(userListA,userListB));
    }



}
