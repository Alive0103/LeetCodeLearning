/*
 * @lc app=leetcode.cn id=2 lang=java
 * @lcpr version=30201
 *
 * [2] 两数相加
 */

package leetcode.editor.cn;

import java.util.*;
import leetcode.editor.common.*;

public class AddTwoNumbers {

    // @lc code=start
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
            ListNode dummy = new ListNode(-1);
            ListNode p = dummy;
            ListNode p1 = l1;
            ListNode p2 = l2;
            int c = 0;
            while(p1 != null || p2 != null || c > 0) {
                int val = c;
                if(p1 != null){
                    val += p1.val;
                    p1 = p1.next;
                }
                if(p2 != null){
                    val += p2.val;
                    p2 = p2.next;
                }
                c = val / 10;
                val = val % 10;
                p.next = new ListNode(val);
                p = p.next;
            }
            return dummy.next;
        }
    }
    // @lc code=end
    
    public static void main(String[] args) {
        Solution solution = new AddTwoNumbers().new Solution();
        // put your test code here
        ListNode l1 = ListNode.createHead(new Integer[]{2,4,3});
        ListNode l2 = ListNode.createHead(new Integer[]{5,6,4});
        ListNode result = solution.addTwoNumbers(l1, l2);
        ListNode.print(result);
    }
}



/*
// @lcpr case=start
// [2,4,3]\n[5,6,4]\n
// @lcpr case=end

// @lcpr case=start
// [0]\n[0]\n
// @lcpr case=end

// @lcpr case=start
// [9,9,9,9,9,9,9]\n[9,9,9,9]\n
// @lcpr case=end

 */

