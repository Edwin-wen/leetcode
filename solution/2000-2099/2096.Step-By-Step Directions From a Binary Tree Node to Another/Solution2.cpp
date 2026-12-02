// clang-format off
// ============================================================================
// 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法二：根路径去除最长公共前缀
//
// 【算法思路】
// 1. 无需单独求 LCA：直接从根节点 root 出发，通过两次 DFS 分别得到 root 到 startValue 的方向串 pathToStart 和到 destValue 的方向串 pathToDest。
// 2. 两条路径从根出发共享一段最长公共前缀，公共前缀的终点恰好就是二者的最近公共祖先（LCA）。
// 3. 找到首个分叉位置 i 后，起点回到 LCA 需要 len(pathToStart) - i 个 'U'，再拼接 pathToDest 从下标 i 开始的后缀即可。
//
// 【图示推演】
// root = [5, 1, 2, 3, null, 6, 4], start = 3, dest = 6
//   root -> 3: pathToStart = 「LL」
//   root -> 6: pathToDest  = 「RL」
//   最长公共前缀长度 i = 0 (首字符 'L' != 'R')
//   结果 = 'U' * (2 - 0) + 「RL」[0:] = 「UURL」
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次 DFS 遍历二叉树，线性扫描公共前缀。
// 空间复杂度：O(n)，递归栈与路径存储最坏 O(n)。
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
        string pathToStart, pathToDest;
        // 分别从根节点 DFS 求出到起点与终点的方向路径
        dfs(root, startValue, pathToStart);
        dfs(root, destValue, pathToDest);
        int i = 0;
        // 跳过两条根路径的最长公共前缀（即根到 LCA 的公共段）
        while (i < pathToStart.size() && i < pathToDest.size() && pathToStart[i] == pathToDest[i]) {
            i++;
        }
        // 剩余起点路径全转为 'U'，拼接终点路径的剩余后缀
        return string(pathToStart.size() - i, 'U') + pathToDest.substr(i);
    }

private:
    bool dfs(TreeNode* node, int x, string& path) {
        if (node == nullptr) {
            return false;
        }
        if (node->val == x) {
            return true;
        }
        path.push_back('L');
        if (dfs(node->left, x, path)) {
            return true;
        }
        path.back() = 'R';
        if (dfs(node->right, x, path)) {
            return true;
        }
        path.pop_back();
        return false;
    }
};
