// clang-format off
// ============================================================================
// 117. 填充每个节点的下一个右侧节点指针 II - 方法二：利用 next 链表指针（O(1) 空间）
//
// 【算法思路】
// 当正在遍历第 k 层的 node 链表时，第 k 层的 next 指针已经全部串联完成。
// 因此可以直接沿当前层的 next 链顺次向右走，把第 k + 1 层的非空子节点串成新链表，从而彻底省去队列：
// 1. 每层开始时重置下一层链表头 next = null 和下一层尾指针 prev = null；
// 2. 依次对当前节点 node 的左、右非空孩子调用 modify(curr)：若 next 为空则记录为下一层起点，若 prev 非空则连接 prev.next = curr，并更新 prev = curr；
// 3. 当前层通过 node = node.next 走完后，令 node = next 进入下一层继续。
//
// 【图示推演】
// 遍历第 2 层 (node = 2 -> 3)：
//   访问 2.left(4)：next=4, prev=4
//   访问 2.right(5)：4.next=5, prev=5
//   走到 3 (node=2.next)：3.left 为空跳过，访问 3.right(7)：5.next=7, prev=7
//   第 2 层结束，node 跳至 next(=4) 处理第 3 层。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被遍历和串联一次；空间复杂度：O(1)，仅使用固定个数的指针变量。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    private Node prev, next;

    public Node connect(Node root) {
        Node node = root;
        while (node != null) {
            prev = null;
            next = null;
            while (node != null) {
                modify(node.left);
                modify(node.right);
                // 沿已串联好的本层 next 指针横向扫描，把孩子串成下一层链表
                node = node.next;
            }
            node = next;
        }
        return root;
    }

    private void modify(Node curr) {
        if (curr == null) {
            return;
        }
        if (next == null) {
            // 锁定下一层的第一个非空节点作为入口
            next = curr;
        }
        if (prev != null) {
            // 把下一层尾指针 prev 连接到新发现的子节点 curr
            prev.next = curr;
        }
        prev = curr;
    }
}