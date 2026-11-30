import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();

        ListNode l1Ex1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode l2Ex1 = new ListNode(1, new ListNode(3, new ListNode(4)));
        System.out.print("Example 1 (ListNode): ");
        printList(solution.mergeTwoLists(l1Ex1, l2Ex1));

        ListNode l1Ex2 = null;
        ListNode l2Ex2 = null;
        System.out.print("Example 2 (ListNode): ");
        printList(solution.mergeTwoLists(l1Ex2, l2Ex2));

        ListNode l1Ex3 = null;
        ListNode l2Ex3 = new ListNode(0);
        System.out.print("Example 3 (ListNode): ");
        printList(solution.mergeTwoLists(l1Ex3, l2Ex3));

        System.out.println();

        LinkedList<Integer> list1 = new LinkedList<>(Arrays.asList(1, 2, 4));
        LinkedList<Integer> list2 = new LinkedList<>(Arrays.asList(1, 3, 4));
        LinkedList<Integer> merged1 = new LinkedList<>(list1);
        merged1.addAll(list2);
        Collections.sort(merged1);
        System.out.println("Example 1 (LinkedList): " + merged1);

        LinkedList<Integer> empty1 = new LinkedList<>();
        LinkedList<Integer> empty2 = new LinkedList<>();
        LinkedList<Integer> merged2 = new LinkedList<>(empty1);
        merged2.addAll(empty2);
        Collections.sort(merged2);
        System.out.println("Example 2 (LinkedList): " + merged2);

        LinkedList<Integer> empty3 = new LinkedList<>();
        LinkedList<Integer> single = new LinkedList<>(Collections.singletonList(0));
        LinkedList<Integer> merged3 = new LinkedList<>(empty3);
        merged3.addAll(single);
        Collections.sort(merged3);
        System.out.println("Example 3 (LinkedList): " + merged3);
    }

    private static void printList(ListNode head) {
        System.out.print("[");
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) {
                System.out.print(", ");
            }
            current = current.next;
        }
        System.out.println("]");
    }
}