// clang-format off
// ============================================================================
// 2361. 乘坐火车路线的最少费用 - 方法二：动态规划（空间优化）
//
// 【算法思路】
// 观察状态转移方程可知，第 i 站的状态 f[i]、g[i] 仅依赖上一站的 f[i-1] 和 g[i-1]。
// 因此只需用两个标量变量 f、g 滚动更新（先用临时变量 ff、gg 计算本站新值再同时赋值），将辅助空间复杂度从 O(n) 降至 O(1)。
//
// 【图示推演】
// 示例：regular = [1, 6, 9, 5], express = [5, 2, 3, 10], expressCost = 8
//   初始：f=0, g=inf
//   i=0: ff=1,  gg=13 -> f=1,  g=13, cost[0]=1
//   i=1: ff=7,  gg=11 -> f=7,  g=11, cost[1]=7
//   i=2: ff=16, gg=14 -> f=16, g=14, cost[2]=14
//   i=3: ff=19, gg=24 -> f=19, g=24, cost[3]=19
//
// 【复杂度分析】
// 时间复杂度：O(n)，线性遍历一次。
// 空间复杂度：O(1)（不计返回的结果数组 cost）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<long long> minimumCosts(vector<int>& regular, vector<int>& express, int expressCost) {
        int n = regular.size();
        long long f = 0;
        long long g = 1 << 30;
        vector<long long> cost(n);
        for (int i = 0; i < n; ++i) {
            int a = regular[i];
            int b = express[i];
            // 滚动计算本站常规路线最小费用
            long long ff = min(f + a, g + a);
            // 滚动计算本站特快路线最小费用
            long long gg = min(f + expressCost + b, g + b);
            f = ff;
            g = gg;
            // 取两条路线中的较小值作为本站最少费用
            cost[i] = min(f, g);
        }
        return cost;
    }
};