// clang-format off
// ============================================================================
// 3852. 不同频率的最小数对 - 方法一：哈希表
// 【算法思路】
// 要求 x < y、频次不同且优先最小化 x、其次最小化 y。由于 x 要尽可能小，若存在合法数对，x 必为数组中的最小值。
// 用哈希表 cnt 统计每个数的频次并记录最小值 x，再遍历所有键找出频次与 cnt[x] 不同的最小值 y；若不存在则返回 [-1, -1]。
// 【图示推演】
// 以 nums = [1, 1, 2, 2, 3, 4] 为例：
//   频次统计 cnt = {1:2, 2:2, 3:1, 4:1}，最小值 x = 1 (cnt[1] = 2)
//   遍历键：y=2 (cnt=2, 相同跳过)；y=3 (cnt=1 != 2, minY=3)；y=4 (4 > minY)
//   返回 [1, 3]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> minDistinctFreqPair(vector<int>& nums) {
        const int inf = INT_MAX;
        // 哈希表统计每个数值的出现频率
        unordered_map<int, int> cnt;
        int x = inf;

        for (int v : nums) {
            cnt[v]++;
            // 同步维护数组中的最小值 x
            x = min(x, v);
        }

        int minY = inf;
        for (auto& [y, _] : cnt) {
            // 寻找频次与 x 不同的最小值 y
            if (y < minY && cnt[x] != cnt[y]) {
                minY = y;
            }
        }

        // 不存在频率不同的数则返回 {-1, -1}
        if (minY == inf) {
            return {-1, -1};
        }
        return {x, minY};
    }
};
