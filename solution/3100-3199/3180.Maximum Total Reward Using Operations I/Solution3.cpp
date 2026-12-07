// clang-format off
// ============================================================================
// 3180. 执行操作可获得的最大总奖励 I - 方法三：动态规划 + 位运算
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
// - 1 <= rewardValues.length <= 2000
//
// - 1 <= rewardValues[i] <= 2000
//
// 【算法思路】
// 将方法二中的布尔数组 f 压缩为一个二进制位图（大整数或 bitset），其中第 i 位为 1 表示总奖励 i 可达，初始 f = 1（仅第 0 位为 1）。
// 排序去重后遍历每个奖励值 v：转移 f[j] |= f[j - v] (0 <= j - v < v) 等价于取出 f 的低 v 位、左移 v 位后再与 f 按位或，即 f |= (f & ((1 << v) - 1)) << v。
// 最终答案即为位图 f 中最高位 1 所在的位置。
//
// 【图示推演】
// 以 rewardValues = [1, 1, 3, 3] 为例，去重排序得 [1, 3]：
//   初始: f = 0b00001 (可达 {0})
//   v=1 : 低 1 位为 0b1，左移 1 位得 0b10 -> f = 0b00011 (可达 {0, 1})
//   v=3 : 低 3 位为 0b011，左移 3 位得 0b11000 -> f = 0b11011 (可达 {0, 1, 3, 4})
//   最高位下标为 4，返回 4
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
        // 使用 bitset 压缩 DP 状态，第 0 位置 1 表示总奖励 0 可达
        bitset<100000> f{1};
        for (int v : rewardValues) {
            int shift = f.size() - v;
            // 先左移清掉高位保留低 v 位，再右移并左移 v 位实现状态转移
            f |= f << shift >> (shift - v);
        }
        for (int i = rewardValues.back() * 2 - 1;; i--) {
            // 从高到低寻找 bitset 中最高位 1
            if (f.test(i)) {
                return i;
            }
        }
    }
};