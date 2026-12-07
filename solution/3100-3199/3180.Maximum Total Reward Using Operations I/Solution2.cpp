// clang-format off
// ============================================================================
// 3180. 执行操作可获得的最大总奖励 I - 方法二：动态规划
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