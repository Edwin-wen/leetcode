// clang-format off
// ============================================================================
// 655. 输出二叉树 - 方法二：两次 BFS（层序求高 + 层序填表）
//
// 【算法思路】
// 把方法一中的两次递归 DFS 改写为两次迭代层序 BFS：
// 第一次 BFS 按层遍历二叉树，每完整扩展一层就将高度 h 加 1（初始 h = -1，遍历完根所在层后变为 0），从而求出树高 h 并创建 (h + 1) x (2^(h + 1) - 1) 的结果矩阵。
// 第二次 BFS 在队列中维护三元组 (node, r, c)，初始将 (root, 0, (n - 1) / 2) 入队；每次出队填写矩阵位置 [r][c]，再把非空左右子节点按列偏移量 2^(h - r - 1) 推入队列。
//
// 【图示推演】
// 示例：root = [1, 2]，首次 BFS 经历 2 层 -> h = 1 -> m = 2, n = 3
// 二次 BFS 初始队列：[(1, r=0, c=1)]
// 出队 (1, 0, 1): 填 ans[0][1]='1'，偏移 2^(1-0-1)=1，左子入队 (2, 1, 0)
// 出队 (2, 1, 0): 填 ans[1][0]='2'，得到 [['','1',''], ['2','','']]
//
// 【复杂度分析】
// - 时间复杂度：O(h * 2^h)，受限于输出矩阵的总单元格数量。
// - 空间复杂度：O(2^h)（树节点队列宽度上界；不计返回矩阵时，队列最多容纳一层的节点）。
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
    vector<vector<string>> printTree(TreeNode* root) {
        int h = height(root);
        int m = h + 1, n = (1 << (h + 1)) - 1;
        vector<vector<string>> ans(m, vector<string>(n, ""));
        // 队列保存节点及其目标矩阵坐标 (r, c)
        queue<tuple<TreeNode*, int, int>> q;
        q.push({root, 0, (n - 1) / 2});
        while (!q.empty()) {
            auto p = q.front();
            q.pop();
            root = get<0>(p);
            int r = get<1>(p), c = get<2>(p);
            // 填入当前节点值，按偏移量将非空左右孩子坐标入队
            ans[r][c] = to_string(root->val);
            if (root->left) q.push({root->left, r + 1, c - pow(2, h - r - 1)});
            if (root->right) q.push({root->right, r + 1, c + pow(2, h - r - 1)});
        }
        return ans;
    }

    // 第一次 BFS 按层统计树高 h
    int height(TreeNode* root) {
        int h = -1;
        queue<TreeNode*> q{{root}};
        while (!q.empty()) {
            ++h;
            for (int n = q.size(); n; --n) {
                root = q.front();
                q.pop();
                if (root->left) q.push(root->left);
                if (root->right) q.push(root->right);
            }
        }
        return h;
    }
};