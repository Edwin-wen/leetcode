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
//
// 【语言实现说明】
// 本实现使用 while (fast && fast.next) 使 slow 停在后半段首节点（如 [1,2,3,4] 中的 3），断开 slow.next 后逆序后半段并保留 slow 作为公共尾节点；最终 right 指向原尾节点，以 while (right.next) 合并即可自然收束于中间节点 slow。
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

/**
 Do not return anything, modify head in-place instead.
 */
function reorderList(head: ListNode | null): void {
    let slow = head;
    let fast = head;
    // 快慢指针寻找到中点 slow（偶数长度时偏右）
    while (fast && fast.next) {
        slow = slow.next;
        fast = fast.next.next;
    }

    // 从 slow.next 起就地反转尾链，结束后 slow 指向反转后的尾段表头
    let next = slow.next;
    slow.next = null;
    while (next) {
        [next.next, slow, next] = [slow, next, next.next];
    }

    let left = head;
    let right = slow;
    // 只要 right.next 非空，说明尚未抵达共享中间节点，继续穿插合并
    while (right.next) {
        const next = left.next;
        left.next = right;
        right = right.next;
        left.next.next = next;
        left = left.next.next;
    }
}
