// clang-format off
// ============================================================================
// 513. 找树左下角的值 - 方法一：广度优先搜索（BFS）
//
// 【题目描述】
// 给定一个二叉树的 根节点 root。
//
// 请找出该二叉树的 最底层 最左边 节点的值。
//
// 示例 1:
//
// [图示见题面]
//
// 输入：root = [2,1,3]
// 输出：1
// 解释：最后一行是 [1, 3]，因此最左边的值是 1。
//
// 示例 2:
//
// [图示见题面]
//
// 输入：[1,2,3,4,null,5,6,null,null,7]
// 输出：7
// 解释：最后一层只有节点 7。
//
// 提示:
//
// - 二叉树的节点个数的范围是 [1, 10^4]
//
// - -2^31 <= Node.val <= 2^31 - 1
//
// 【算法思路】
// 按层从左到右进行 BFS 层序遍历，每进入新的一层时，队首节点恰好就是当前层的最左侧节点。
// 因此在每层循环开始前用队首节点值覆盖 ans，当整棵树层序遍历结束时，ans 记录的就是最底层最左节点的值。
//
// 【图示推演】
// 以 root = [1, 2, 3, 4, null, 5, 6, null, null, 7] 为例：
// 第 1 层：[1] -> ans = 1
// 第 2 层：[2, 3] -> ans = 2
// 第 3 层：[4, 5, 6] -> ans = 4
// 第 4 层：[7] -> ans = 7 -> 队列空，返回 7
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)。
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
    int findBottomLeftValue(TreeNode* root) {
        queue<TreeNode*> q{{root}};
        int ans = 0;
        while (!q.empty()) {
            // 进入每一层前，队首元素即当前层最左侧节点
            ans = q.front()->val;
            // 按当前层节点数批量出队并将左右孩子依次入队
            for (int i = q.size(); i; --i) {
                TreeNode* node = q.front();
                q.pop();
                // 先入左孩子再入右孩子，确保下层队首仍为最左节点
                if (node->left) q.push(node->left);
                if (node->right) q.push(node->right);
            }
        }
        return ans;
    }
};