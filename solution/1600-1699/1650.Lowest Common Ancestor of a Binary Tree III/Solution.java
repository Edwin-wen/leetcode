// clang-format off
// ============================================================================
// 1650. 二叉树的最近公共祖先 III - 方法一：哈希表
//
// 【题目描述】
// 给定一棵二叉树中的两个节点 p 和 q，返回它们的最近公共祖先节点（LCA）。
//
// 每个节点都包含其父节点的引用（指针）。Node 的定义如下：
//
// class Node {
// public int val;
// public Node left;
// public Node right;
// public Node parent;
// }
//
// 根据维基百科中对最近公共祖先节点的定义：“两个节点 p 和 q 在二叉树 T 中的最近公共祖先节点是后代节点中既包括 p 又包括 q 的最深节点（我们允许一个节点为自身的一个后代节点）”。一个节点 x 的后代节点是节点 x 到某一叶节点间的路径中的节点 y。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
// 输出: 3
// 解释: 节点 5 和 1 的最近公共祖先是 3。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 4
// 输出: 5
// 解释: 节点 5 和 4 的最近公共祖先是 5，根据定义，一个节点可以是自身的最近公共祖先。
//
// 示例 3:
//
// 输入: root = [1,2], p = 1, q = 2
// 输出: 1
//
// 提示:
//
// - 树中节点个数的范围是 [2, 10^5]。
//
// - -10^9 <= Node.val <= 10^9
//
// - 所有的 Node.val 都是互不相同的。
//
// - p != q
//
// - p 和 q 存在于树中。
//
// 【算法思路】
// 每个节点均包含指向父节点的指针 parent，因此无需从根节点向下遍历。
// 先从节点 p 沿 parent 指针一路向上走到根节点，将路径上的所有祖先节点存入哈希集合 vis。
// 再从节点 q 沿 parent 指针向上遍历，首次在 vis 中遇到的节点即为 p 和 q 的最近公共祖先。
//
// 【图示推演】
// 示例：树中路径 5 -> 3，1 -> 3（p=5, q=1）
//   阶段 1：从 p=5 向上遍历，vis = {5, 3}
//   阶段 2：从 q=1 向上遍历：
//     node=1 不在 vis -> 上移至 3
//     node=3 在 vis 中 -> 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(h)，其中 h 为树的高度，最坏情况为 O(n)。
// 空间复杂度：O(h)，哈希集合存储 p 到根的路径，最坏情况为 O(n)。
// ============================================================================
// clang-format on

/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node parent;
};
*/

class Solution {
    public Node lowestCommonAncestor(Node p, Node q) {
        // 哈希集合记录 p 到根节点路径上的所有节点
        Set<Node> vis = new HashSet<>();
        for (Node node = p; node != null; node = node.parent) {
            // 沿 parent 指针向上将 p 的祖先加入集合
            vis.add(node);
        }
        for (Node node = q;; node = node.parent) {
            // 从 q 向上遍历，add 返回 false 说明该节点已存在，即为 LCA
            if (!vis.add(node)) {
                return node;
            }
        }
    }
}