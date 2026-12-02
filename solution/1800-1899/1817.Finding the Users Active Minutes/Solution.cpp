// clang-format off
// ============================================================================
// 1817. 查找用户活跃分钟数 - 方法一：哈希表 + 哈希集合
//
// 【算法思路】
// 使用哈希表 d 将每个用户 ID 映射到其操作时间的哈希集合，自动对同一用户在同一分钟的多次操作去重。
// 遍历 logs 填充 d 后，每个用户对应的集合大小即为其用户活跃分钟数 UAM，
// 将其计入结果数组 ans[UAM - 1] 中即可。
//
// 【图示推演】
// 示例: logs = [[0,5],[1,2],[0,2],[0,5],[1,3]], k = 5
//   用户 0 -> {2, 5} (UAM = 2)
//   用户 1 -> {2, 3} (UAM = 2)
//   统计分布: ans[2 - 1] = 2 -> 返回 [0, 2, 0, 0, 0]。
//
// 【复杂度分析】
// 时间复杂度：O(n + k)，遍历日志 O(n)，初始化与统计结果数组 O(k)。
// 空间复杂度：O(n)，哈希表与集合共存储至多 n 条记录。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> findingUsersActiveMinutes(vector<vector<int>>& logs, int k) {
        unordered_map<int, unordered_set<int>> d;
        for (auto& log : logs) {
            int i = log[0], t = log[1];
            // 将操作时间存入对应用户的集合中自动去重
            d[i].insert(t);
        }
        vector<int> ans(k);
        for (auto& [_, ts] : d) {
            // 按用户去重后的活跃分钟数 UAM 累加对应下标（1-based 转 0-based）
            ++ans[ts.size() - 1];
        }
        return ans;
    }
};