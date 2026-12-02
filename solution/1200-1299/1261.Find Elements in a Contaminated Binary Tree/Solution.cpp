// clang-format off
// ============================================================================
// 1261. 在受污染的二叉树中查找元素 - 方法一：DFS + 哈希表
//
// 【算法思路】
// 二叉树节点值满足固定递推规则：根节点为 0，任意值为 x 的节点其左子节点为 2 * x + 1，右子节点为 2 * x + 2。
// 在构造函数中将 root->val 置为 0 后执行一次 DFS，自顶向下还原每个节点的真实值，并同步将所有节点值存入哈希集合 s。
// 调用 find(target) 时直接查询 target 是否在哈希集合 s 中即可，单次查询达到 O(1)。
//
// 【图示推演】
// 受污染树: [-1, null, -1]
// DFS 还原: root = 0 -> right = 2*0+2 = 2 -> 集合 s = {0, 2}
// find(1) -> false; find(2) -> true
//
// 【复杂度分析】
// 时间复杂度：初始化 O(n)，单次 find 查询 O(1)，其中 n 为二叉树节点数。
// 空间复杂度：O(n)，用于存储所有节点值的哈希集合与 DFS 递归栈。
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
class FindElements {
public:
    FindElements(TreeNode* root) {
        // 还原根节点值为 0 并启动 DFS 恢复整棵树
        root->val = 0;
        dfs(root);
    }

    bool find(int target) {
        // O(1) 查询目标值是否存在于哈希集合 s 中
        return s.contains(target);
    }

private:
    unordered_set<int> s;

    void dfs(TreeNode* root) {
        s.insert(root->val);
        if (root->left) {
            // 按规则 2*x+1 和 2*x+2 还原左右子节点并继续递归
            root->left->val = root->val * 2 + 1;
            dfs(root->left);
        }
        if (root->right) {
            root->right->val = root->val * 2 + 2;
            dfs(root->right);
        }
    };
};

/**
 * Your FindElements object will be instantiated and called as such:
 * FindElements* obj = new FindElements(root);
 * bool param_1 = obj->find(target);
 */