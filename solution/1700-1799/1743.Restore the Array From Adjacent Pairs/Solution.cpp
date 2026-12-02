// clang-format off
// ============================================================================
// 1743. 从相邻元素对还原数组 - 方法一：哈希表建图 + 线性递推
//
// 【算法思路】
// 数组中的所有相邻元素对构成一条无向链（路径图）：除了首尾两个端点的度数为 1 外，其余内部节点的度数均为 2。
// 1. 用哈希表 g 建立无向邻接表，记录每个元素的所有相邻元素。
// 2. 找到任意一个度数为 1 的端点作为 ans[0]，其唯一邻居作为 ans[1]。
// 3. 从 i = 2 开始线性递推：ans[i-1] 的两个邻居中，不等于前驱 ans[i-2] 的那个即为 ans[i]。
//
// 【图示推演】
// 例：adjacentPairs = [[2,1], [3,4], [3,2]]
//   邻接表 g = {1:[2], 2:[1,3], 3:[4,2], 4:[3]}
//   选度为 1 的端点 1 -> ans[0]=1, ans[1]=2
//   i=2: g[2]=[1,3]，排除 ans[0]=1 -> ans[2]=3
//   i=3: g[3]=[4,2]，排除 ans[1]=2 -> ans[3]=4 -> 返回 [1, 2, 3, 4]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为原数组长度，建图与线性还原各需 O(n)。
// - 空间复杂度：O(n)，哈希表邻接表存储 n 个节点及 2(n-1) 条有向边。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> restoreArray(vector<vector<int>>& adjacentPairs) {
        int n = adjacentPairs.size() + 1;
        unordered_map<int, vector<int>> g;
        for (auto& e : adjacentPairs) {
            int a = e[0], b = e[1];
            // 构建无向邻接表
            g[a].push_back(b);
            g[b].push_back(a);
        }
        vector<int> ans(n);
        for (auto& [k, v] : g) {
            // 找到度数为 1 的端点作为数组起点 ans[0] 及其唯一邻居 ans[1]
            if (v.size() == 1) {
                ans[0] = k;
                ans[1] = v[0];
                break;
            }
        }
        for (int i = 2; i < n; ++i) {
            auto v = g[ans[i - 1]];
            // 在两个邻居中选择不等于前驱 ans[i-2] 的节点作为下一元素
            ans[i] = v[0] == ans[i - 2] ? v[1] : v[0];
        }
        return ans;
    }
};