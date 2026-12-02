// ============================================================================
// 142. 环形链表 II - 方法一：快慢指针
//
// 【算法思路】
// 第一阶段：快指针 fast 每次走 2 步、慢指针 slow 每次走 1 步。若 fast 遇空则无环；若相遇则说明有环。
// 设头节点到入环点距离为 x，入环点到相遇点为 y，相遇点回到入环点为 z，环长为 L = y + z。
// 相遇时 fast 走过 x + y + k*L，slow 走过 x + y，由 2*(x + y) = x + y + k*(y + z) 得 x = (k - 1)*L + z。
// 第二阶段：令指针 ans 从 head 出发，与处于相遇点的 slow 同速每次走 1 步，经过 x 步后两者必在入环点相遇。
//
// 【图示推演】
// head --(x)--> [入环点] --(y)--> [相遇点] --(z)--> [入环点]
// 以 [3, 2, 0, -4], pos=1 为例：x=1, y=2, z=1, 环长 L=3
// 阶段1：slow=3->2->0->-4, fast=3->0->2->-4，在 -4 相遇
// 阶段2：ans=3, slow=-4；同步走 1 步后 ans=2, slow=2 -> 在入环点 2 相遇返回
//
// 【复杂度分析】
// 时间复杂度：O(n)，第一阶段至多 2n 步，第二阶段至多 x <= n 步。
// 空间复杂度：O(1)，仅使用常数个指针变量。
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

function detectCycle(head: ListNode | null): ListNode | null {
    // 慢指针每次 1 步、快指针每次 2 步探测环
    let [slow, fast] = [head, head];
    while (fast && fast.next) {
        slow = slow.next;
        fast = fast.next.next;
        // 首次相遇后开启第二阶段同速双指针
        if (slow === fast) {
            let ans = head;
            // ans 与 slow 在环入口汇合并返回该节点
            while (ans !== slow) {
                ans = ans.next;
                slow = slow.next;
            }
            return ans;
        }
    }
    return null;
}
