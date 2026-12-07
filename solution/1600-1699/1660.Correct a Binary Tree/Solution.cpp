// clang-format off
// ============================================================================
// 1660. 纠正二叉树 - 方法一：DFS
//
// 【题目描述】
// 你有一棵二叉树，这棵二叉树有个小问题，其中有且只有一个无效节点，它的右子节点错误地指向了与其在同一层且在其右侧的一个其他节点。
//
// 给定一棵这样的问题二叉树的根节点 root ，将该无效节点及其所有子节点移除（除被错误指向的节点外），然后返回新二叉树的根结点。
//
// 自定义测试用例：
//
// 测试用例的输入由三行组成：
//
// - TreeNode root
//
// - int fromNode （在 correctBinaryTree 中不可见）
//
// - int toNode （在 correctBinaryTree 中不可见）
//
// 当以 root 为根的二叉树被解析后，值为 fromNode 的节点 TreeNode 将其右子节点指向值为 toNode 的节点 TreeNode 。然后， root 传入 correctBinaryTree 的参数中。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: root = [1,2,3], fromNode = 2, toNode = 3
// 输出: [1,null,3]
// 解释: 值为 2 的节点是无效的，所以移除之。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: root = [8,3,1,7,null,9,4,2,null,null,null,5,6], fromNode = 7, toNode = 4
// 输出: [8,3,1,null,null,9,4,null,null,5,6]
// 解释: 值为 7 的节点是无效的，所以移除这个节点及其子节点 2。
//
// 提示:
//
// - 树中节点个数的范围是 [3, 10^4] 。
//
// - -10^9
//
// - 所有的 Node.val 都是互不相同的。
//
// - fromNode != toNode
//
// - fromNode 和 toNode 将出现在树中的同一层。
//
// - toNode 在 fromNode 的右侧。
//
// - fromNode.right 在测试用例的树中建立后为 null 。
//
// 【算法思路】
// 无效节点的右指针错误地指向了同层右侧的某个节点。若采用「先右子树、后左子树」的顺序进行 DFS，
// 被错误指向的右侧节点一定会在无效节点之前被访问并加入集合 vis。
// 因此当遍历到节点 root 时，若发现 root.right 已在 vis 中，即可确认 root 为无效节点，直接返回 null 将其整棵子树移除。
//
// 【图示推演】
// 示例：root = [1, 2, 3]，错误边 2.right -> 3
//   先右后左 DFS：访问 1 -> 访问 3（vis={1, 3}）
//   再访问 2：检查 2.right == 3 已在 vis 中 -> 返回 null
//   最终 1.left 置为 null，返回纠正后的树 [1, null, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点最多访问一次。
// 空间复杂度：O(n)，哈希集合 vis 与递归栈空间。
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
    TreeNode* correctBinaryTree(TreeNode* root) {
        unordered_set<TreeNode*> vis;
        function<TreeNode*(TreeNode*)> dfs = [&](TreeNode* root) -> TreeNode* {
            // 若右孩子已被访问过，说明当前节点为无效节点，返回 nullptr 删除
            if (!root || vis.count(root->right)) {
                return nullptr;
            }
            // 记录当前节点已访问
            vis.insert(root);
            // 必须先递归右子树、再递归左子树，确保右侧目标节点先入集合
            root->right = dfs(root->right);
            root->left = dfs(root->left);
            return root;
        };
        return dfs(root);
    }
};