// clang-format off
// ============================================================================
// 654. 最大二叉树 - 方法四：显式栈模拟区间分治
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
// 在数组递增或递减的极端输入下，方法一的递归深度可达 n。为消除递归栈溢出的风险，使用显式栈保存待构建的子问题帧 Frame(l, r, side, parent)，表示把区间 [l, r]（或半开区间 [l, r)）构建出的子树挂到 parent 的左（side=0）或右（side=1）孩子上。
// 每次从栈顶弹出一帧：若区间为空则跳过；否则线性扫描区间找出最大值下标并创建节点 node，将其挂接到父节点对应侧（若 parent 为空则作为全局 root），再按「先右后左」顺序将右子区间和左子区间压栈。
//
// 【图示推演】
// 示例：nums = [3, 2, 1, 6, 0, 5]
// 初始栈：[Frame(0, 5, root)]
// 弹出 [0,5]: 最大值 6 (idx=3) -> root=6，压入右 [4,5]、左 [0,2]
// 先弹出左 [0,2]: 最大值 3 -> 6.left=3，压入右 [1,2]、左 [0,-1](空)
// 依此类推直到显式栈为空，返回 root
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，每次出栈对区间做线性扫描求最大值。
// - 空间复杂度：O(n)，显式栈最多保存 O(n) 个待处理区间帧。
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
        struct Frame {
            int l, r, side;
            TreeNode* parent;
        };
        int n = nums.size();
        TreeNode* root = nullptr;
        vector<Frame> stk{{0, n - 1, 0, nullptr}};
        // 从显式栈不断取出待构建区间帧
        while (!stk.empty()) {
            auto cur = stk.back();
            stk.pop_back();
            if (cur.l > cur.r) {
                continue;
            }
            int i = cur.l;
            // 在闭区间 [cur.l, cur.r] 内线性查找最大值下标 i
            for (int j = cur.l; j <= cur.r; ++j) {
                if (nums[i] < nums[j]) {
                    i = j;
                }
            }
            TreeNode* node = new TreeNode(nums[i]);
            if (cur.parent == nullptr) {
                root = node;
            } else if (cur.side == 0) {
                cur.parent->left = node;
            } else {
                cur.parent->right = node;
            }
            // 先将右区间入栈、再将左区间入栈
            stk.push_back({i + 1, cur.r, 1, node});
            stk.push_back({cur.l, i - 1, 0, node});
        }
        return root;
    }
};
