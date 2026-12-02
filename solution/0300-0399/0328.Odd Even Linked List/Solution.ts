// ============================================================================
// 328. 奇偶链表 - 方法一：一次遍历（奇偶双指针原地拆分合并）
//
// 【算法思路】
// 用指针 a 指向当前奇链表的尾节点（初始为 head），指针 b 指向当前偶链表的尾节点（初始为 head.next），并用 c 保存偶链表的头节点（head.next）。
// 在 b 与 b.next 均非空时循环：把 b.next 接到 a.next（即下一个奇数节点），a 后移一步；再把新 a.next 接到 b.next（即下一个偶数节点），b 后移一步。
// 循环结束后，奇偶两条链均保持原始相对顺序且独立串好，最后令 a.next = c 将偶链表接在奇链表之后即可。
//
// 【图示推演】
// 以 head = 1 -> 2 -> 3 -> 4 -> 5 为例：
//   初始: a=1, b=2, c=2
//   第1轮: a.next=3 (1->3), a=3; b.next=4 (2->4), b=4
//   第2轮: a.next=5 (3->5), a=5; b.next=null (4->null), b=null
//   收尾: a.next = c -> 1 -> 3 -> 5 -> 2 -> 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度，每个节点仅被访问一次。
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

function oddEvenList(head: ListNode | null): ListNode | null {
    // 空链表边界直接返回 null
    if (!head) {
        return null;
    }
    // 分别初始化奇尾 a、偶尾 b 与偶头 c
    let [a, b, c] = [head, head.next, head.next];
    while (b && b.next) {
        // 奇链表接入下个奇节点并前进
        a.next = b.next;
        a = a.next;
        // 偶链表接入下个偶节点并前进
        b.next = a.next;
        b = b.next;
    }
    // 将偶链表整体拼回奇链表末尾
    a.next = c;
    return head;
}
