// ============================================================================
// 21. 合并两个有序链表 - 方法一：递归
//
// 【题目描述】
// 将两个升序链表合并为一个新的 升序 链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：l1 = [1,2,4], l2 = [1,3,4]
// 输出：[1,1,2,3,4,4]
//
// 示例 2：
//
// 输入：l1 = [], l2 = []
// 输出：[]
//
// 示例 3：
//
// 输入：l1 = [], l2 = [0]
// 输出：[0]
//
// 提示：
//
// - 两个链表的节点数目范围是 [0, 50]
//
// - -100
//
// - l1 和 l2 均按 非递减顺序 排列
//
// 【算法思路】
// 两条链表均已按非递减排列，合并结果的下一个节点必然是当前两条链表头节点中的较小者。
// 选定较小头节点后，剩余部分依然是两条有序链表，与原问题完全同构，因此可用递归求解：
// 每次把较小头节点的 next 指向「剩余两表递归合并后的新头」，当任一链表为空时直接返回另一条链表。
//
// 【图示推演】
// l1: 1 -> 2 -> 4,  l2: 1 -> 3 -> 4
//   merge(1,1): l1.val <= l2.val 选 l1(1) -> merge(2, 1)
//   merge(2,1): l2.val <  l1.val 选 l2(1) -> merge(2, 3)
//   merge(2,3): l1.val <= l2.val 选 l1(2) -> merge(4, 3)
//   ... 触底返回 null 后逐层回溯串联: 1 -> 1 -> 2 -> 3 -> 4 -> 4
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，每次递归至少消耗一个节点，共调用 m + n 次。
// 空间复杂度：O(m + n)，递归调用栈的深度最多为两条链表长度之和。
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

function mergeTwoLists(list1: ListNode | null, list2: ListNode | null): ListNode | null {
    // 递归边界：任一链表为空时直接返回另一条
    if (list1 == null || list2 == null) {
        return list1 || list2;
    }
    // 选择值更小的头节点作为当前合并结果的头部
    if (list1.val < list2.val) {
        // 递归合并 list1.next 与 list2，并接到 list1.next
        list1.next = mergeTwoLists(list1.next, list2);
        return list1;
    } else {
        // 递归合并 list1 与 list2.next，并接到 list2.next
        list2.next = mergeTwoLists(list1, list2.next);
        return list2;
    }
}
