// clang-format off
// ============================================================================
// 3741. 三个相等元素之间的最小距离 II - 方法一：哈希表
//
// 【算法思路】
// 与第 3740 题相同，只是数组长度扩展到 n <= 10^5。对于有序三元组 i < j < k，
// 距离 |i-j| + |j-k| + |k-i| 恒等于 2 * (k - i)，故同一数值的最优三元组必为下标列表中相邻的三项。
// 用哈希表按值记录升序下标列表，线性扫描所有相邻三项 (ls[h], ls[h+1], ls[h+2]) 并取 2 * (k - i) 最小值即可。
//
// 【图示推演】
// 以 nums = [1, 2, 1, 1, 3] 为例：
// g[1] = [0, 2, 3] -> 窗口 (0, 2, 3): 距离 = 2 * (3 - 0) = 6
// g[2] = [1], g[3] = [4] -> 长度均不足 3，跳过。
// 最终返回 6。
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次建表与单次扫描所有下标列表。
// 空间复杂度：O(n)，哈希表共存储 n 个下标。
// ============================================================================
// clang-format on

class Solution {
    public int minimumDistance(int[] nums) {
        int n = nums.length;
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int i = 0; i < n; ++i) {
            // 按元素值记录其升序下标列表
            g.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        final int inf = 1 << 30;
        int ans = inf;
        for (var ls : g.values()) {
            int m = ls.size();
            // 遍历相邻三项下标窗口
            for (int h = 0; h < m - 2; ++h) {
                int i = ls.get(h);
                int k = ls.get(h + 2);
                // 按 2 * (k - i) 计算距离并维护最小值
                int t = (k - i) * 2;
                ans = Math.min(ans, t);
            }
        }
        return ans == inf ? -1 : ans;
    }
}
