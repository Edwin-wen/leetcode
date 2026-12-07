// clang-format off
// ============================================================================
// 2813. 子序列最大优雅度 - 方法一：贪心
//
// 【算法思路】
// 按利润从大到小排序，先贪心选出利润最大的前 k 个项目，累加总利润 tot，并用集合 vis 记录已选类别、用栈 dup 记录重复类别项目的利润（栈顶最小）。
// 继续遍历剩余项目：若类别已在 vis 中或 dup 为空，则替换无法增加不同类别数（反而降低利润），直接跳过。
// 否则将 dup 栈顶（重复类别中利润最小者）替换为当前新类别项目，更新 tot、vis 与最大优雅度 tot + |vis|^2。
//
// 【图示推演】
// items = [[10,1], [5,1], [3,2]] (已按利润降序), k = 2
// 前 k=2 项: 选 [10,1], [5,1] -> tot=15, vis={1}, dup=[5], ans = 15 + 1^2 = 16
// 第 3 项 [3,2]: 类别 2 未出现且 dup 非空
//   弹出 dup 顶 5 换入 3 -> tot = 15 - 5 + 3 = 13, vis={1, 2}
//   新优雅度 = 13 + 2^2 = 17 > 16 -> 更新 ans = 17
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为项目总数。
// ============================================================================
// clang-format on

class Solution {
public:
    long long findMaximumElegance(vector<vector<int>>& items, int k) {
        // 按项目利润从大到小排序
        sort(items.begin(), items.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[0] > b[0];
        });
        long long tot = 0;
        unordered_set<int> vis;
        stack<int> dup;
        for (int i = 0; i < k; ++i) {
            int p = items[i][0], c = items[i][1];
            tot += p;
            if (vis.count(c)) {
                // 记录已出现过的重复类别利润，栈顶为当前可替换的最小利润
                dup.push(p);
            } else {
                vis.insert(c);
            }
        }
        int n = items.size();
        long long ans = tot + 1LL * vis.size() * vis.size();
        for (int i = k; i < n; ++i) {
            int p = items[i][0], c = items[i][1];
            if (vis.count(c) || dup.empty()) {
                continue;
            }
            vis.insert(c);
            // 用新类别项目替换重复类别中利润最小者，尝试提升优雅度
            tot += p - dup.top();
            dup.pop();
            ans = max(ans, tot + (long long) (1LL * vis.size() * vis.size()));
        }
        return ans;
    }
};