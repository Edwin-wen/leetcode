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
    public int[] minDistinctFreqPair(int[] nums) {
        final int inf = Integer.MAX_VALUE;
        // 统计每个值的出现频次
        Map<Integer, Integer> cnt = new HashMap<>();
        int x = inf;
        for (int v : nums) {
            cnt.merge(v, 1, Integer::sum);
            // 同步记录数组最小值 x
            x = Math.min(x, v);
        }
        int minY = inf;
        for (int y : cnt.keySet()) {
            // 在频次与 x 不同的键中取最小值 y
            if (y < minY && cnt.get(x) != cnt.get(y)) {
                minY = y;
            }
        }
        // 若无合法 y 则返回 [-1, -1]
        return minY == inf ? new int[] {-1, -1} : new int[] {x, minY};
    }
}
