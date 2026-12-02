// clang-format off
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
// clang-format on

/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        // Map d 缓存「原节点 -> 拷贝节点」的映射
        Map<Node, Node> d = new HashMap<>();
        Node dummy = new Node(0);
        Node tail = dummy;
        // 第一遍扫描克隆节点值并连接 next 指针
        for (Node cur = head; cur != null; cur = cur.next) {
            Node node = new Node(cur.val);
            tail.next = node;
            tail = node;
            d.put(cur, node);
        }
        // 第二遍扫描利用映射 d 为副本接上 random 指针
        for (Node cur = head; cur != null; cur = cur.next) {
            d.get(cur).random = cur.random == null ? null : d.get(cur.random);
        }
        return dummy.next;
    }
}
