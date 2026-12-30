package assignment_1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;

public class Assignment1Solutions {

    // ==================== Array Questions (1 - 4) ====================

    // Q1: Write a program to clone an array
    public static int[] cloneArray(int[] arr) {
        if (arr == null) return null;
        return arr.clone();
    }

    // Q2: Write a program in Java to remove a random element from an array
    public static int[] removeRandomElement(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];
        Random rand = new Random();
        int indexToRemove = rand.nextInt(arr.length);
        return removeAtIndex(arr, indexToRemove);
    }

    // Q3: Write a program in Java to remove a specific element from an array (first occurrence)
    public static int[] removeSpecificElement(int[] arr, int target) {
        if (arr == null || arr.length == 0) return arr;
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                break;
            }
        }
        if (index == -1) return arr.clone();
        return removeAtIndex(arr, index);
    }

    private static int[] removeAtIndex(int[] arr, int index) {
        int[] result = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index) {
                result[j++] = arr[i];
            }
        }
        return result;
    }

    // Q4: Write a Java program to reverse an array
    public static void reverseArray(int[] arr) {
        if (arr == null) return;
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    // ==================== Singly Linked List Questions (5 - 9) ====================

    static class SinglyNode {
        int data;
        SinglyNode next;
        SinglyNode(int data) { this.data = data; }
    }

    // Q5: Write a function to concatenate two linked lists
    public static SinglyNode concatenate(SinglyNode list1, SinglyNode list2) {
        if (list1 == null) return list2;
        SinglyNode current = list1;
        while (current.next != null) {
            current = current.next;
        }
        current.next = list2;
        return list1;
    }

    // Q6: Write a function to rotate a linked list to the right by k places (k >= 0)
    public static SinglyNode rotateRight(SinglyNode head, int k) {
        if (head == null || head.next == null || k == 0) return head;

        int length = 1;
        SinglyNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k = k % length;
        if (k == 0) return head;

        // Make it circular temporarily
        tail.next = head;

        int stepsToNewTail = length - k;
        SinglyNode newTail = head;
        for (int i = 1; i < stepsToNewTail; i++) {
            newTail = newTail.next;
        }

        SinglyNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }

    // Q7: Write a function to search for element in singly linked list and return its position (1-based; -1 if not found)
    public static int searchPositionSingly(SinglyNode head, int target) {
        int position = 1;
        SinglyNode current = head;
        while (current != null) {
            if (current.data == target) return position;
            current = current.next;
            position++;
        }
        return -1;
    }

    // Q8: Write a function to find the index of a given data value in a linked list (0-based; -1 if not found)
    public static int indexOfSingly(SinglyNode head, int target) {
        int index = 0;
        SinglyNode current = head;
        while (current != null) {
            if (current.data == target) return index;
            current = current.next;
            index++;
        }
        return -1;
    }

    // Q9: Write a function to remove at specific position from singly linked list (0-based)
    public static SinglyNode removeAtPositionSingly(SinglyNode head, int position) {
        if (head == null || position < 0) return head;
        if (position == 0) return head.next;

        SinglyNode current = head;
        for (int i = 0; i < position - 1 && current.next != null; i++) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
        }
        return head;
    }

    // ==================== Doubly Linked List Questions (10 - 12) ====================

    static class DoublyNode {
        int data;
        DoublyNode prev;
        DoublyNode next;
        DoublyNode(int data) { this.data = data; }
    }

    // Q10: Write a function to remove duplicates elements from doubly Linked List
    public static DoublyNode removeDuplicatesDoubly(DoublyNode head) {
        if (head == null) return null;
        HashSet<Integer> seen = new HashSet<>();
        DoublyNode current = head;

        while (current != null) {
            if (seen.contains(current.data)) {
                DoublyNode nextNode = current.next;
                if (current.prev != null) current.prev.next = current.next;
                if (current.next != null) current.next.prev = current.prev;
                current = nextNode;
            } else {
                seen.add(current.data);
                current = current.next;
            }
        }
        return head;
    }

    // Q11: Write a function to traverse a doubly linked list in reverse and print all the elements
    public static void printReverseDoubly(DoublyNode head) {
        if (head == null) return;
        DoublyNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }
        System.out.println();
    }

    // Q12: Write a function to search for an element in a doubly linked list
    public static boolean searchDoubly(DoublyNode head, int target) {
        DoublyNode current = head;
        while (current != null) {
            if (current.data == target) return true;
            current = current.next;
        }
        return false;
    }

    // ==================== Circular Linked List Questions (13 - 16) ====================

    static class CircularNode {
        int data;
        CircularNode next;
        CircularNode(int data) { this.data = data; }
    }

    // Q13: Write a function to insert a node at a specific position in a circular linked list (0-based)
    public static CircularNode insertAtPositionCircular(CircularNode head, int data, int position) {
        CircularNode newNode = new CircularNode(data);
        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }

        if (position <= 0) {
            CircularNode tail = head;
            while (tail.next != head) tail = tail.next;
            newNode.next = head;
            tail.next = newNode;
            return newNode;
        }

        CircularNode current = head;
        int count = 0;
        while (count < position - 1 && current.next != head) {
            current = current.next;
            count++;
        }
        newNode.next = current.next;
        current.next = newNode;
        return head;
    }

    // Q14: Write a function to delete a node from a specific position in a circular linked list (0-based)
    public static CircularNode deleteAtPositionCircular(CircularNode head, int position) {
        if (head == null || position < 0) return head;

        if (head.next == head && position == 0) {
            return null;
        }

        CircularNode tail = head;
        while (tail.next != head) tail = tail.next;

        if (position == 0) {
            tail.next = head.next;
            return head.next;
        }

        CircularNode prev = head;
        CircularNode current = head.next;
        int index = 1;
        while (current != head && index < position) {
            prev = current;
            current = current.next;
            index++;
        }

        if (current != head) {
            prev.next = current.next;
        }
        return head;
    }

    // Q15: Write a function to search for an element in a circular linked list
    public static boolean searchCircular(CircularNode head, int target) {
        if (head == null) return false;
        CircularNode current = head;
        do {
            if (current.data == target) return true;
            current = current.next;
        } while (current != head);
        return false;
    }

    // Q16: Write a function to split a circular linked list into two halves
    public static CircularNode[] splitCircularList(CircularNode head) {
        CircularNode[] halves = new CircularNode[2];
        if (head == null) return halves;

        CircularNode slow = head;
        CircularNode fast = head;

        while (fast.next != head && fast.next.next != head) {
            fast = fast.next.next;
            slow = slow.next;
        }

        // If even number of nodes, move fast to last node
        if (fast.next.next == head) {
            fast = fast.next;
        }

        CircularNode head1 = head;
        CircularNode head2 = slow.next;

        // Make second half circular
        fast.next = head2;
        // Make first half circular
        slow.next = head1;

        halves[0] = head1;
        halves[1] = head2;
        return halves;
    }

    // Quick verification
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40};
        System.out.println("Clone: " + Arrays.toString(cloneArray(arr)));
        System.out.println("Remove 30: " + Arrays.toString(removeSpecificElement(arr, 30)));
        reverseArray(arr);
        System.out.println("Reversed: " + Arrays.toString(arr));
    }
}