package com.spsoft.interview;

/* Given two strings A and B, Find out taking letters from A, how many times we can make String B */
/* Amex */
public class WordFormationCount {

    public static void main(String args[]){
        String str="datatumdatadatumadat";
        String word="data";
        System.out.println(getWordFormationCount(str,word));
    }

    public static int getWordFormationCount(String str, String word) {
        int [] arr = new int[256];
        for(char c : str.toCharArray()){
            arr[c]++;
        }

        boolean isValidCount = true;
        int count=0;
        while(isValidCount){

            for(char c: word.toCharArray()){
                arr[c]--;
            }

            for(char c: word.toCharArray()){
                if(arr[c] < 0){
                    isValidCount = false;
                }
            }
            if(isValidCount)
                count++;
        }

        return count;

    }


}
