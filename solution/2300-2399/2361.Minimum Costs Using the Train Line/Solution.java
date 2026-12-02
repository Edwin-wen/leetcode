// clang-format off
// ============================================================================
// 2361. 乘坐火车路线的最少费用 - 方法一：动态规划
//
// 【算法思路】
// 定义 f[i] 表示到达车站 i 时处于常规路线的最少费用，g[i] 表示到达车站 i 时处于特快路线的最少费用，初始 f[0] = 0, g[0] = inf（初始在常规路线）。
// 状态转移：常规路线可从上一站任一路线免费转入并支付 a = regular[i-1]，即 f[i] = min(f[i-1], g[i-1]) + a；特快路线可从常规付 expressCost 转入或继续特快，即 g[i] = min(f[i-1] + expressCost, g[i-1]) + b。第 i 站最少费用为 min(f[i], g[i])。
//
// 【图示推演】
// 示例：regular = [1, 6, 9, 5], express = [5, 2, 3, 10], expressCost = 8
//   初始：f[0]=0, g[0]=inf
//   i=1 (a=1, b=5): f[1]=1,  g[1]=0+8+5=13  -> cost[0]=1
//   i=2 (a=6, b=2): f[2]=7,  g[2]=1+8+2=11  -> cost[1]=7
//   i=3 (a=9, b=3): f[3]=16, g[3]=11+3=14   -> cost[2]=14
//   i=4 (a=5, b=10):f[4]=19, g[4]=14+10=24  -> cost[3]=19
//
// 【复杂度分析】
// 时间复杂度：O(n)，线性递推每个车站一次。
// 空间复杂度：O(n)，用于存储 dp 数组 f、g 及结果数组 cost。
// ============================================================================
// clang-format on

class Solution {
    public long[] minimumCosts(int[] regular, int[] express, int expressCost) {
        int n = regular.length;
        long[] f = new long[n + 1];
        long[] g = new long[n + 1];
        // 初始在常规路线，特快状态设为无穷大
        g[0] = 1 << 30;
        long[] cost = new long[n];
        for (int i = 1; i <= n; ++i) {
            int a = regular[i - 1];
            int b = express[i - 1];
            // 转移常规路线最小费用（特快转常规免费）
            f[i] = Math.min(f[i - 1] + a, g[i - 1] + a);
            // 转移特快路线最小费用（常规转特快需付 expressCost）
            g[i] = Math.min(f[i - 1] + expressCost + b, g[i - 1] + b);
            cost[i - 1] = Math.min(f[i], g[i]);
        }
        return cost;
    }
}