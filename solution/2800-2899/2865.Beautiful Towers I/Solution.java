// clang-format off
// ============================================================================
// 2865. 美丽塔 I - 方法一：枚举
//
// 【算法思路】
// 数据范围 n <= 10^3，直接枚举每一座塔 i 作为山脉的峰值（取最大允许高度 maxHeights[i]）。
// 从 i 向左扫描，维护当前允许高度上限 y = min(y, maxHeights[j]) 并累加；
// 再从 i 向右扫描，同样维护上限 y = min(y, maxHeights[j]) 并累加，取所有峰值方案的最大高度和。
//
// 【图示推演】
// 以 maxHeights = [5, 3, 4, 1, 1] 为例：
//   枚举峰顶 i=0 (高 5): 向右依次取 min(5,3)=3, min(3,4)=3, 1, 1 -> 和 = 5+3+3+1+1 = 13
//   枚举峰顶 i=2 (高 4): 向左取 3,3；向右取 1,1 -> 和 = 3+3+4+1+1 = 12
//   所有峰顶中最大高度和为 13
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，枚举 n 个峰顶，每次向两侧扫描 O(n)。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public long maximumSumOfHeights(List<Integer> maxHeights) {
        long ans = 0;
        int n = maxHeights.size();
        // 枚举第 i 座塔作为峰值
        for (int i = 0; i < n; ++i) {
            int y = maxHeights.get(i);
            long t = y;
            // 向左扩展并累加满足单调非增的高度
            for (int j = i - 1; j >= 0; --j) {
                y = Math.min(y, maxHeights.get(j));
                t += y;
            }
            y = maxHeights.get(i);
            // 向右扩展并累加满足单调非增的高度
            for (int j = i + 1; j < n; ++j) {
                y = Math.min(y, maxHeights.get(j));
                t += y;
            }
            ans = Math.max(ans, t);
        }
        return ans;
    }
}