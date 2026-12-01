/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        if(l1.val == 0)return l2;
        if(l2.val == 0)return l1;
        Stack<ListNode> s1 = new Stack<>();
        Stack<ListNode> s2 = new Stack<>();
        while(l1 != null)
        {
            s1.push(l1);
            l1 = l1.next;
        }
        while(l2!=null)
        {
            s2.push(l2);
            l2 = l2.next;
        }
        int carry=0;ListNode res = null;
        while(!s1.empty() || !s2.empty())
        {
            if(!s1.empty() && !s2.empty())
            {
                int v1 = s1.pop().val,v2 = s2.pop().val;
                res= new ListNode((v1+v2+carry)%10,res);
                carry = (v1+v2+carry)/10;
            }
            else if(!s1.empty())
            {
                int v1 = s1.pop().val;
                res = new ListNode((v1+carry)%10,res);
                carry = (v1+carry)/10;
            }
            else
            {
                int v1 = s2.pop().val;
                res = new ListNode((v1+carry)%10,res);
                carry = (v1+carry)/10;
            }
        }
        if(carry!=0)
        {
            res = new ListNode(carry,res);
        }
        return res;
    }
}