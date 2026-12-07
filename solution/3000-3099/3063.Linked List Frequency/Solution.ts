// ============================================================================
// 3063. 链表频率 - 方法一：哈希表
//
// 【算法思路】
// 第一遍遍历原链表，用哈希表 cnt 统计每个不同节点值的出现次数。
// 由于结果链表对频次的排列顺序没有要求，创建一个虚拟头节点 dummy，
// 遍历哈希表中的所有频次值，采用头插法（dummy.next = new Node(val, dummy.next)）
// 依次构造新链表，最后返回 dummy.next。
//
// 【图示推演】
// 以 head = [1, 1, 2, 1, 2, 3] 为例：
//   哈希表统计结果：cnt = {1: 3, 2: 2, 3: 1}
//   头插法构造新链表：dummy -> 3 -> null => dummy -> 2 -> 3 => dummy -> 1 -> 2 -> 3
// 返回 dummy.next（即 [1, 2, 3] 或其任意排列）。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为原链表长度，统计与建表各需线性时间。
// 空间复杂度：O(n)，哈希表最多存储 n 个不同元素。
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

function frequenciesOfElements(head: ListNode | null): ListNode | null {
    const cnt: Map<number, number> = new Map();
    // 遍历原链表，用哈希表统计每个元素值的出现频次
    for (; head; head = head.next) {
        cnt.set(head.val, (cnt.get(head.val) || 0) + 1);
    }
    const dummy = new ListNode();
    // 遍历频次值，采用头插法构造结果链表
    for (const val of cnt.values()) {
        dummy.next = new ListNode(val, dummy.next);
    }
    // 返回虚拟头节点的下一个节点作为新链表头
    return dummy.next;
}
