package com.spsoft.interview;
/* Bofa */
/* Given an integer array create a linked list from it and then remove duplicates */

import java.util.List;

public class DuplicateRemovalOnList {

    private static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    //int [] input = {1,1,2, 3, 4,4,5,5,5,6,7,7,7};
    public static ListNode deleteDuplicates(ListNode head){
        ListNode currentNode = head;

        while(currentNode != null && currentNode.next != null){
            if(currentNode.val == currentNode.next.val){
                currentNode.next = currentNode.next.next;
            }
            else
                currentNode = currentNode.next;
        }

        return head;
    }

    private static ListNode createList(int[] input) {
        if(input == null || input.length ==0)
            return null;
        ListNode head = new ListNode(input[0]);
        ListNode prev = head;
        for(int i = 1; i < input.length; i++){
            prev.next = new ListNode(input[i]);
            prev = prev.next;
        }
        return head;
    }

    private static void printList(ListNode head){
        System.out.println("Printing List: ");
        while(head != null){
            System.out.print(head.val+" ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int [] input = {1,1,2, 3, 4,4,5,5,5,6,7,7,7};

        ListNode head = createList(input);

        printList(head);

        ListNode resultNode = deleteDuplicates(head);

        printList(resultNode);

    }

}