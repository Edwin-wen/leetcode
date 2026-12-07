// clang-format off
// ============================================================================
// 1214. 查找两棵二叉搜索树之和 - 方法一：中序遍历 + 双指针
// 【题目描述】
// 给出两棵二叉搜索树的根节点 root1 和 root2 ，请你从两棵树中各找出一个节点，使得这两个节点的值之和等于目标值 Target。
//
// 如果可以找到返回 True，否则返回 False。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root1 = [2,1,4], root2 = [1,0,3], target = 5
// 输出：true
// 解释：2 加 3 和为 5 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root1 = [0,-10,10], root2 = [5,1,7,0,2], target = 18
// 输出：false
//
// 提示：
//
// - 每棵树上节点数在 [1, 5000] 范围内。
//
// - -10^9 <= Node.val, target <= 10^9
//
// 【算法思路】
// 1. 二叉搜索树的中序遍历结果为严格递增序列：分别对 root1 与 root2 执行中序遍历，得到有序数组 nums[0] 与 nums[1]。
// 2. 使用相向双指针：i 从 nums[0] 最左端出发，j 从 nums[1] 最右端出发，根据两数之和与 target 的大小关系移动指针，相等则返回 true。
// 【图示推演】
// root1 中序: [1, 2, 4], root2 中序: [0, 1, 3], target = 5
// i=0(1), j=2(3): 1+3=4 < 5 -> i++
// i=1(2), j=2(3): 2+3=5 == 5 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(m + n)，m、n 分别为两棵树的节点数；空间复杂度：O(m + n)。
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
    bool twoSumBSTs(TreeNode* root1, TreeNode* root2, int target) {
        vector<int> nums[2];
        function<void(TreeNode*, int)> dfs = [&](TreeNode* root, int i) {
            if (!root) {
                return;
            }
            // 中序遍历 BST 将节点值按升序存入 nums[i]
            dfs(root->left, i);
            nums[i].push_back(root->val);
            dfs(root->right, i);
        };
        dfs(root1, 0);
        dfs(root2, 1);
        int i = 0, j = nums[1].size() - 1;
        while (i < nums[0].size() && j >= 0) {
            int x = nums[0][i] + nums[1][j];
            if (x == target) {
                return true;
            }
            if (x < target) {
                ++i;
            // 初始化双指针：i 指向首树最小值，j 指向次树最大值
            } else {
                --j;
            }
        }
        return false;
    }
// 两数之和偏小则增大左指针，偏大则减小右指针
};