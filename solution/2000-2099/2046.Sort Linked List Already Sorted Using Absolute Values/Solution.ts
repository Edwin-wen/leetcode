// ============================================================================
// 2046. 给按照绝对值排序的链表排序 - 方法一：头插法
// 【算法思路】
// 原链表已按节点绝对值升序排列，这意味着非负数节点本身已经有序，而负数节点的绝对值越大其真实值越小，因此越靠后的负数应排在越前面。
// 维护已排序部分的头节点 head 以及当前遍历节点 curr 及其前驱 prev：遇到负数节点时将其从原位置摘除并头插到 head 之前；遇到非负数节点则直接后移指针。
// 【图示推演】
// 示例：head = [0, 2, -5, 5, 10, -10]
//   curr=2 (>=0)：保持原位 -> [0, 2, -5, 5, 10, -10]
//   curr=-5 (<0)：头插至最前 -> [-5, 0, 2, 5, 10, -10]
//   curr=5, 10 (>=0)：保持原位
//   curr=-10 (<0)：头插至最前 -> [-10, -5, 0, 2, 5, 10]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度，每个节点仅访问一次。
// 空间复杂度：O(1)，原地修改链表指针。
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

function sortLinkedList(head: ListNode | null): ListNode | null {
    let [prev, curr] = [head, head.next];
    while (curr !== null) {
        // 遇到负数节点，摘除并头插到当前头节点之前
        if (curr.val < 0) {
            const t = curr.next;
            // 更新 prev.next 跳过 curr，防止链表断裂
            prev.next = t;
            curr.next = head;
            head = curr;
            curr = t;
        } else {
            // 非负数节点无需调整，继续向后推进
            [prev, curr] = [curr, curr.next];
        }
    }
    return head;
}
