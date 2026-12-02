// clang-format off
// ============================================================================
// 234. 回文链表 - 方法一：快慢指针
//
// 【算法思路】
// 为在 O(1) 额外空间内判断单链表是否为回文，不能将节点值拷贝到数组中，而是直接在链表上比较前半段与反转后的后半段。
// 使用快慢指针定位中点：初始化 slow = head、fast = head.next，循环令 slow 走一步、fast 走两步，结束时 slow 停在前半段的最后一个节点（奇数长度时为正中节点，偶数长度时为左中点）。随后原地反转 slow.next 开始的后半段链表，最后双指针从 head 与反转后的尾节点 pre 出发同步对比即可。
//
// 【图示推演】
// 以 [1 -> 2 -> 3 -> 2 -> 1] 为例：
//   找中点: 初始 slow=1, fast=2 -> 一步后 slow=2, fast=2 -> 再一步 slow=3, fast=null
//   后半段起点 cur = slow.next = [2 -> 1]，原地反转为 pre = [1 -> 2 -> null]
//   双指针对比: pre=1 == head=1 -> pre=2 == head=2 -> pre 为空停止 => true。
//
// 【复杂度分析】
// 时间复杂度：O(n)，找中点、反转后半段以及逐节点比较均为线性扫描。
// 空间复杂度：O(1)，仅使用常数个链表指针。
// ============================================================================
// clang-format on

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
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;
        // 快慢指针推进直至 fast 到达链表尾部，确定中点位置 slow
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode cur = slow.next;
        // 切断前后半段并原地反转后半段，使 pre 成为原链表逆序的起点
        slow.next = null;
        ListNode pre = null;
        while (cur != null) {
            ListNode t = cur.next;
            cur.next = pre;
            pre = cur;
            cur = t;
        }
        // 以较短或等长的后半段 pre 为准，依次比对前后两端对应节点值
        while (pre != null) {
            if (pre.val != head.val) {
                return false;
            }
            pre = pre.next;
            head = head.next;
        }
        return true;
    }
}