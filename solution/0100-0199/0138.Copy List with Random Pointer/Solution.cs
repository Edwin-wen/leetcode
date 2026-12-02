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

/*
// Definition for a Node.
public class Node {
    public int val;
    public Node next;
    public Node random;

    public Node(int _val) {
        val = _val;
        next = null;
        random = null;
    }
}
*/

public class Solution {
    public Node CopyRandomList(Node head) {
        // 字典 d 存储原节点到副本节点的对应关系
        Dictionary<Node, Node> d = new Dictionary<Node, Node>();
        Node dummy = new Node(0);
        Node tail = dummy;

        // 第一遍沿着 next 复制全部节点并建立新链表骨架
        for (Node cur = head; cur != null; cur = cur.next) {
            Node node = new Node(cur.val);
            tail.next = node;
            tail = node;
            d[cur] = node;
        }

        // 第二遍利用字典 d 填好每个副本节点的 random 引用
        for (Node cur = head; cur != null; cur = cur.next) {
            if (cur.random != null) {
                d[cur].random = d[cur.random];
            }
        }

        return dummy.next;
    }
}
