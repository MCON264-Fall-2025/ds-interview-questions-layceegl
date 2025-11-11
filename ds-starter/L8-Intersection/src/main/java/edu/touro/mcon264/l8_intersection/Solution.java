package edu.touro.mcon264.l8_intersection;

import java.util.HashSet;

public class Solution {
    // Definition for singly-linked list node
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // Length Alignment Method
    public static ListNode getIntersectionNodeLengthAlignment(ListNode headA, ListNode headB) {
        int lengthA = getLength(headA);
        int lengthB = getLength(headB);

        while (lengthA > lengthB) {
            headA = headA.next;
            lengthA--;
        }
        while (lengthB > lengthA) {
            headB = headB.next;
            lengthB--;
        }

        while (headA != null && headB != null) {
            if (headA == headB) {
                return headA;
            }
            headA = headA.next;
            headB = headB.next;
        }
        return null; // No intersection
    }

    // Hashing Method
    public static ListNode getIntersectionNodeHashing(ListNode headA, ListNode headB) {
        HashSet<ListNode> visited = new HashSet<>();

        ListNode current = headA;
        while (current != null) {
            visited.add(current);
            current = current.next;
        }

        current = headB;
        while (current != null) {
            if (visited.contains(current)) {
                return current; // Intersection found
            }
            current = current.next;
        }

        return null; // No intersection
    }

    // Helper to get length of a linked list
    private static int getLength(ListNode head) {
        int length = 0;
        ListNode current = head;
        while (current != null) {
            length++;
            current = current.next;
        }
        return length;
    }
}
