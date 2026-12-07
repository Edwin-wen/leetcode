// clang-format off
// ============================================================================
// 3181. 执行操作可获得的最大总奖励 II - 方法一：动态规划 + 位运算
//
// 【题目描述】
// 给你一个整数数组 rewardValues，长度为 n，代表奖励的值。
//
// 最初，你的总奖励 x 为 0，所有下标都是 未标记 的。你可以执行以下操作 任意次 ：
//
// - 从区间 [0, n - 1] 中选择一个 未标记 的下标 i。
//
// - 如果 rewardValues[i] 大于 你当前的总奖励 x，则将 rewardValues[i] 加到 x 上（即 x = x + rewardValues[i]），并 标记 下标 i。
//
// 以整数形式返回执行最优操作能够获得的 最大 总奖励。
//
// 示例 1：
//
// 输入：rewardValues = [1,1,3,3]
//
// 输出：4
//
// 解释：
//
// 依次标记下标 0 和 2，总奖励为 4，这是可获得的最大值。
//
// 示例 2：
//
// 输入：rewardValues = [1,6,4,3,2]
//
// 输出：11
//
// 解释：
//
// 依次标记下标 0、2 和 1。总奖励为 11，这是可获得的最大值。
//
// 提示：
//
// - 1 <= rewardValues.length <= 5 * 10^4
//
// - 1 <= rewardValues[i] <= 5 * 10^4
//
// 【算法思路】
// 与 3180 题规则一致但数据规模更大，使用二进制位图（bitset 或大整数）压缩布尔 DP 数组 f，第 i 位为 1 表示总奖励 i 可达。
// 先对 rewardValues 排序去重，初始 f = 1；遍历每个奖励值 v 时，仅总奖励小于 v 的状态可加上 v，对应位运算 f |= (f & ((1 << v) - 1)) << v。
// 遍历结束后，f 中最高位 1 的下标即为可获得的最大总奖励。
//
// 【图示推演】
// 以 rewardValues = [1, 6, 4, 3, 2] 为例，排序得 [1, 2, 3, 4, 6]：
//   初始: f = {0}
//   v=1 : 低 1 位 {0} 左移 1 -> f = {0, 1}
//   v=2 : 低 2 位 {0,1} 左移 2 -> f = {0, 1, 2, 3}
//   v=3 : 低 3 位 {0,1,2} 左移 3 -> f = {0, 1, 2, 3, 4, 5}
//   v=4 : 低 4 位 {0..3} 左移 4 -> f = {0..7}
//   v=6 : 低 6 位 {0..5} 左移 6 -> 最高可达 5 + 6 = 11
//
// 【复杂度分析】
// 时间复杂度：O(n * M / w)，空间复杂度：O(n + M / w)，其中 M = 2 * max(rewardValues)，w 为机器字长。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxTotalReward(vector<int>& rewardValues) {
        sort(rewardValues.begin(), rewardValues.end());
        rewardValues.erase(unique(rewardValues.begin(), rewardValues.end()), rewardValues.end());
        // 使用 bitset 维护所有可达总奖励，初始仅 0 可达
        bitset<100000> f{1};
        for (int v : rewardValues) {
            int shift = f.size() - v;
            // 左移清零高位保留低 v 位，再移至 [v, 2v-1] 区间并或回 f
            f |= f << shift >> (shift - v);
        }
        for (int i = rewardValues.back() * 2 - 1;; i--) {
            // 从大到小扫描最高位 1 作为答案
            if (f.test(i)) {
                return i;
            }
        }
    }
};