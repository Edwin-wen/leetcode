// clang-format off
// ============================================================================
// 1490. 克隆 N 叉树 - 方法一：递归
//
// 【算法思路】
// 1. N 叉树不含环和随机指针，可以直接通过深度优先递归完成深拷贝。
// 2. 递归基：若当前节点 root 为空，直接返回空指针。
// 3. 递归步骤：遍历 root.children，对每个子节点递归调用 cloneTree 并收集到新子节点列表 children 中，最后用 (root.val, children) 构造并返回新节点。
//
// 【图示推演】
// 示例：1 -> [3(->[5, 6]), 2, 4]
//   cloneTree(1)：依次递归 cloneTree(3), cloneTree(2), cloneTree(4)
//     cloneTree(3)：递归 cloneTree(5), cloneTree(6) -> 返回 3'([5', 6'])
//   汇总返回 1'([3', 2', 4'])
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点恰好被访问和复制一次。
// - 空间复杂度：O(h)，h 为 N 叉树的高度，即递归调用栈深度（不含返回的新树空间）。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;


    public Node() {
        children = new ArrayList<Node>();
    }

    public Node(int _val) {
        val = _val;
        children = new ArrayList<Node>();
    }

    public Node(int _val,ArrayList<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public Node cloneTree(Node root) {
        // 递归边界：空节点返回 null
        if (root == null) {
            return null;
        }
        ArrayList<Node> children = new ArrayList<>();
        for (Node child : root.children) {
            // 递归克隆所有子节点
            children.add(cloneTree(child));
        }
        // 构造并返回新的 N 叉树节点
        return new Node(root.val, children);
    }
}