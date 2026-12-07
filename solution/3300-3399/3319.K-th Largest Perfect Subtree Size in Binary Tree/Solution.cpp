// clang-format off
// ============================================================================
// 3319. 第 K 大的完美二叉子树的大小 - 方法一：DFS + 排序
//
// 【算法思路】
// 一棵二叉树是完美二叉树，当且仅当其左右子树均为完美二叉树且大小相等（空树视为大小为 0 的完美二叉树）。
// 采用后序 DFS：递归求左右子树的完美二叉子树大小 l 与 r；若 l < 0 或 l != r，说明当前子树不是完美二叉树，返回 -1；否则当前子树是大小为 l + r + 1 的完美二叉树，将其大小记录到数组 nums 中并返回。
// 遍历结束后，若 nums 长度小于 k 返回 -1，否则将 nums 降序排序后返回 nums[k - 1]。
//
// 【图示推演】
// 以 root = [1,2,3,4,5,6,7], k = 1 为例：
//         1 (l=3,r=3 -> 7)
//        ╱ ╲
//       2   3 (各为 l=1,r=1 -> 3)
//      ╱╲   ╱╲
//     4  5 6  7 (各为 l=0,r=0 -> 1)
//   收集 nums = [1, 1, 3, 1, 1, 3, 7] -> 降序 [7, 3, 3, 1, 1, 1, 1] -> 第 1 大为 7。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，DFS 遍历每个节点 O(n)，对至多 n 个子树大小排序 O(n log n)。
// 空间复杂度：O(n)，递归栈与数组 nums 最多占用 O(n) 空间。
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
    int kthLargestPerfectSubtree(TreeNode* root, int k) {
        vector<int> nums;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> int {
            // 空树视为大小为 0 的完美二叉树
            if (!root) {
                return 0;
            }
            int l = dfs(root->left);
            int r = dfs(root->right);
            // 左右子树任一非完美或大小不等，则当前子树非完美
            if (l < 0 || l != r) {
                return -1;
            }
            int cnt = l + r + 1;
            // 当前子树完美，记录其节点总数并向上返回
            nums.push_back(cnt);
            return cnt;
        };
        dfs(root);
        if (nums.size() < k) {
            return -1;
        }
        // 降序排序后取第 k 大的完美二叉子树大小
        ranges::sort(nums, greater<int>());
        return nums[k - 1];
    }
};
