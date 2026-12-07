// ============================================================================
// 206. 反转链表 - 方法二：递归反转
//
// 【题目描述】
// 给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5]
// 输出：[5,4,3,2,1]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2]
// 输出：[2,1]
//
// 示例 3：
//
// 输入：head = []
// 输出：[]
//
// 提示：
//
// - 链表中节点的数目范围是 [0, 5000]
//
// - -5000
//
// 进阶：链表可以选用迭代或递归方式完成反转。你能否用两种方法解决这道题？
//
// 【算法思路】
// 递归终止条件为链表为空或仅有一个节点（head == null || head.next == null），此时直接返回 head 作为新头节点。
// 先递归反转 head.next 开始的子链表，得到新的链表头 ans；此时原 head.next 已成为反转后子链表的尾节点。
// 令 head.next.next = head 将 head 接到新尾之后，并断开 head.next = null 防止产生环。
//
// 【图示推演】
// 例：1 -> 2 -> 3 -> null
//   递归至最深层：3 无后继，返回 ans = 3
//   回溯到 2：2.next(3).next = 2, 2.next = null  => 3 -> 2 -> null
//   回溯到 1：1.next(2).next = 1, 1.next = null  => 3 -> 2 -> 1 -> null
//   返回 ans = 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，递归深度为链表长度 n。
// 空间复杂度：O(n)，递归调用栈占用 O(n) 空间。
//
// 【语言实现说明】
// TypeScript 版本采用尾递归辅助函数 rev(pre, cur) 逐层前推翻转指针，而非后序回溯反转。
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
// 尾递归辅助函数：将 cur 接到已反转部分 pre 之前
const rev = (pre: ListNode | null, cur: ListNode | null): ListNode | null => {
    if (cur == null) {
        return pre;
    }
    // 暂存 cur.next 并把 cur.next 指向 pre，继续递归处理 next
    const next = cur.next;
    cur.next = pre;
    return rev(cur, next);
};

function reverseList(head: ListNode | null): ListNode | null {
    if (head == null) {
        return head;
    }
    const next = head.next;
    // 先断开原头节点的 next 避免首尾成环，再启动递归
    head.next = null;
    return rev(head, next);
}
