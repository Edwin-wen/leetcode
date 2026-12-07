// ============================================================================
// 234. 回文链表 - 方法一：快慢指针
//
// 【题目描述】
// 给你一个单链表的头节点 head ，请你判断该链表是否为回文链表。如果是，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,2,1]
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2]
// 输出：false
//
// 提示：
//
// - 链表中节点数目在范围[1, 10^5] 内
//
// - 0 <= Node.val <= 9
//
// 进阶：你能否用 O(n) 时间复杂度和 O(1) 空间复杂度解决此题？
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

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     val: number
 *     next: ListNode | null
 *     constructor(val?: number, next?: ListNode | null) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.next = (next===undefined ? null : next)
 *     }
 * }
 */

function isPalindrome(head: ListNode | null): boolean {
    let slow: ListNode = head,
        fast: ListNode = head.next;
    // 快慢指针寻中点，停止时 slow 指向前半段最后一个节点
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    let cur: ListNode = slow.next;
    // 截断前半段尾指针并对后半段执行原地链表反转
    slow.next = null;
    let prev: ListNode = null;
    while (cur != null) {
        let t: ListNode = cur.next;
        cur.next = prev;
        prev = cur;
        cur = t;
    }
    // 同步推进 head 与反转后的后半段首节点 prev，逐一校验回文性
    while (prev != null) {
        if (prev.val != head.val) return false;
        prev = prev.next;
        head = head.next;
    }
    return true;
}
