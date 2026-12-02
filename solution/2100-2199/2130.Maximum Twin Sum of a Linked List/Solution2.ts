// ============================================================================
// 2130. 链表最大孪生和 - 方法二：快慢指针 + 反转链表 + 双指针
// 【算法思路】
// 为了将空间复杂度优化至 O(1)，使用快慢指针定位链表中点，将链表分为前后两半。
// 原地反转后半段链表，再用双指针同步遍历前半段与反转后的后半段，每步计算对应节点值之和并维护最大值。
// 【图示推演】
// 以 head = [5, 4, 2, 1] 为例：
//   快慢指针分半: 前半段 5 -> 4，后半段 2 -> 1
//   反转后半段: 1 -> 2
//   同步遍历相加: (5 + 1 = 6), (4 + 2 = 6) -> 返回 6
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为链表的节点数。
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

function pairSum(head: ListNode | null): number {
    let fast = head;
    let slow = head;
    // 快慢指针定位后半段起始节点 slow
    while (fast) {
        fast = fast.next.next;
        slow = slow.next;
    }
    let prev = null;
    while (slow) {
        // 原地反转后半段链表，prev 指向反转后的头节点
        const next = slow.next;
        slow.next = prev;
        prev = slow;
        slow = next;
    }
    let left = head;
    let right = prev;
    let ans = 0;
    while (left && right) {
        // 双指针同步遍历前半段与反转后的后半段，更新最大孪生和
        ans = Math.max(ans, left.val + right.val);
        left = left.next;
        right = right.next;
    }
    return ans;
}
