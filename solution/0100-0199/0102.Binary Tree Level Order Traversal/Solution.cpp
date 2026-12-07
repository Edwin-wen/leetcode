// clang-format off
// ============================================================================
// 102. 二叉树的层序遍历 - 方法一：广度优先搜索（BFS）
//
// 【题目描述】
// 给你二叉树的根节点 root ，返回其节点值的 层序遍历 。 （即逐层地，从左到右访问所有节点）。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [3,9,20,null,null,15,7]
// 输出：[[3],[9,20],[15,7]]
//
// 示例 2：
//
// 输入：root = [1]
// 输出：[[1]]
//
// 示例 3：
//
// 输入：root = []
// 输出：[]
//
// 提示：
//
// - 树中节点数目在范围 [0, 2000] 内
//
// - -1000 <= Node.val <= 1000
//
// 【算法思路】
// 利用队列先进先出的特性，按层序从上到下、每层从左到右访问所有节点。
// 每轮循环开始时，队列中恰好保存着当前层的全部节点：
// 1. 记录当前队列长度 n，确保本轮只弹出并处理当前层的 n 个节点；
// 2. 依次出队节点，将其值加入本层临时数组 t，并将其非空左右子节点按先左后右顺序入队；
// 3. 本层 n 个节点处理完毕后，将 t 放入结果数组 ans，下一轮队列即精确对应下一层。
//
// 【图示推演】
// 以 root = [3, 9, 20, null, null, 15, 7] 为例：
// 初始队列 q = [3]
// 第 1 轮 (n=1)：出队 3 -> t=[3]，入队 9, 20  | q = [9, 20]    | ans = [[3]]
// 第 2 轮 (n=2)：出队 9, 20 -> t=[9, 20]，入队 15, 7 | q = [15, 7] | ans = [[3], [9, 20]]
// 第 3 轮 (n=2)：出队 15, 7 -> t=[15, 7]        | q = []         | ans = [[3], [9, 20], [15, 7]]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点精确入队和出队各一次；空间复杂度：O(n)，队列最多同时存储一层节点（最坏 O(n)）。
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
    vector<vector<int>> levelOrder(TreeNode* root) {
        vector<vector<int>> ans;
        // 空树直接返回空二维数组
        if (!root) return ans;
        queue<TreeNode*> q{{root}};
        while (!q.empty()) {
            vector<int> t;
            // 锁定当前层节点数量 n，避免将下层新入队节点混入本层
            for (int n = q.size(); n; --n) {
                auto node = q.front();
                q.pop();
                t.push_back(node->val);
                // 按从左到右顺序将下一层非空子节点入队
                if (node->left) {
                    q.push(node->left);
                }
                if (node->right) {
                    q.push(node->right);
                }
            }
            // 本层收集完毕，加入结果集
            ans.push_back(t);
        }
        return ans;
    }
};