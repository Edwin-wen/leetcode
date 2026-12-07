// clang-format off
// ============================================================================
// 3800. 使二进制字符串相等的最小成本 - 方法一：分类讨论
// 【题目描述】
// 给你两个长度为 n 的二进制字符串 s 和 t，以及三个 正整数 flipCost、swapCost 和 crossCost。
//
// 你可以对字符串 s 和 t 应用以下操作任意次（顺序不限）：
//
// - 选择任意下标 i，翻转 s[i] 或 t[i]（将 '0' 变为 '1' 或将 '1' 变为 '0'）。此操作的成本为 flipCost。
//
// - 选择两个 不同 下标 i 和 j，交换 s[i] 和 s[j] 或 t[i] 和 t[j]。此操作的成本为 swapCost。
//
// - 选择一个下标 i，交换 s[i] 和 t[i]。此操作的成本为 crossCost。
//
// 返回使字符串 s 和 t 相等所需的 最小总成本。
//
// 示例 1：
//
// 输入: s = "01000", t = "10111", flipCost = 10, swapCost = 2, crossCost = 2
//
// 输出: 16
//
// 解释:
//
// 我们可以执行以下操作：
//
// - 交换 s[0] 和 s[1]（swapCost = 2）。操作后，s = "10000"，t = "10111"。
//
// - 交换 s[2] 和 t[2]（crossCost = 2）。操作后，s = "10100"，t = "10011"。
//
// - 交换 s[2] 和 s[3]（swapCost = 2）。操作后，s = "10010"，t = "10011"。
//
// - 翻转 s[4]（flipCost = 10）。操作后，s = t = "10011"。
//
// 总成本为 2 + 2 + 2 + 10 = 16。
//
// 示例 2：
//
// 输入: s = "001", t = "110", flipCost = 2, swapCost = 100, crossCost = 100
//
// 输出: 6
//
// 解释:
//
// 翻转 s 的所有位即可使两个字符串相等，总成本为 3 * flipCost = 3 * 2 = 6。
//
// 示例 3：
//
// 输入: s = "1010", t = "1010", flipCost = 5, swapCost = 5, crossCost = 5
//
// 输出: 0
//
// 解释:
//
// 字符串已经相等，因此不需要任何操作。
//
// 提示：
//
// - n == s.length == t.length
//
// - 1 <= n <= 10^5
//
// - 1 <= flipCost, swapCost, crossCost <= 10^9
//
// - s 和 t 仅由字符 '0' 和 '1' 组成。
//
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
    public long minimumCost(String s, String t, int flipCost, int swapCost, int crossCost) {
        long[] diff = new long[2];
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char c1 = s.charAt(i), c2 = t.charAt(i);
            if (c1 != c2) {
                // 分别统计 (0,1) 与 (1,0) 两类错位的个数
                diff[c1 - '0']++;
            }
        }

        long ans = (diff[0] + diff[1]) * flipCost;

        long mx = Math.max(diff[0], diff[1]);
        long mn = Math.min(diff[0], diff[1]);
        // 策略 2：先同串交换 mn 对，剩余 mx - mn 个直接翻转
        ans = Math.min(ans, mn * swapCost + (mx - mn) * flipCost);

        long avg = (mx + mn) / 2;
        // 策略 3：先跨串平衡到 avg，再同串交换并翻转可能的 1 个余量
        ans = Math.min(
            ans, (avg - mn) * crossCost + avg * swapCost + (mx + mn - avg * 2) * flipCost);
        return ans;
    }
}
