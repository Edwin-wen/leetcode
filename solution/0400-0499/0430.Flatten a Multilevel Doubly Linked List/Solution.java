// clang-format off
// ============================================================================
// 430. 扁平化多级双向链表 - 方法一：先序递归扁平化
//
// 【算法思路】
// 多级链表的展开顺序要求遇到含 child 的节点时先插入其整条子链、再继续原来的 next 节点，这等价于将 child 视作左子树、next 视作右子树的二叉树先序遍历。
// 通过递归函数返回展开后链表的尾节点（preorder(pre, cur) 或 flattenGetTail(head)）：先保存原 next 指针避免递归覆盖，再递归展开 child 子链并接在当前节点与原 next 之间，同时务必将 cur.child 置空。
// 使用哑节点时，展开结束后需将真正头节点的 prev 指针重设为 null。
//
// 【图示推演】
// 局部拼接示意（cur 有 child 子链 childHead..childTail，原后继为 next）：
//   扁平化前:  ... <-> cur <-> next <-> ...
//                       |
//                     childHead <-> ... <-> childTail
//   扁平化后:  ... <-> cur <-> childHead <-> ... <-> childTail <-> next <-> ...
//                     (cur.child = null)
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被访问和调整指针常数次。
// 空间复杂度：O(n)，递归栈深度最坏可达链表节点数 n（或嵌套层数）。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        if (head == null) {
            return null;
        }
        Node dummy = new Node();
        dummy.next = head;
        preorder(dummy, head);
        // 断开哨兵哑节点与真实头节点的 prev 连接
        dummy.next.prev = null;
        return dummy.next;
    }

    private Node preorder(Node pre, Node cur) {
        if (cur == null) {
            return pre;
        }
        cur.prev = pre;
        pre.next = cur;

        // 先备份原 next 指针再展开 child，防止 next 在递归中被覆盖
        Node t = cur.next;
        // 优先先序展开 child 子链并取得其尾节点，再把原 next 链接到尾节点后
        Node tail = preorder(cur, cur.child);
        cur.child = null;
        return preorder(tail, t);
    }
}