// clang-format off
// ============================================================================
// 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法二：根路径去除最长公共前缀
//
// 【题目描述】
// 给你一棵 二叉树 的根节点 root ，这棵二叉树总共有 n 个节点。每个节点的值为 1 到 n 中的一个整数，且互不相同。给你一个整数 startValue ，表示起点节点 s 的值，和另一个不同的整数 destValue ，表示终点节点 t 的值。
//
// 请找到从节点 s 到节点 t 的 最短路径 ，并以字符串的形式返回每一步的方向。每一步用 大写 字母 'L' ，'R' 和 'U' 分别表示一种方向：
//
// - 'L' 表示从一个节点前往它的 左孩子 节点。
//
// - 'R' 表示从一个节点前往它的 右孩子 节点。
//
// - 'U' 表示从一个节点前往它的 父 节点。
//
// 请你返回从 s 到 t 最短路径 每一步的方向。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [5,1,2,3,null,6,4], startValue = 3, destValue = 6
// 输出："UURL"
// 解释：最短路径为：3 → 1 → 5 → 2 → 6 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [2,1], startValue = 2, destValue = 1
// 输出："L"
// 解释：最短路径为：2 → 1 。
//
// 提示：
//
// - 树中节点数目为 n 。
//
// - 2 <= n <= 10^5
//
// - 1 <= Node.val <= n
//
// - 树中所有节点的值 互不相同 。
//
// - 1 <= startValue, destValue <= n
//
// - startValue != destValue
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
