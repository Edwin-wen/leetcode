// clang-format off
// ============================================================================
// 3157. 找到具有最小和的树的层数 - 方法一：广度优先搜索（层序遍历）
//
// 【题目描述】
// 给定一棵二叉树的根 root，其中每个节点有一个值，返回树中 层和最小 的层数（如果相等，返回 最低 的层数）。
//
// 注意 树的根节点在第一层，其它任何节点的层数是它到根节点的距离+1。
//
// 示例 1：
//
// 输入：root = [50,6,2,30,80,7]
//
// 输出：2
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [36,17,10,null,null,24]
//
// 输出：3
//
// 解释：
//
// [图示见题面]
//
// 示例 3：
//
// 输入：root = [5,null,5,null,5]
//
// 输出：1
//
// 解释：
//
// [图示见题面]
//
// 提示：
//
// - 树中节点数量的范围是 [1, 10^5]。
//
// - 1 <= Node.val <= 10^9
//
// 【算法思路】
// 利用队列对二叉树进行层序遍历（BFS），层号从 1 开始递增。
// 每次遍历当前层的全部节点并累加其节点值之和 t，同时将下一层子节点入队。
// 当当前层和 t 严格小于历史最小和 s 时更新 s 和答案层数 ans（严格小于保证了层和相等时保留较浅层数）。
//
// 【图示推演】
// 以 root = [50, 6, 2, 30, 80, 7] 为例：
//   第 1 层: [50]          -> 和 t = 50 -> 更新 min_s = 50, ans = 1
//   第 2 层: [6, 2]        -> 和 t = 8  -> 更新 min_s = 8,  ans = 2
//   第 3 层: [30, 80, 7]   -> 和 t = 117 -> 117 >= 8，不更新
//   最终返回层号 2。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点总数，每个节点恰好入队出队一次。
// 空间复杂度：O(n)，队列中最多同时存储二叉树最宽一层的节点。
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
    int minimumLevel(TreeNode* root) {
        queue<TreeNode*> q{{root}};
        int ans = 0;
        long long s = 1LL << 60;
        // 按层进行 BFS 遍历，level 记录当前层号（从 1 开始）
        for (int level = 1; q.size(); ++level) {
            long long t = 0;
            // 仅弹出当前层的 m 个节点并累加该层节点值之和 t
            for (int m = q.size(); m; --m) {
                TreeNode* node = q.front();
                q.pop();
                t += node->val;
                if (node->left) {
                    q.push(node->left);
                }
                if (node->right) {
                    q.push(node->right);
                }
            }
            // 严格小于时才更新最小和与层号，确保相等时返回最浅层
            if (s > t) {
                s = t;
                ans = level;
            }
        }
        return ans;
    }
};