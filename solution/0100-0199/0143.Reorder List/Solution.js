// ============================================================================
// 143. 重排链表 - 方法一：快慢指针 + 反转链表 + 合并链表
//
// 【题目描述】
// 给定一个单链表 L 的头节点 head ，单链表 L 表示为：
//
// L_0 → L_1 → … → L_n - 1 → L_n
//
// 请将其重新排列后变为：
//
// L_0 → L_n → L_1 → L_n - 1 → L_2 → L_n - 2 → …
//
// 不能只是单纯的改变节点内部的值，而是需要实际的进行节点交换。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4]
// 输出：[1,4,2,3]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5]
// 输出：[1,5,2,4,3]
//
// 提示：
//
// - 链表的长度范围为 [1, 5 * 10^4]
//
// - 1 <= node.val <= 1000
//
// 【算法思路】
// 目标是将 L0->L1->...->Ln 重排为 L0->Ln->L1->Ln-1->...。
// 1. 快慢指针定位链表中点 slow，并将中点后的后半段链表从 slow->next 处断开；
// 2. 原地反转后半段链表，得到倒序链表 pre；
// 3. 将前半段链表 cur 与反转后的后半段链表 pre 交替穿插合并。
//
// 【图示推演】
// 以 head = [1, 2, 3, 4, 5] 为例：
// 1. 找中点并断开：前半段 1->2->3，后半段 4->5
// 2. 反转后半段：pre = 5->4
// 3. 交替合并：
//    第1轮：1->5->2->3 (剩余 pre=4)
//    第2轮：1->5->2->4->3 (pre=null，合并完成)
//
// 【复杂度分析】
// 时间复杂度：O(n)，找中点、反转后半段、合并两链表各线性扫描一次。
// 空间复杂度：O(1)，全部操作通过原地调整指针完成。
// ============================================================================

/**
 * Definition for singly-linked list.
 * function ListNode(val, next) {
 *     this.val = (val===undefined ? 0 : val)
 *     this.next = (next===undefined ? null : next)
 * }
 */
/**
 * @param {ListNode} head
 * @return {void} Do not return anything, modify head in-place instead.
 */
var reorderList = function (head) {
    let slow = head;
    let fast = head;
    // 快慢指针寻找到中点 slow
    while (fast.next && fast.next.next) {
        slow = slow.next;
        fast = fast.next.next;
    }

    // 取出后半段首节点并将 slow.next 断开
    let cur = slow.next;
    slow.next = null;

    let pre = null;
    // 原地逆序后半段链表
    while (cur) {
        const t = cur.next;
        cur.next = pre;
        pre = cur;
        cur = t;
    }
    cur = head;

    // 将后半段节点逐个穿插到前半段链表中
    while (pre) {
        const t = pre.next;
        pre.next = cur.next;
        cur.next = pre;
        cur = pre.next;
        pre = t;
    }
};
