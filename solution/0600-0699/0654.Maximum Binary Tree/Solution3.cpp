// clang-format off
// ============================================================================
// 654. 最大二叉树 - 方法三：单调递减栈
//
// 【题目描述】
// 给定一个不重复的整数数组 nums 。 最大二叉树 可以用下面的算法从 nums 递归地构建:
//
// - 创建一个根节点，其值为 nums 中的最大值。
//
// - 递归地在最大值 左边 的 子数组前缀上 构建左子树。
//
// - 递归地在最大值 右边 的 子数组后缀上 构建右子树。
//
// 返回 nums 构建的 最大二叉树 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：nums = [3,2,1,6,0,5]
// 输出：[6,3,5,null,2,0,null,null,1]
// 解释：递归调用如下所示：
// - [3,2,1,6,0,5] 中的最大值是 6 ，左边部分是 [3,2,1] ，右边部分是 [0,5] 。
// - [3,2,1] 中的最大值是 3 ，左边部分是 [] ，右边部分是 [2,1] 。
// - 空数组，无子节点。
// - [2,1] 中的最大值是 2 ，左边部分是 [] ，右边部分是 [1] 。
// - 空数组，无子节点。
// - 只有一个元素，所以子节点是一个值为 1 的节点。
// - [0,5] 中的最大值是 5 ，左边部分是 [0] ，右边部分是 [] 。
// - 只有一个元素，所以子节点是一个值为 0 的节点。
// - 空数组，无子节点。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：nums = [3,2,1]
// 输出：[3,null,2,null,1]
//
// 提示：
//
// - 1 <= nums.length <= 1000
//
// - 0 <= nums[i] <= 1000
//
// - nums 中的所有整数 互不相同
//
// 【算法思路】
// 观察笛卡尔树（最大二叉树）的结构性质：每个节点 v 的父节点，是它左侧最近的大于 v 的元素和右侧最近的大于 v 的元素中较小的那一个。
// 从左到右扫描 nums，维护一个节点值单调递减的栈 stk：
// 1) 当栈顶元素的值小于当前值 v 时，不断弹出栈顶并用 last 记录最后一个弹出的节点（它是 v 左侧所有比 v 小的元素中的最大值），循环结束后令 node->left = last；
// 2) 弹出结束后若栈非空，此时栈顶是 v 左侧最近的大于 v 的节点，暂时将 v 挂为栈顶的右孩子（stk.top()->right = node），若右侧还有更大者出现，未来会被新的节点覆盖修正；
// 3) 将当前节点压入栈中。遍历完毕后，栈底元素即为全局最大值（树根）。
//
// 【图示推演】
// 示例：nums = [3, 2, 1, 6, 0, 5]
// v=3: stk=[3]; v=2: 3.right=2, stk=[3,2]; v=1: 2.right=1, stk=[3,2,1]
// v=6: 依次弹出 1,2,3 (last=3), 6.left=3, stk=[6]
// v=0: 6.right=0, stk=[6,0]; v=5: 弹出 0 (last=0), 5.left=0, 6.right=5, stk=[6,5]
// 最终栈底 6 为整棵最大二叉树的根节点
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个元素最多入栈一次、出栈一次。
// - 空间复杂度：O(n)，单调栈最多同时保存 n 个树节点。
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
    TreeNode* constructMaximumBinaryTree(vector<int>& nums) {
        // 维护节点值单调递减的辅助栈
        stack<TreeNode*> stk;
        for (int v : nums) {
            TreeNode* node = new TreeNode(v);
            TreeNode* last = nullptr;
            // 弹出所有比当前值 v 小的栈顶，最后一个弹出者作为 v 的左子树
            while (!stk.empty() && stk.top()->val < v) {
                last = stk.top();
                stk.pop();
            }
            node->left = last;
            // 若栈仍非空，当前节点暂挂为栈顶节点的右孩子
            if (!stk.empty()) {
                stk.top()->right = node;
            }
            stk.push(node);
        }
        while (stk.size() > 1) {
            stk.pop();
        }
        return stk.top();
    }
};