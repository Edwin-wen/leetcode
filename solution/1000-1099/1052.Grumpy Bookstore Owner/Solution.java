// clang-format off
// ============================================================================
// 1052. 爱生气的书店老板 - 方法一：定长滑动窗口
//
// 【算法思路】
// 老板不生气的分钟（grumpy[i] == 0）里的顾客一定会满意，可先直接累加为固定满意人数 tot。
// 秘密技巧能连续消除 minutes 分钟内的生气状态，因此只需在所有长度为 minutes 的窗口中，找出能挽回的最大生气顾客数 mx，答案即为 tot + mx。
//
// 【图示推演】
// customers = [1, 0, 1, 2, 1, 1, 7, 5], grumpy = [0, 1, 0, 1, 0, 1, 0, 1], minutes = 3
// 固定满意客流 tot = 1 + 1 + 1 + 7 = 10
// 生气客流序列:      [0, 0, 0, 2, 0, 1, 0, 5]
// 窗口 [0..2]: 0+0+0 = 0  -> mx = 0
// 窗口 [3..5]: 2+0+1 = 3  -> mx = 3
// 窗口 [5..7]: 1+0+5 = 6  -> mx = 6 (最优窗口在最后 3 分钟)
// 最终答案: tot + mx = 10 + 6 = 16
//
// 【复杂度分析】
// 时间复杂度：O(n)，仅需单次线性扫描；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int cnt = 0;
        int tot = 0;
        for (int i = 0; i < minutes; ++i) {
            // 初始化首个长度为 minutes 的窗口内的生气客流
            cnt += customers[i] * grumpy[i];
            // 同步累计老板本来就不生气时的满意顾客数
            tot += customers[i] * (grumpy[i] ^ 1);
        }
        int mx = cnt;
        int n = customers.length;
        for (int i = minutes; i < n; ++i) {
            cnt += customers[i] * grumpy[i];
            // 窗口向右滑动时移除左端过期分钟的生气客流贡献
            cnt -= customers[i - minutes] * grumpy[i - minutes];
            mx = Math.max(mx, cnt);
            tot += customers[i] * (grumpy[i] ^ 1);
        }
        return tot + mx;
    }
}