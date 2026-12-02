// ============================================================================
// 138. 随机链表的复制 - 方法二：模拟（空间优化）
//
// 【算法思路】
// 为了省去 O(n) 的哈希表，利用链表自身位置关系建立「原节点 -> 副本」的一对一映射：在每个原节点 cur 之后紧邻插入其副本节点 node，即构成 A -> A' -> B -> B' -> ... 的交错链表。
// 此时任何原节点 cur.random 对应的副本节点恰好就是 cur.random.next，于是第二趟遍历可以直接为所有副本设置 cur.next.random = cur.random.next。
// 第三趟再按奇偶位置将交错链表拆回原链表和复制链表，最终返回复制链表的头节点。
//
// 【图示推演】
// 1. 插空复制：A -> A' -> B -> B' -> null
// 2. 接 random：若 A.random = B，则 A'.random = A.random.next = B'
// 3. 交错拆链：cur.next = node.next 依次跳过交替节点还原两条链
//
// 【复杂度分析】
// - 时间复杂度：O(n)，共三次线性遍历链表。
// - 空间复杂度：O(1)，除返回的链表外仅使用常数个辅助指针。
// ============================================================================

/**
 * Definition for _Node.
 * class _Node {
 *     val: number
 *     next: _Node | null
 *     random: _Node | null
 *
 *     constructor(val?: number, next?: _Node, random?: _Node) {
 *         this.val = (val===undefined ? 0 : val)
 *         this.next = (next===undefined ? null : next)
 *         this.random = (random===undefined ? null : random)
 *     }
 * }
 */

function copyRandomList(head: _Node | null): _Node | null {
    if (head === null) {
        return null;
    }
    let cur = head;
    // 第一遍：将克隆节点插入对应原节点的正后方
    while (cur !== null) {
        const node = new _Node(cur.val);
        node.next = cur.next;
        cur.next = node;
        cur = node.next;
    }
    cur = head;
    // 第二遍：直接通过 cur.random.next 赋值克隆节点的 random
    while (cur !== null) {
        cur.next.random = cur.random === null ? null : cur.random.next;
        cur = cur.next.next;
    }
    cur = head;
    const ans = head.next;
    // 第三遍：交错重连 next，分离出克隆链表并恢复原链表
    while (cur.next !== null) {
        const node = cur.next;
        cur.next = node.next;
        cur = node;
    }
    return ans;
}
