// clang-format off
// ============================================================================
// 623. 在二叉树中增加一行 - 方法二：BFS
//
// 【算法思路】
// 同样先特判 depth == 1 创建新根节点。
// 当 depth > 1 时，使用队列按层进行广度优先遍历，记录当前层数 i；当推进至第 depth - 1 层时，对该层每个节点将其原左、右子树分别挂到新建的 val 节点之下，再更新该节点的左右指针。
//
// 【图示推演】
// root = [4, 2, null, 3, 1], val = 1, depth = 3
//   第 1 层入队: [4]
//   第 2 层出队 4, 入队: [2]
//   第 2 层 == depth - 1: 为节点 2 创建新左(1)->left=3 与新右(1)->right=null
//   (注: 节点 2 原右空也会生成值为 1 的右子节点)
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（队列最多容纳一层的节点数），其中 n 为二叉树节点数。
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
    TreeNode* addOneRow(TreeNode* root, int val, int depth) {
        // 特判 depth == 1 的新建根节点情形
        if (depth == 1) return new TreeNode(val, root, nullptr);
        queue<TreeNode*> q{{root}};
        int i = 0;
        while (!q.empty()) {
            ++i;
            // 按层弹出当前层全部节点并扩展下一层
            for (int k = q.size(); k; --k) {
                TreeNode* node = q.front();
                q.pop();
                if (node->left) q.push(node->left);
                if (node->right) q.push(node->right);
                // 若当前正好是第 depth - 1 层，则对每个节点插入新行
                if (i == depth - 1) {
                    node->left = new TreeNode(val, node->left, nullptr);
                    node->right = new TreeNode(val, nullptr, node->right);
                }
            }
        }
        return root;
    }
};