// ============================================================================
// 25. K 个一组翻转链表 - 方法一：模拟
//
// 【题目描述】
// 给你链表的头节点 head ，每 k 个节点一组进行翻转，请你返回修改后的链表。
//
// k 是一个正整数，它的值小于或等于链表的长度。如果节点总数不是 k 的整数倍，那么请将最后剩余的节点保持原有顺序。
//
// 你不能只是单纯的改变节点内部的值，而是需要实际进行节点交换。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5], k = 2
// 输出：[2,1,4,3,5]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [1,2,3,4,5], k = 3
// 输出：[3,2,1,4,5]
//
// 提示：
//
// - 链表中的节点数目为 n
//
// - 1 <= k <= n <= 5000
//
// - 0 <= Node.val <= 1000
//
// 进阶：你可以设计一个只用 O(1) 额外内存空间的算法解决此问题吗？
//
// 【算法思路】
// 引入虚拟头节点 dummy，令 pre 始终指向待翻转分组的前驱节点。
// 每轮从 pre 出发向后探测 k 步定位当前组尾节点 cur：若途中遇到空指针说明不足 k 个，保持原序直接返回 dummy->next。
// 若凑满 k 个，则记录组头 node 与下一组入口 nxt，断开 cur->next 后翻转该段，并将翻转后的新头接回 pre->next、原组头 node（现为组尾）接向 nxt，最后令 pre = node。
//
// 【图示推演】
// dummy -> 1 -> 2 -> 3 -> 4 -> 5, k = 2   (pre = dummy)
//   1) 探测 k=2 步: cur = 2, 记录 node = 1, nxt = 3
//   2) 断开并翻转 [1->2]: 得到 2 -> 1
//   3) 重接: pre->next = 2, node(1)->next = nxt(3) => dummy->2->1->3->4->5
//   4) 推进 pre = 1, 下一轮翻转 [3->4], 最后剩余 [5] 不足 2 个直接返回
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点在探测阶段与翻转阶段各被访问常数次。
// 空间复杂度：O(1)，仅使用有限个指针变量完成原地链表翻转。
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

function reverseKGroup(head: ListNode | null, k: number): ListNode | null {
    // 建立虚拟头节点 dummy，pre 跟踪当前组前驱
    const dummy = new ListNode(0, head);
    let pre = dummy;
    while (pre !== null) {
        let cur: ListNode | null = pre;
        // 先走 k 步确认是否凑满一组，不足 k 个直接返回结果
        for (let i = 0; i < k; i++) {
            cur = cur?.next || null;
            if (cur === null) {
                return dummy.next;
            }
        }

        const node = pre.next;
        const nxt = cur?.next || null;
        // 断开组尾并将后续入口暂存至 nxt
        cur!.next = null;
        // 翻转当前组并完成前驱与后继的重接，更新 pre = node
        pre.next = reverse(node);
        node!.next = nxt;
        pre = node!;
    }

    return dummy.next;
}

// 原地迭代翻转单个独立子链表
function reverse(head: ListNode | null): ListNode | null {
    let dummy: ListNode | null = null;
    let cur = head;

    while (cur !== null) {
        const nxt = cur.next;
        cur.next = dummy;
        dummy = cur;
        cur = nxt;
    }

    return dummy;
}
