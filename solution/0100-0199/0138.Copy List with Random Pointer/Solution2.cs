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
        if (head == null) {
            return null;
        }
        Node cur = head;
        // 阶段一：每个原节点后紧接着插入它的拷贝节点
        while (cur != null) {
            Node node = new Node(cur.val);
            node.next = cur.next;
            cur.next = node;
            cur = node.next;
        }
        cur = head;
        // 阶段二：利用 cur.random.next 定位并设置拷贝节点的 random
        while (cur != null) {
            cur.next.random = cur.random == null ? null : cur.random.next;
            cur = cur.next.next;
        }
        cur = head;
        Node ans = head.next;
        // 阶段三：交替剥离原节点与拷贝节点，恢复各自链表结构
        while (cur.next != null) {
            Node node = cur.next;
            cur.next = node.next;
            cur = node;
        }
        return ans;
    }
}
