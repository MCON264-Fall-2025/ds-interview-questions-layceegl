package edu.touro.mcon264.l8_intersection;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    // Helper to create list and optionally attach intersection node
    private Solution.ListNode createList(int[] vals, Solution.ListNode intersection) {
        Solution.ListNode head = null, tail = null;
        for (int val : vals) {
            Solution.ListNode newNode = new Solution.ListNode(val);
            if (head == null) head = newNode;
            else tail.next = newNode;
            tail = newNode;
        }
        if (tail != null) tail.next = intersection;
        return head;
    }

    @Test
    void testIntersectionFound() {
        Solution.ListNode intersectNode = new Solution.ListNode(5);
        intersectNode.next = new Solution.ListNode(7);
        Solution.ListNode headA = createList(new int[]{1, 2, 3}, intersectNode);
        Solution.ListNode headB = createList(new int[]{9, 8}, intersectNode);

        assertEquals(intersectNode, Solution.getIntersectionNodeLengthAlignment(headA, headB));
        assertEquals(intersectNode, Solution.getIntersectionNodeHashing(headA, headB));
    }

    @Test
    void testNoIntersection() {
        Solution.ListNode headA = createList(new int[]{1, 2, 3}, null);
        Solution.ListNode headB = createList(new int[]{4, 5, 6}, null);

        assertNull(Solution.getIntersectionNodeLengthAlignment(headA, headB));
        assertNull(Solution.getIntersectionNodeHashing(headA, headB));
    }

    @Test
    void testOneListEmpty() {
        Solution.ListNode headA = null;
        Solution.ListNode headB = createList(new int[]{1, 2, 3}, null);

        assertNull(Solution.getIntersectionNodeLengthAlignment(headA, headB));
        assertNull(Solution.getIntersectionNodeHashing(headA, headB));
    }
}
