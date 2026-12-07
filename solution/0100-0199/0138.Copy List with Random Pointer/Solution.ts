// ============================================================================
// 138. 随机链表的复制 - 方法一：哈希表 + 模拟
//
// 【题目描述】
// 给你一个长度为 n 的链表，每个节点包含一个额外增加的随机指针 random ，该指针可以指向链表中的任何节点或空节点。
//
// 构造这个链表的 深拷贝。 深拷贝应该正好由 n 个 全新 节点组成，其中每个新节点的值都设为其对应的原节点的值。新节点的 next 指针和 random 指针也都应指向复制链表中的新节点，并使原链表和复制链表中的这些指针能够表示相同的链表状态。复制链表中的指针都不应指向原链表中的节点 。
//
// 例如，如果原链表中有 X 和 Y 两个节点，其中 X.random --> Y 。那么在复制链表中对应的两个节点 x 和 y ，同样有 x.random --> y 。
//
// 返回复制链表的头节点。
//
// 用一个由 n 个节点组成的链表来表示输入/输出中的链表。每个节点用一个 [val, random_index] 表示：
//
// - val：一个表示 Node.val 的整数。
//
// - random_index：随机指针指向的节点索引（范围从 0 到 n-1）；如果不指向任何节点，则为 null 。
//
// 你的代码 只 接受原链表的头节点 head 作为传入参数。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：head = [[7,null],[13,0],[11,4],[10,2],[1,0]]
// 输出：[[7,null],[13,0],[11,4],[10,2],[1,0]]
//
// 示例 2：
//
// [图示见题面]
//
// 输入：head = [[1,1],[2,1]]
// 输出：[[1,1],[2,1]]
//
// 示例 3：
//
// [图示见题面]
//
// 输入：head = [[3,null],[3,0],[3,null]]
// 输出：[[3,null],[3,0],[3,null]]
//
// 提示：
//
// - 0 <= n <= 1000
//
// - -10^4 <= Node.val <= 10^4
//
// - Node.random 为 null 或指向链表中的节点。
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
