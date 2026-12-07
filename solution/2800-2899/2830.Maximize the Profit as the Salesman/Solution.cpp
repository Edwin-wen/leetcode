// clang-format off
// ============================================================================
// 2830. 销售利润最大化 - 方法一：排序 + 二分查找 + 动态规划
//
// 【算法思路】
// 将所有购买要约按结束位置 end 从小到大排序，转化为经典的带权区间调度问题。
// 定义 f[i] 表示考虑前 i 个要约能获得的最大金币数。对于第 i 个要约 [s, e, v]：
// 不选它时收益为 f[i - 1]；选它时需找到所有满足 end < s 的要约个数 j（二分查找第一个 >= s 的位置），收益为 f[j] + v。
//
// 【图示推演】
// 以 offers = [[0,0,1], [0,2,2], [1,3,2]] 为例（已按 end 排序）：
//   g = [0, 2, 3], f = [0, 0, 0, 0]
//   i=1: [0,0,1], lower_bound(g, 0)=0 -> f[1] = max(f[0], f[0]+1) = 1
//   i=2: [0,2,2], lower_bound(g, 0)=0 -> f[2] = max(f[1], f[0]+2) = 2
//   i=3: [1,3,2], lower_bound(g, 1)=1 -> f[3] = max(f[2], f[1]+2) = 3
//   最终答案 f[3] = 3
//
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为要约数量，排序与 m 次二分查找均为 O(m log m)。
// 空间复杂度：O(m)，用于存储 DP 数组 f 与结束位置数组 g。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximizeTheProfit(int n, vector<vector<int>>& offers) {
        // 按要约结束位置 end 从小到大排序
        sort(offers.begin(), offers.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[1] < b[1];
        });
        n = offers.size();
        vector<int> f(n + 1);
        vector<int> g;
        // 提取排序后的结束位置数组 g，便于二分查找
        for (auto& o : offers) {
            g.push_back(o[1]);
        }
        for (int i = 1; i <= n; ++i) {
            auto o = offers[i - 1];
            // 二分找到第一个 end >= start 的位置，即兼容前驱的个数 j
            int j = lower_bound(g.begin(), g.end(), o[0]) - g.begin();
            // 状态转移：不选当前要约 vs 选当前要约并衔接 f[j]
            f[i] = max(f[i - 1], f[j] + o[2]);
        }
        return f[n];
    }
};