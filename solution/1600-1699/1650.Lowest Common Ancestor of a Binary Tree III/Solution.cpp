// clang-format off
// ============================================================================
// 1650. 二叉树的最近公共祖先 III - 方法一：哈希表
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
public:
    int val;
    Node* left;
    Node* right;
    Node* parent;
};
*/

class Solution {
public:
    Node* lowestCommonAncestor(Node* p, Node* q) {
        // 哈希集合记录节点 p 到根节点路径上的所有节点
        unordered_set<Node*> vis;
        for (Node* node = p; node; node = node->parent) {
            // 沿 parent 指针向上收集 p 的所有祖先
            vis.insert(node);
        }
        for (Node* node = q;; node = node->parent) {
            // 从 q 向上查找，第一个出现在 vis 中的节点即为 LCA
            if (vis.count(node)) {
                return node;
            }
        }
    }
};