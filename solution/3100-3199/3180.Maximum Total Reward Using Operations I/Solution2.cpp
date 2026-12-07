// clang-format off
// ============================================================================
// 3180. 执行操作可获得的最大总奖励 I - 方法二：动态规划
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
// 总奖励最大不超过 2 * max(rewardValues) - 1，且相同奖励值至多选择一次，因此先对数组排序并去重。
// 定义布尔数组 f[j] 表示总奖励 j 是否可达，初始 f[0] = true。
// 从小到大枚举每个奖励值 v，若 j - v 满足 0 <= j - v < v，则可由状态 j - v 选入 v 转移到 j，即 f[j] |= f[j - v]。最后从大到小找首个为 true 的下标。
//
// 【图示推演】
// 以 rewardValues = [1, 1, 3, 3] 为例，排序去重后为 [1, 3]，m = 6：
//   初始: f = [T, F, F, F, F, F]
//   v=1 : j-1 in [0,1) -> f[1] |= f[0] -> 可达 {0, 1}
//   v=3 : j-3 in [0,3) -> f[3]|=f[0], f[4]|=f[1] -> 可达 {0, 1, 3, 4}
//   最大可达下标为 4
//
// 【复杂度分析】
// 时间复杂度：O(n * M)，空间复杂度：O(M)，其中 M = 2 * max(rewardValues)。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxTotalReward(vector<int>& rewardValues) {
        sort(rewardValues.begin(), rewardValues.end());
        // 排序并去重，因为相同奖励值至多选取一次
        rewardValues.erase(unique(rewardValues.begin(), rewardValues.end()), rewardValues.end());
        int n = rewardValues.size();
        int m = rewardValues.back() << 1;
        bool f[m];
        memset(f, false, sizeof(f));
        f[0] = true;
        for (int v : rewardValues) {
            for (int j = 1; j < m; ++j) {
                // 仅当先前总奖励 j - v 严格小于 v 时才能选入 v
                if (0 <= j - v && j - v < v) {
                    f[j] = f[j] || f[j - v];
                }
            }
        }
        int ans = m - 1;
        // 从最大可能总奖励向下寻找首个可达状态
        while (!f[ans]) {
            --ans;
        }
        return ans;
    }
};