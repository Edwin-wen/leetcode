// clang-format off
// ============================================================================
// 2471. 逐层排序二叉树所需的最少操作数目 - 方法一：BFS + 离散化 + 置换环交换
// 【题目描述】
// 给你一个 值互不相同 的二叉树的根节点 root 。
//
// 在一步操作中，你可以选择 同一层 上任意两个节点，交换这两个节点的值。
//
// 返回每一层按 严格递增顺序 排序所需的最少操作数目。
//
// 节点的 层数 是该节点和根节点之间的路径的边数。
//
// 示例 1 ：
//
// [图示见题面]
//
// 输入：root = [1,4,3,7,6,8,5,null,null,null,null,9,null,10]
// 输出：3
// 解释：
// - 交换 4 和 3 。第 2 层变为 [3,4] 。
// - 交换 7 和 5 。第 3 层变为 [5,6,8,7] 。
// - 交换 8 和 7 。第 3 层变为 [5,6,7,8] 。
// 共计用了 3 步操作，所以返回 3 。
// 可以证明 3 是需要的最少操作数目。
//
// 示例 2 ：
//
// [图示见题面]
//
// 输入：root = [1,3,2,7,6,5,4]
// 输出：3
// 解释：
// - 交换 3 和 2 。第 2 层变为 [2,3] 。
// - 交换 7 和 4 。第 3 层变为 [4,6,5,7] 。
// - 交换 6 和 5 。第 3 层变为 [4,5,6,7] 。
// 共计用了 3 步操作，所以返回 3 。
// 可以证明 3 是需要的最少操作数目。
//
// 示例 3 ：
//
// [图示见题面]
//
// 输入：root = [1,2,3,4,5,6]
// 输出：0
// 解释：每一层已经按递增顺序排序，所以返回 0 。
//
// 提示：
//
// - 树中节点的数目在范围 [1, 10^5] 。
//
// - 1 <= Node.val <= 10^5
//
// - 树中的所有值 互不相同 。
//
// 【算法思路】
// 使用 BFS 按层遍历二叉树，收集每一层的节点值数组 t，各层之间的排序操作相互独立。
// 对于单层数组，将其排序并离散化映射到目标下标 0..m-1；随后遍历每个位置 i，若 t[i] != i 则不断将 t[i] 交换到其目标位置 t[t[i]]，每交换一次使至少一个元素归位，总交换次数即为该层最少操作数。
// 将所有层的最少交换次数累加即为答案。
// 【图示推演】
// 示例某层: t = [7, 6, 8, 5]
// 排序后:   [5, 6, 7, 8] -> 离散化映射: 5->0, 6->1, 7->2, 8->3
// 映射后 t = [2, 1, 3, 0]
// i=0: t[0]=2 != 0 -> swap(t[0], t[2]) -> [3, 1, 2, 0] (+1)
//      t[0]=3 != 0 -> swap(t[0], t[3]) -> [0, 1, 2, 3] (+1)
// 所有元素已归位，该层最少操作数为 2。
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为二叉树节点数，每层排序与离散化总耗时 O(n log n)，置换归位总耗时 O(n)。
// 空间复杂度：O(n)，BFS 队列与每层辅助数组及哈希表空间总计 O(n)。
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
    int minimumOperations(TreeNode* root) {
        queue<TreeNode*> q{{root}};
        int ans = 0;
        auto f = [](vector<int>& t) {
            int n = t.size();
            vector<int> alls(t.begin(), t.end());
            sort(alls.begin(), alls.end());
            unordered_map<int, int> m;
            int ans = 0;
            // 排序后建立值到目标下标的离散化映射
            for (int i = 0; i < n; ++i) m[alls[i]] = i;
            for (int i = 0; i < n; ++i) t[i] = m[t[i]];
            for (int i = 0; i < n; ++i) {
                // 不断将当前元素交换到其目标位置，直到归位
                while (t[i] != i) {
                    swap(t[i], t[t[i]]);
                    ++ans;
                }
            }
            return ans;
        };
        while (!q.empty()) {
            vector<int> t;
            for (int n = q.size(); n; --n) {
                auto node = q.front();
                q.pop();
                t.emplace_back(node->val);
                if (node->left) q.push(node->left);
                if (node->right) q.push(node->right);
            }
            // 累加当前层排序所需的最少交换次数
            ans += f(t);
        }
        return ans;
    }
};