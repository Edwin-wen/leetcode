// clang-format off
// ============================================================================
// 559. N 叉树的最大深度 - 方法一：递归 (DFS)
//
// 【题目描述】
// 给定一个 N 叉树，找到其最大深度。
//
// 最大深度是指从根节点到最远叶子节点的最长路径上的节点总数。
//
// N 叉树输入按层序遍历序列化表示，每组子节点由空值分隔（请参见示例）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,3,2,4,null,5,6]
// 输出：3
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
// 输出：5
//
// 提示：
//
// - 树的深度不会超过 1000 。
//
// - 树的节点数目位于 [0, 10^4] 之间。
//
// 【算法思路】
// N 叉树的最大深度定义为根节点到最远叶子节点路径上的节点总数，等价于所有子树最大深度加 1。
// 递归终止条件：若当前节点 root 为空，深度为 0。
// 否则遍历 root 的所有子节点列表 children，递归求取每个子树的最大深度并记录最大值 mx，最终返回 mx + 1（若无子节点则 mx = 0，叶子深度恰好为 1）。
//
// 【图示推演】
// 示例：root = [1, null, 3, 2, 4, null, 5, 6]（1 的孩子为 3,2,4；3 的孩子为 5,6）
// 叶子 5, 6, 2, 4：均返回深度 1
// 节点 3：mx = max(depth(5), depth(6)) = 1 -> 返回 1 + 1 = 2
// 节点 1：mx = max(depth(3)=2, depth(2)=1, depth(4)=1) = 2 -> 返回 1 + 2 = 3
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点仅被遍历访问一次，n 为 N 叉树节点总数。
// - 空间复杂度：O(n)，递归调用栈深度在最坏单链情况下为 O(n)。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public int maxDepth(Node root) {
        // 递归出口：空节点返回深度 0
        if (root == null) {
            return 0;
        }
        int mx = 0;
        // 遍历全部子节点并维护子树深度的最大值
        for (Node child : root.children) {
            mx = Math.max(mx, maxDepth(child));
        }
        // 返回子树最大深度加上当前根节点的 1 层
        return 1 + mx;
    }
}
