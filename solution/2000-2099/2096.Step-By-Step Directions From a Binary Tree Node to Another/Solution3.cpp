// clang-format off
// ============================================================================
// 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法三：显式栈求 LCA + 显式栈 DFS
//
// 【算法思路】
// 1. 当二叉树退化为长度为 n = 10^5 的单链时，递归实现可能触发栈溢出。本方法使用显式栈模拟后序遍历求 LCA 以及回溯式 DFS 求方向串。
// 2. 显式栈求 LCA：状态 0 表示首次访问节点，若为目标值则记录结果，否则按「当前节点(状态1)、右孩子(0)、左孩子(0)」入栈；状态 1 表示左右子树均已计算完毕，汇总左右返回值。
// 3. 显式栈 DFS 找路径：状态 0 尝试向左走并追加 'L'；状态 1 表示左子树未找到，改末尾为 'R' 并探索右子树；状态 2 表示左右均未找到，弹出末尾字符回溯。
//
// 【图示推演】
// 显式栈 DFS 找目标 x 的状态机:
//   state=0: 命中 x 返回 true; 否则 path+='L', 压入 (node,1), (node.left,0)
//   state=1: 左子树失败 -> path[-1]='R', 压入 (node,2), (node.right,0)
//   state=2: 右子树也失败 -> path.pop() 回溯
// 求得 LCA 后同理拼出 'U' * len(pathToStart) + pathToDest。
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点在显式栈中进出常数次。
// 空间复杂度：O(n)，显式栈、LCA 返回值哈希表与路径均占用 O(n) 空间。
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
    string getDirections(TreeNode* root, int startValue, int destValue) {
        TreeNode* node = lca(root, startValue, destValue);
        string pathToStart, pathToDest;
        dfs(node, startValue, pathToStart);
        dfs(node, destValue, pathToDest);
        return string(pathToStart.size(), 'U') + pathToDest;
    }

private:
    TreeNode* lca(TreeNode* root, int p, int q) {
        unordered_map<TreeNode*, TreeNode*> ret;
        vector<pair<TreeNode*, int>> stk;
        stk.emplace_back(root, 0);
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                if (node == nullptr) {
                    continue;
                }
                if (node->val == p || node->val == q) {
                    ret[node] = node;
                    continue;
                }
                stk.emplace_back(node, 1);
                // 显式栈后序模拟：压入状态 1 待左右子树返回后再汇总 LCA
                stk.emplace_back(node->right, 0);
                stk.emplace_back(node->left, 0);
            } else {
                TreeNode* left = node->left && ret.count(node->left) ? ret[node->left] : nullptr;
                TreeNode* right = node->right && ret.count(node->right) ? ret[node->right] : nullptr;
                if (left != nullptr && right != nullptr) {
                    // 左右子树均返回非空时，当前节点即为最近公共祖先
                    ret[node] = node;
                } else {
                    ret[node] = left != nullptr ? left : right;
                }
            }
        }
        return ret.count(root) ? ret[root] : nullptr;
    }

    bool dfs(TreeNode* start, int x, string& path) {
        vector<pair<TreeNode*, int>> stk;
        stk.emplace_back(start, 0);
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                if (node == nullptr) {
                    continue;
                }
                if (node->val == x) {
                    return true;
                }
                path.push_back('L');
                stk.emplace_back(node, 1);
                stk.emplace_back(node->left, 0);
            } else if (state == 1) {
                // 状态 1 表示左子树失败，将路径末尾改为 'R' 并探索右子树
                path.back() = 'R';
                stk.emplace_back(node, 2);
                stk.emplace_back(node->right, 0);
            } else {
                path.pop_back();
            }
        }
        return false;
    }
};
