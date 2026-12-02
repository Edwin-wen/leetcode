// ============================================================================
// 138. 随机链表的复制 - 方法一：哈希表 + 模拟
//
// 【算法思路】
// 由于 random 指针可能指向链表中任意后续节点，若单趟遍历边新建节点边接 random，目标副本可能尚未创建。
// 采用两趟扫描配合哈希表 d（记录「原节点 -> 新副本节点」映射）：第一趟沿 next 顺序新建全部副本节点，同时串联好新链表的 next 指针并写入映射 d。
// 第二趟再次遍历原链表，查表即可将每个副本的 random 指针精确指向 d[cur.random]（若原 random 为空则置空）。
//
// 【图示推演】
// 示例：7(rand->null) -> 13(rand->7) -> null
// 第一趟建 next 并登记映射 d: d[7]=7', d[13]=13', 新链 7' -> 13'
// 第二趟连 random: 7'.rand = null, 13'.rand = d[13.rand] = d[7] = 7'
//
// 【复杂度分析】
// - 时间复杂度：O(n)，两趟线性遍历链表，n 为链表节点数。
// - 空间复杂度：O(n)，哈希表 d 需保存 n 个节点的指针映射。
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
    // 哈希表 d 保存原节点与复制节点的映射
    const d: Map<_Node, _Node> = new Map();
    const dummy = new _Node();
    let tail = dummy;
    // 第一趟遍历创建全部新节点并按顺序连接 next
    for (let cur = head; cur; cur = cur.next) {
        const node = new _Node(cur.val);
        tail.next = node;
        tail = node;
        d.set(cur, node);
    }
    // 第二趟遍历通过 d 查询 random 目标的副本并赋值
    for (let cur = head; cur; cur = cur.next) {
        d.get(cur)!.random = cur.random ? d.get(cur.random)! : null;
    }
    return dummy.next;
}
