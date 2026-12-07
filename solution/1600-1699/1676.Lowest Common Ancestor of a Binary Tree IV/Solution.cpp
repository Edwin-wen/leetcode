// clang-format off
// ============================================================================
// 1676. 二叉树的最近公共祖先 IV - 方法一：哈希表 + DFS
//
// 【题目描述】
// 给定一棵二叉树的根节点 root 和 TreeNode 类对象的数组（列表） nodes，返回 nodes 中所有节点的最近公共祖先（LCA）。数组（列表）中所有节点都存在于该二叉树中，且二叉树中所有节点的值都是互不相同的。
//
// 我们扩展二叉树的最近公共祖先节点在维基百科上的定义：“对于任意合理的 i 值， n 个节点 p_1 、 p_2、...、 p_n 在二叉树 T 中的最近公共祖先节点是后代中包含所有节点 p_i 的最深节点（我们允许一个节点是其自身的后代）”。一个节点 x 的后代节点是节点 x 到某一叶节点间的路径中的节点 y。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: root = [3,5,1,6,2,0,8,null,null,7,4], nodes = [4,7]
// 输出: 2
// 解释: 节点 4 和 7 的最近公共祖先是 2。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: root = [3,5,1,6,2,0,8,null,null,7,4], nodes = [1]
// 输出: 1
// 解释: 单个节点的最近公共祖先是该节点本身。
//
// 示例 3:
//
// [图示见题面]
//
// 输入: root = [3,5,1,6,2,0,8,null,null,7,4], nodes = [7,6,2,4]
// 输出: 5
// 解释: 节点 7、6、2 和 4 的最近公共祖先节点是 5。
//
// 示例 4:
//
// [图示见题面]
//
// 输入: root = [3,5,1,6,2,0,8,null,null,7,4], nodes = [0,1,2,3,4,5,6,7,8]
// 输出: 3
// 解释: 树中所有节点的最近公共祖先是根节点。
//
// 提示:
//
// - 树中节点个数的范围是 [1, 10^4] 。
//
// - -10^9 <= Node.val <= 10^9
//
// - 所有的 Node.val 都是互不相同的。
//
// - 所有的 nodes[i] 都存在于该树中。
//
// - 所有的 nodes[i] 都是互不相同的。
//
// 【算法思路】
// 将目标节点列表 nodes 的值存入哈希集合 s，便于 O(1) 判断当前节点是否为目标节点。
// 执行后序 DFS：若当前节点为空或其值在 s 中，直接返回当前节点；否则分别递归左右子树。
// 若左右子树返回值均非空，说明目标节点分布在两侧，当前节点即为最近公共祖先；否则返回非空一侧的结果。
//
// 【图示推演】
// 以 nodes = [4, 7] 在子树 2(左 7, 右 4) 中为例：
//   dfs(7) -> 7∈s 返回 7；dfs(4) -> 4∈s 返回 4
//   dfs(2) -> left=7, right=4 均非空 -> 返回 2
//   向上回溯至 5、3 时另一侧均返回 null，最终传递出 LCA = 2
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为二叉树节点数，m 为 nodes 长度。
// 空间复杂度：O(n + m)，哈希集合 O(m) 与递归栈空间最坏 O(n)。
// ============================================================================
// clang-format on

/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:
    TreeNode* lowestCommonAncestor(TreeNode* root, vector<TreeNode*>& nodes) {
        // 哈希集合存储所有目标节点的值
        unordered_set<int> s;
        for (auto node : nodes) {
            s.insert(node->val);
        }
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> TreeNode* {
            // 遇到空节点或目标节点时直接向上返回
            if (!root || s.contains(root->val)) {
                return root;
            }
            // 递归查询左右子树中的目标节点或已确定的 LCA
            auto left = dfs(root->left);
            auto right = dfs(root->right);
            if (!left) {
                return right;
            }
            if (!right) {
                return left;
            }
            // 左右子树均命中目标节点，当前节点即为最近公共祖先
            return root;
        };
        return dfs(root);
    }
};
