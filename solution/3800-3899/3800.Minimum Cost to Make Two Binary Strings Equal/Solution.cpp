// clang-format off
// ============================================================================
// 3800. 使二进制字符串相等的最小成本 - 方法一：分类讨论
// 【算法思路】
// 只需关注 s[i] != t[i] 的位置，按 s[i] 为 '0' 或 '1' 将错位分为两类，计数为 diff[0] 和 diff[1]，记 mx = max(diff[0], diff[1])，mn = min(diff[0], diff[1])。
// 一次同串交换可同时消除一个 diff[0] 和一个 diff[1]；一次跨串交换可将多的一类转为少的一类；一次翻转可消除单个错位。
// 因此最优总成本必为以下三种策略的最小值：
// 1. 全部单点翻转：(diff[0] + diff[1]) * flipCost；
// 2. 先同串交换 mn 对，再翻转剩余 mx - mn 个：mn * swapCost + (mx - mn) * flipCost；
// 3. 先用 crossCost 将两类数量尽量拉平到 avg = (mx + mn) / 2，再全部同串交换，若总错位为奇数则翻转最后 1 个。
// 【图示推演】
// 以 s = 「01000」, t = 「10111」, flip=10, swap=2, cross=2 为例：
// 错位统计: diff[0] = 4, diff[1] = 1 -> mx = 4, mn = 1
// 策略 1（全翻转）: 5 * 10 = 50
// 策略 2（交换 1 对 + 翻转 3 个）: 1*2 + 3*10 = 32
// 策略 3（avg=2: 跨串 1 次 + 同串 2 次 + 翻转 1 次）: 1*2 + 2*2 + 1*10 = 16 -> 最优为 16
// 【复杂度分析】
// 时间复杂度：O(n)，一次遍历统计两类错位数量，随后 O(1) 比较三种策略。
// 空间复杂度：O(1)，仅使用常数个变量。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minimumCost(string s, string t, int flipCost, int swapCost, int crossCost) {
        long long diff[2] = {0, 0};
        int n = s.size();
        for (int i = 0; i < n; i++) {
            if (s[i] != t[i]) {
                // 统计两类不同位置的数量：s[i]=='0' 与 s[i]=='1'
                diff[s[i] - '0']++;
            }
        }

        long long ans = (diff[0] + diff[1]) * flipCost;

        long long mx = max(diff[0], diff[1]);
        long long mn = min(diff[0], diff[1]);
        // 策略 2：尽量同串交换配对，剩余单点翻转
        ans = min(ans, mn * 1LL * swapCost + (mx - mn) * flipCost);

        long long avg = (mx + mn) / 2;
        // 策略 3：先跨串交换平衡两类数量，再同串交换，奇数余量单点翻转
        ans = min(ans, (avg - mn) * crossCost + avg * swapCost + (mx + mn - avg * 2) * flipCost);

        return ans;
    }
};
