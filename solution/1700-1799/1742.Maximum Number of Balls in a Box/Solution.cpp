// clang-format off
// ============================================================================
// 1742. 盒子中小球的最大数量 - 方法一：定长数组计数模拟
//
// 【算法思路】
// 题目中 highLimit <= 10^5，任意小球编号的各位数字之和最大不超过 9 * 5 = 45，因此只需开辟长度为 50 的定长数组 cnt 统计每个盒子内的小球数量。
// 遍历区间 [lowLimit, highLimit] 内的每个编号，循环取模求和得到目标盒子编号 y 并令 cnt[y]++，最终返回 cnt 中的最大值即可。
//
// 【图示推演】
// 例：lowLimit = 1, highLimit = 10
//   编号 1..9 -> 分别放入盒子 1..9，各 1 个球
//   编号 10   -> 数位和 1+0 = 1 -> 放入盒子 1，盒子 1 变为 2 个球
//   所有盒子中最大球数 max(cnt) = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n * log10(highLimit))，其中 n = highLimit - lowLimit + 1，每个数求数位和耗时 O(log10(highLimit))。
// - 空间复杂度：O(1)，定长计数数组大小固定为 50。
// ============================================================================
// clang-format on

class Solution {
public:
    int countBalls(int lowLimit, int highLimit) {
        int cnt[50] = {0};
        int ans = 0;
        for (int i = lowLimit; i <= highLimit; ++i) {
            int y = 0;
            for (int x = i; x; x /= 10) {
                // 累加当前小球编号的各位数字之和作为盒子编号
                y += x % 10;
            }
            // 放入对应盒子并同步更新最大小球数量
            ans = max(ans, ++cnt[y]);
        }
        return ans;
    }
};