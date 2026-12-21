package com.spsoft.interview;

import java.util.ArrayList;
import java.util.List;

public class SwapNumbers {



    public class Main {
        public static void main(String[] args) {
            System.out.println(swapIndex("1 2 3 4 5 6 7 8 9 : 0-8"));
            System.out.println(swapIndex("1 2 3 4 5 6 7 8 9 10 : 0-1, 1-3"));
            System.out.println(swapIndex("95 10 66 91 52 7 11 66 57 45 6 38 82 74 81 39 86 : 11-11, 15-14, 13-1, 8-13, 14-2, 13-4, 12-8, 7-5"));
            // actual:9 6 5 0 5 1 9 6 1 2 7 1 5 6 1 6 7 4 5 6 3 8 8 2 7 4 8 1 3 9 8 6
            //expected: 95 74 39 91 57 66 11 7 82 45 6 38 10 52 66 81 86
        }
        public static String swapIndex(String input){
            int indexOfColon = -1;
            int [] numbers;

            List<Integer> listNumbers = new ArrayList<>();

            for(int i=0; i< input.length(); i++){ //str is not defined
                if(input.charAt(i)== ':')
                {
                    indexOfColon = i;
                    break;
                }
                if(input.charAt(i) != ' ')
                    listNumbers.add(Integer.parseInt(String.valueOf(input.charAt(i)))); //list is not defined
            }

            String swaps = input.substring(indexOfColon+1,input.length());
            //0-1,1-3
            String lines[] = swaps.split(",",-1);

            int [] x = new int[listNumbers.size()]; //listNumbers has no length property

            for(int i=0; i < x.length;i++){
                x[i] = listNumbers.get(i);
            }

            for(String line: lines){
                String[] indexes = line.split("-",-1);
                int p1 =  Integer.parseInt(indexes[0].trim());
                int p2 =  Integer.parseInt(indexes[1].trim());
                int temp = x[p1];
                x[p1] = x[p2];
                x[p2] = temp;
            }

            StringBuilder sb = new StringBuilder();

            for(int p : x){
                sb.append(p);
                sb.append(' ');
            }

            return sb.substring(0,sb.length()-1);



        }
    }




/**Swap Elements
 Programing challenge description:
 You are given a list of numbers which is supplemented with positions that have to be swapped.
 Input:
 Your program should read lines from standard input. Each line contains a list of space-delimited numbers, followed by a colon, followed by the indexes to be swapped.
 The first position in the list is at index 0. If there is more than one pair of indexes to be swapped, process each pair in the order they appear in the input, left to right.

 Output:
 Print the new list.


 Test 1
 Test Input
 Download Test 1 Input
 1 2 3 4 5 6 7 8 9 : 0-8
 Expected Output
 Download Test 1 Output
 9 2 3 4 5 6 7 8 1
 Test 2
 Test Input
 Download Test 2 Input
 1 2 3 4 5 6 7 8 9 10 : 0-1, 1-3
 Expected Output
 Download Test 2 Output
 2 4 3 1 5 6 7 8 9 10
 Exception in thread "main" java.lang.NumberFormatException: For input string: " 0"
 at java.base/java.lang.NumberFormatException.forInputString(NumberFormatException.java:67)
 at java.base/java.lang.Integer.parseInt(Integer.java:648)
 at java.base/java.lang.Integer.parseInt(Integer.java:778)
 at Main.swapIndex(Main.java:36)
 at Main.main(Main.java:6)

 Process finished with exit code 1
 */



}
