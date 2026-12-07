// clang-format off
// ============================================================================
// 1052. 爱生气的书店老板 - 方法一：定长滑动窗口
//
// 【题目描述】
// 有一个书店老板，他的书店开了 n 分钟。每分钟都有一些顾客进入这家商店。给定一个长度为 n 的整数数组 customers ，其中 customers[i] 是在第 i 分钟开始时进入商店的顾客数量，所有这些顾客在第 i 分钟结束后离开。
//
// 在某些分钟内，书店老板会生气。 如果书店老板在第 i 分钟生气，那么 grumpy[i] = 1，否则 grumpy[i] = 0。
//
// 当书店老板生气时，那一分钟的顾客就会不满意，若老板不生气则顾客是满意的。
//
// 书店老板知道一个秘密技巧，能抑制自己的情绪，可以让自己连续 minutes 分钟不生气，但却只能使用一次。
//
// 请你返回 这一天营业下来，最多有多少客户能够感到满意 。
//
// 示例 1：
//
// 输入：customers = [1,0,1,2,1,1,7,5], grumpy = [0,1,0,1,0,1,0,1], minutes = 3
// 输出：16
// 解释：书店老板在最后 3 分钟保持冷静。
// 感到满意的最大客户数量 = 1 + 1 + 1 + 1 + 7 + 5 = 16.
//
// 示例 2：
//
// 输入：customers = [1], grumpy = [0], minutes = 1
// 输出：1
//
// 提示：
//
// - n == customers.length == grumpy.length
//
// - 1 <= minutes <= n <= 2 * 10^4
//
// - 0 <= customers[i] <= 1000
//
// - grumpy[i] == 0 or 1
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
public:
    int maxSatisfied(vector<int>& customers, vector<int>& grumpy, int minutes) {
        int cnt = 0;
        int tot = 0;
        for (int i = 0; i < minutes; ++i) {
            // 累加前 minutes 分钟内因老板生气而原本会流失的客流
            cnt += customers[i] * grumpy[i];
            // grumpy[i] ^ 1 在不生气时为 1，计入固定满意顾客总数
            tot += customers[i] * (grumpy[i] ^ 1);
        }
        int mx = cnt;
        int n = customers.size();
        for (int i = minutes; i < n; ++i) {
            cnt += customers[i] * grumpy[i];
            // 窗口右移：加入新进入的生气客流，减去滑出窗口左端的生气客流
            cnt -= customers[i - minutes] * grumpy[i - minutes];
            mx = max(mx, cnt);
            tot += customers[i] * (grumpy[i] ^ 1);
        }
        return tot + mx;
    }
};