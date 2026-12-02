// ============================================================================
// 24. 两两交换链表中的节点 - 方法一：递归
//
// 【算法思路】
// 链表两两交换具有天然的递归子结构：交换前两个节点后，从第三个节点开始的子链表与原问题完全同构。
// 若当前不足两个节点（head 为空或 head->next 为空），则无法成对交换，直接返回 head 作为递归出口。
// 否则先递归交换 head->next->next 得到新子链表头 t，再令第二个节点 p 指向 head、head 指向 t，返回新头 p。
//
// 【图示推演】
// head: 1 -> 2 -> 3 -> 4 -> null
//   1) 递归处理 3->4: 返回 t = 4 -> 3 -> null
//   2) 记录 p = head.next (节点 2)
//   3) 重接指针: p(2) -> head(1) -> t(4 -> 3 -> null)
//   4) 返回 p: 2 -> 1 -> 4 -> 3 -> null
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被处理一次。
// 空间复杂度：O(n)，递归调用栈深度为 n ╱ 2。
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
 * @return {ListNode}
 */
var swapPairs = function (head) {
    // 递归终止条件：节点数小于 2 无法交换
    if (!head || !head.next) {
        return head;
    }
    // 递归处理后续部分并保存新头 t
    const t = swapPairs(head.next.next);
    const p = head.next;
    // 将当前对的第二个节点 p 指向第一个节点 head
    p.next = head;
    // 将 head 连接到后续已完成交换的链表 t
    head.next = t;
    return p;
};
