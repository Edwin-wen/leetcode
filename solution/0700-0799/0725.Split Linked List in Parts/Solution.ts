// ============================================================================
// 725. 分隔链表 - 方法一：两次遍历模拟切分
//
// 【算法思路】
// 第一遍遍历链表统计总节点数 n，据此算出每段基础长度 cnt = n / k 与余数 mod = n % k。
// 为保证任意两段长度差不超过 1 且较长段靠前，前 mod 段长度为 cnt + 1，其余段长度为 cnt。
// 第二遍按每段长度 m 推进指针，在每段第 m 个节点处断开 next 指针并将段头写入结果数组。
//
// 【图示推演】
// head = 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7, k = 3, n = 7
// cnt = 7 / 3 = 2, mod = 7 % 3 = 1 -> 各段长度分别为 [3, 2, 2]
// 第 0 段 (m=3): 1 -> 2 -> 3 -x-> 4   记录 [1,2,3], cur 移至 4
// 第 1 段 (m=2): 4 -> 5 -x-> 6        记录 [4,5],   cur 移至 6
// 第 2 段 (m=2): 6 -> 7 -x-> null     记录 [6,7],   cur 移至 null
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(k)（不计返回链表节点本身，仅结果数组占 O(k)）。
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

function splitListToParts(head: ListNode | null, k: number): Array<ListNode | null> {
    let n = 0;
    // 先遍历一遍链表得出节点总数 n
    for (let cur = head; cur !== null; cur = cur.next) {
        n++;
    }
    // 计算整除段长 cnt 与前 mod 段需补齐的余数
    const cnt = (n / k) | 0;
    const mod = n % k;
    const ans: Array<ListNode | null> = Array(k).fill(null);
    let cur = head;
    for (let i = 0; i < k && cur !== null; i++) {
        ans[i] = cur;
        // 前 mod 段长度取 cnt + 1，其余段取 cnt
        let m = cnt + (i < mod ? 1 : 0);
        for (let j = 1; j < m; j++) {
            cur = cur.next!;
        }
        // 记录下一段起始节点后断开当前段的 next 引用
        let next = cur.next;
        cur.next = null;
        cur = next;
    }
    return ans;
}
