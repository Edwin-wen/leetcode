// clang-format off
// ============================================================================
// 95. 不同的二叉搜索树 II：DFS
//
// 【题目描述】
// 给你一个整数 n ，请你生成并返回所有由 n 个节点组成且节点值从 1 到 n 互不相同的不同 二叉搜索树 。可以按 任意顺序 返回答案。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 3
// 输出：[[1,null,2,null,3],[1,null,3,2],[2,1,3],[3,1,null,null,2],[3,2,null,1]]
//
// 示例 2：
//
// 输入：n = 1
// 输出：[[1]]
//
// 提示：
//
// - 1
//
// 【算法思路】
// 利用二叉搜索树的性质（左子树所有节点值 < 根节点值 < 右子树所有节点值），设计递归函数 dfs(i, j) 返回用闭区间 [i, j] 内全部整数构造出的所有互异 BST 的根节点列表。
// 当 i > j 时空区间对应唯一的空树（列表只含 null）；当 i <= j 时，枚举每个数 v 作为根节点，递归生成左子树列表 dfs(i, v-1) 与右子树列表 dfs(v+1, j)，再通过二重循环做笛卡尔积组合成以 v 为根的所有 BST。
//
// 【图示推演】
// 示例：n = 3，调用 dfs(1, 3) 枚举根节点 v = 1, 2, 3：
// ├─ v = 1: 左 dfs(1,0)=[null], 右 dfs(2,3)=[2->null/3, 3->2/null] -> 拼出 2 棵树
// ├─ v = 2: 左 dfs(1,1)=[1],    右 dfs(3,3)=[3]                    -> 拼出 1 棵树 (2->1/3)
// └─ v = 3: 左 dfs(1,2)=[1->null/2, 2->1/null], 右 dfs(4,3)=[null] -> 拼出 2 棵树
// 合计生成 2 + 1 + 2 = 5 棵不同的二叉搜索树
//
// 【复杂度分析】
// 时间复杂度：O(n * G(n))，G(n) 为卡特兰数（合法 BST 总数），每棵树至多含 n 个节点；空间复杂度：O(n * G(n))。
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
    vector<TreeNode*> generateTrees(int n) {
        function<vector<TreeNode*>(int, int)> dfs = [&](int i, int j) {
            // 区间为空时必须返回含一个 nullptr 的列表，使笛卡尔积能正常拼接单侧空子树
            if (i > j) {
                return vector<TreeNode*>{nullptr};
            }
            vector<TreeNode*> ans;
            // 枚举 v 作为当前区间 [i, j] 的根节点，自然划分出左右子树值域
            for (int v = i; v <= j; ++v) {
                auto left = dfs(i, v - 1);
                auto right = dfs(v + 1, j);
                // 对左右子树集合求笛卡尔积，构造所有以 v 为根的树结构
                for (auto l : left) {
                    for (auto r : right) {
                        ans.push_back(new TreeNode(v, l, r));
                    }
                }
            }
            return ans;
        };
        return dfs(1, n);
    }
};