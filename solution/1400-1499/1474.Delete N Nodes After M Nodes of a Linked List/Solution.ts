// ============================================================================
// 1474. 删除链表 M 个节点之后的 N 个节点 - 方法一：模拟
//
// 【算法思路】
// 1. 使用指针 pre 指向当前保留段的起点，循环执行「保留 m 个、删除 n 个」操作。
// 2. 将 pre 向后移动 m - 1 步到达本段最后一个保留节点；若中途 pre 变为空，说明剩余节点不足 m 个，直接结束返回 head。
// 3. 令指针 cur 从 pre 出发向后移动 n 步，定位到被删除段的最后一个节点。
// 4. 将 pre.next 直接改接为 cur.next（若 cur 为空则置空），再令 pre = pre.next 进入下一轮。
//
// 【图示推演】
// 示例：head = [1,2,3,4,5,6,7], m = 2, n = 3
//   第 1 轮：pre 从 1 走 m-1=1 步到 2；cur 从 2 走 n=3 步到 5
//            1 -> 2 --(跳过 3->4->5)--> 6 -> 7
//            pre 移动到 6
//   第 2 轮：pre 从 6 走 1 步到 7；cur 从 7 走 3 步变为空
//            7.next = null，循环结束，返回 [1,2,6,7]
//
// 【复杂度分析】
// - 时间复杂度：O(L)，L 为链表节点总数，每个节点至多被访问一次。
// - 空间复杂度：O(1)，仅使用常数个指针就地修改链表。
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

function deleteNodes(head: ListNode | null, m: number, n: number): ListNode | null {
    let pre = head;
    while (pre) {
        // 向后移动 m - 1 步定位保留段末尾
        for (let i = 0; i < m - 1 && pre; ++i) {
            pre = pre.next;
        }
        if (!pre) {
            break;
        }
        let cur = pre;
        // 向后移动 n 步定位待删除段末尾
        for (let i = 0; i < n && cur; ++i) {
            cur = cur.next;
        }
        // 修改 next 指针跳过删除段并推进 pre
        pre.next = cur?.next || null;
        pre = pre.next;
    }
    return head;
}
