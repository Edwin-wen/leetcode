// clang-format off
// ============================================================================
// 1282. 用户分组 - 方法一：按组大小分桶切分
// 【算法思路】
// 同一组大小 i 的用户必须被划分到若干个大小恰好为 i 的组中，且题目保证输入一定存在有效解。
// 使用长度为 n + 1 的桶数组（或哈希表）g，将每个用户编号 i 放入对应的桶 g[groupSizes[i]] 中。
// 遍历每个桶 g[size]，以步长 size 将桶内用户切分为若干连续子数组，依次加入答案列表即可。
// 【图示推演】
// 示例 1：groupSizes = [3,3,3,3,3,1,3]
//   分桶结果：
//     g[1] = [5]
//     g[3] = [0, 1, 2, 3, 4, 6]
//   按步长切分：
//     g[1] 按步长 1 切分 -> [5]
//     g[3] 按步长 3 切分 -> [0, 1, 2], [3, 4, 6]
//   返回 [[5], [0, 1, 2], [3, 4, 6]]
// 【复杂度分析】
// 时间复杂度：O(n)，每个用户入桶和切分各访问一次；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> groupThePeople(vector<int>& groupSizes) {
        int n = groupSizes.size();
        // g[k] 收集所有要求组大小为 k 的用户编号
        vector<vector<int>> g(n + 1);
        for (int i = 0; i < n; ++i) {
            g[groupSizes[i]].push_back(i);
        }
        vector<vector<int>> ans;
        for (int i = 0; i < g.size(); ++i) {
            // 将桶 g[i] 按步长 i 切分为若干个大小为 i 的分组
            for (int j = 0; j < g[i].size(); j += i) {
                vector<int> t(g[i].begin() + j, g[i].begin() + j + i);
                // 将切分出的完整分组加入结果集
                ans.push_back(t);
            }
        }
        return ans;
    }
};