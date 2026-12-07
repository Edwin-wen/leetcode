// ============================================================================
// 206. 反转链表 - 方法一：迭代（头插法 / 双指针反转）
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
// 顺序遍历原链表的每个节点，通过修改 next 指针方向实现原地反转。
// 头插法引入虚拟头节点 dummy，每次取出当前节点 curr（先暂存 next = curr.next 防断链），将 curr 插入 dummy 之后（curr.next = dummy.next; dummy.next = curr）。
// 等价地，也可省略 dummy 直接维护前驱指针 pre，将 curr.next 指向 pre 并整体右移。
//
// 【图示推演】
// 例：1 -> 2 -> 3 -> null（头插法）
//   初始：dummy -> null, curr = 1
//   处理 1：dummy -> 1 -> null, curr = 2
//   处理 2：dummy -> 2 -> 1 -> null, curr = 3
//   处理 3：dummy -> 3 -> 2 -> 1 -> null, curr = null
//   返回 dummy.next 即为 3 -> 2 -> 1
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅访问并改指针一次。
// 空间复杂度：O(1)，只使用常数个辅助指针。
//
// 【语言实现说明】
// TypeScript 版本未使用 dummy 节点，而是维护 pre 与 cur 双指针就地翻转链表。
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

function reverseList(head: ListNode | null): ListNode | null {
    if (head == null) {
        return head;
    }
    // pre 始终指向当前已反转部分的新头节点
    let pre = null;
    let cur = head;
    while (cur != null) {
        // 暂存 cur.next，防止反转指针后找不到剩余节点
        const next = cur.next;
        // 将 cur.next 反向指向 pre，并同步推进 pre 与 cur
        cur.next = pre;
        [pre, cur] = [cur, next];
    }
    return pre;
}
