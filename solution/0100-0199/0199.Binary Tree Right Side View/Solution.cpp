// clang-format off
// ============================================================================
// 199. 二叉树的右视图 - 方法一：BFS（右先左后层序遍历）
//
// 【题目描述】
// 给定一个二叉树的 根节点 root，想象自己站在它的右侧，按照从顶部到底部的顺序，返回从右侧所能看到的节点值。
//
// 示例 1：
//
// 输入：root = [1,2,3,null,5,null,4]
//
// 输出：[1,3,4]
//
// 解释：
//
// [图示见题面]
//
// 示例 2：
//
// 输入：root = [1,2,3,4,null,null,null,5]
//
// 输出：[1,3,4,5]
//
// 解释：
//
// [图示见题面]
//
// 示例 3：
//
// 输入：root = [1,null,3]
//
// 输出：[1,3]
//
// 示例 4：
//
// 输入：root = []
//
// 输出：[]
//
// 提示:
//
// - 二叉树的节点个数的范围是 [0,100]
//
// - -100 <= Node.val <= 100
//
// 【算法思路】
// 站在二叉树右侧所能看到的节点，即每一层最右侧的节点。
// 使用 BFS 层序遍历：在扩展每一层节点时，刻意先将右子节点入队、再将左子节点入队。这样每一层的节点在队列中恰好是「从右到左」排列的。
// 因此每层开始前，队头元素就是当前层最右侧的节点，直接将其值加入答案，随后一次性弹出本层全部节点并将它们的孩子按「先右后左」入队。
//
// 【图示推演】
// 示例：root = [1, 2, 3, null, 5, null, 4]
// 层 0 队列：[1]       -> 队头 1 加入 ans=[1] -> 先入右 3 再入左 2
// 层 1 队列：[3, 2]    -> 队头 3 加入 ans=[1, 3] -> 3 入右 4；2 入右 5
// 层 2 队列：[4, 5]    -> 队头 4 加入 ans=[1, 3, 4] -> 无子节点，结束
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点入队出队各一次（n 为树节点总数）。
// - 空间复杂度：O(n)，队列最多存储一层的节点数，最坏为 O(n)。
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
    vector<int> rightSideView(TreeNode* root) {
        vector<int> ans;
        if (!root) {
            return ans;
        }
        queue<TreeNode*> q{{root}};
        while (q.size()) {
            // 因为每层先右后左入队，本层遍历前的队头必为该层最右节点
            ans.push_back(q.front()->val);
            // 固定本层节点个数 k，将整层节点全部出队扩展下一层
            for (int k = q.size(); k; --k) {
                auto node = q.front();
                q.pop();
                // 必须先将右孩子入队、再将左孩子入队，保证下一层队头依然是最右节点
                if (node->right) {
                    q.push(node->right);
                }
                if (node->left) {
                    q.push(node->left);
                }
            }
        }
        return ans;
    }
};
