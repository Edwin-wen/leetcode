// ============================================================================
// 117. 填充每个节点的下一个右侧节点指针 II - 方法一：层序遍历（BFS）
//
// 【算法思路】
// 与第 116 题不同，本题的二叉树不再保证是完美二叉树，任意节点的左右孩子都可能缺失。
// 但广度优先搜索按层出队的框架依然天然适用：
// 1. 根节点入队后，每轮外层循环快照当前队列长度，确保只处理同一层的节点；
// 2. 维护前驱节点 p，从第二个节点开始将 p.next 指向当前节点 node，再令 p = node；
// 3. 若 node.left 或 node.right 存在则依次入队，供下一层连接使用。
//
// 【图示推演】
// 以 [1, 2, 3, 4, 5, null, 7] 为例：
//   第 1 层：[1]       -> 1.next=null，入队 [2, 3]
//   第 2 层：[2, 3]    -> 2.next=3，入队 [4, 5, 7]（跳过 3 的空左孩子）
//   第 3 层：[4, 5, 7] -> 4.next=5, 5.next=7, 7.next=null
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入队出队各一次；空间复杂度：O(n)，队列占用的额外空间与最大层宽成正比。
// ============================================================================

/*
// Definition for a Node.
public class Node {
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
}
*/

public class Solution {
    public Node Connect(Node root) {
        if (root == null) {
            return null;
        }
        var q = new Queue<Node>();
        q.Enqueue(root);
        while (q.Count > 0) {
            // 每层重置前驱节点 p
            Node p = null;
            // 锁定本层节点数，避免混入下层新入队节点
            for (int i = q.Count; i > 0; --i) {
                var node = q.Dequeue();
                if (p != null) {
                    // 连接同层前驱节点的 next 指针
                    p.next = node;
                }
                p = node;
                if (node.left != null) {
                    q.Enqueue(node.left);
                }
                if (node.right != null) {
                    q.Enqueue(node.right);
                }
            }
        }
        return root;
    }
}
