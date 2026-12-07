// clang-format off
// ============================================================================
// 545. 二叉树的边界 - 方法一：三次 DFS 分段收集
//
// 【题目描述】
// 二叉树的 边界 是由 根节点 、左边界 、按从左到右顺序的 叶节点 和 逆序的右边界 ，按顺序依次连接组成。
//
// 左边界 是满足下述定义的节点集合：
//
// - 根节点的左子节点在左边界中。如果根节点不含左子节点，那么左边界就为 空 。
//
// - 如果一个节点在左边界中，并且该节点有左子节点，那么它的左子节点也在左边界中。
//
// - 如果一个节点在左边界中，并且该节点 不含 左子节点，那么它的右子节点就在左边界中。
//
// - 最左侧的叶节点 不在 左边界中。
//
// 右边界 定义方式与 左边界 相同，只是将左替换成右。即，右边界是根节点右子树的右侧部分；叶节点 不是 右边界的组成部分；如果根节点不含右子节点，那么右边界为 空 。
//
// 叶节点 是没有任何子节点的节点。对于此问题，根节点 不是 叶节点。
//
// 给你一棵二叉树的根节点 root ，按顺序返回组成二叉树 边界 的这些值。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [1,null,2,3,4]
// 输出：[1,3,4,2]
// 解释：
// - 左边界为空，因为二叉树不含左子节点。
// - 右边界是 [2] 。从根节点的右子节点开始的路径为 2 -> 4 ，但 4 是叶节点，所以右边界只有 2 。
// - 叶节点从左到右是 [3,4] 。
// 按题目要求依序连接得到结果 [1] + [] + [3,4] + [2] = [1,3,4,2] 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,6,null,null,null,7,8,9,10]
// 输出：[1,2,4,7,8,9,10,6,3]
// 解释：
// - 左边界为 [2] 。从根节点的左子节点开始的路径为 2 -> 4 ，但 4 是叶节点，所以左边界只有 2 。
// - 右边界是 [3,6] ，逆序为 [6,3] 。从根节点的右子节点开始的路径为 3 -> 6 -> 10 ，但 10 是叶节点。
// - 叶节点从左到右是 [4,7,8,9,10]
// 按题目要求依序连接得到结果 [1] + [2] + [4,7,8,9,10] + [6,3] = [1,2,4,7,8,9,10,6,3] 。
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^4] 内
//
// - -1000
//
// 【算法思路】
// 二叉树边界按「根节点 + 左边界（不含叶） + 从左到右叶节点 + 逆序右边界（不含叶）」四部分组成，若分三次遍历并用节点特征严格去重即可清晰处理边界细节。
// 先处理单节点树特判（root->left == root->right 即左右皆空，直接返回 [root->val]）；否则先将 root->val 加入 ans，再分别执行三次 DFS（参数 i = 0/1/2 区分角色）：
// - i == 0（左边界，从 root.left 开始）：仅收集非叶节点，有左走左，无左才走右；- i == 1（叶节点，从 root 开始）：从左至右收集所有叶子；- i == 2（右边界，从 root.right 开始）：仅收集非叶节点，有右走右，无右才走左，最后反转拼接。
//
// 【图示推演】
// 示例：root = [1, null, 2, 3, 4]（1 右子为 2，2 左右子为 3, 4）
// ans 初始化为 [1]
// dfs(left, null, 0) -> []；dfs(leaves, 1, 1) -> [3, 4]；dfs(right, 2, 2) -> [2]（3、4 为叶被排除）
// 拼接 ans + left + leaves + reverse(right) -> [1, 3, 4, 2]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，左边界和右边界各走一条链 O(h)，叶节点遍历整棵树 O(n)。
// - 空间复杂度：O(n)，存储边界结果及递归调用栈占用 O(n) 空间。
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
    vector<int> boundaryOfBinaryTree(TreeNode* root) {
        auto dfs = [&](this auto&& dfs, vector<int>& nums, TreeNode* root, int i) -> void {
            if (!root) {
                return;
            }
            // i==0 收集左边界：仅记录非叶节点（left != right 意味着非全空），优先往左子走
            if (i == 0) {
                if (root->left != root->right) {
                    nums.push_back(root->val);
                    if (root->left) {
                        dfs(nums, root->left, i);
                    } else {
                        dfs(nums, root->right, i);
                    }
                }
            // i==1 收集全部叶节点：左右子均为空（left == right）时记入 leaves
            } else if (i == 1) {
                if (root->left == root->right) {
                    nums.push_back(root->val);
                } else {
                    dfs(nums, root->left, i);
                    dfs(nums, root->right, i);
                }
            // i==2 收集右边界：仅记录非叶节点，优先往右子走
            } else {
                if (root->left != root->right) {
                    nums.push_back(root->val);
                    if (root->right) {
                        dfs(nums, root->right, i);
                    } else {
                        dfs(nums, root->left, i);
                    }
                }
            }
        };
        vector<int> ans = {root->val};
        if (root->left == root->right) {
            return ans;
        }
        vector<int> left, right, leaves;
        dfs(left, root->left, 0);
        dfs(leaves, root, 1);
        dfs(right, root->right, 2);
        ans.insert(ans.end(), left.begin(), left.end());
        ans.insert(ans.end(), leaves.begin(), leaves.end());
        // 将右边界结果逆序追加到最终边界序列末尾
        ans.insert(ans.end(), right.rbegin(), right.rend());
        return ans;
    }
};
