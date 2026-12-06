import java.util.*;
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}
class Main {
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val < 0) {
                list1 = list1.next;
            }
            else if (list2.val < 0) {
                list2 = list2.next;
            }
            else if (list1.val <= list2.val) {
                temp.next = list1;
                list1 = list1.next;
                temp = temp.next;
            }
            else {
                temp.next = list2;
                list2 = list2.next;
                temp = temp.next;
            }
        }
        while (list1 != null) {
            if (list1.val >= 0) {
                temp.next = list1;
                temp = temp.next;
            }
            list1 = list1.next;
        }
        while (list2 != null) {
            if (list2.val >= 0) {
                temp.next = list2;
                temp = temp.next;
            }
            list2 = list2.next;
        }
        temp.next = null;
        return dummy.next;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        ListNode list1 = new ListNode(0);
        ListNode tail1 = list1;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            tail1.next = new ListNode(x);
            tail1 = tail1.next;
        }
        ListNode list2 = new ListNode(0);
        ListNode tail2 = list2;
        for (int i = 0; i < m; i++) {
            int x = sc.nextInt();
            tail2.next = new ListNode(x);
            tail2 = tail2.next;
        }
        ListNode result = mergeTwoLists(list1.next, list2.next);
        if (result == null) {
            System.out.println("[]");
        } else {
            while (result != null) {
                System.out.print(result.val);
                result = result.next;

                if (result != null) {
                    System.out.print(" ");
                }}}}}
            
        
    

