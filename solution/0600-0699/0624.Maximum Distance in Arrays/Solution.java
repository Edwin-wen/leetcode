// clang-format off
// ============================================================================
// 624. 数组列表中的最大距离 - 方法一：维护最大值和最小值
//
// 【算法思路】
// 由于每个数组已按升序排列，最大绝对差一定出现在某两个不同数组的端点（最小值与最大值）之间。
// 用 mi 与 mx 记录已遍历过的所有数组中的全局最小值与最大值；遍历后续每个数组 arr 时，先用 |arr[0] - mx| 和 |arr.back() - mi| 更新答案（确保两端来自不同数组），再用当前数组的首尾元素更新 mi 和 mx。
//
// 【图示推演】
// arrays = [[1, 2, 3], [4, 5], [1, 2, 3]]
//   初始 (第0个数组): mi = 1, mx = 3, ans = 0
//   第1个数组 [4, 5]: a=|4-3|=1, b=|5-1|=4 => ans=4; 更新 mi=1, mx=5
//   第2个数组 [1, 2, 3]: a=|1-5|=4, b=|3-1|=2 => ans=4; 更新 mi=1, mx=5
// 返回 ans = 4
//
// 【复杂度分析】
// 时间复杂度 O(m)，空间复杂度 O(1)，其中 m 为数组列表中的数组个数。
// ============================================================================
// clang-format on

class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        int ans = 0;
        // 记录首个数组的最小元素与最大元素
        int mi = arrays.get(0).get(0);
        int mx = arrays.get(0).get(arrays.get(0).size() - 1);
        for (int i = 1; i < arrays.size(); ++i) {
            var arr = arrays.get(i);
            // 先用当前数组端点与之前数组的极值比较更新最大距离
            int a = Math.abs(arr.get(0) - mx);
            int b = Math.abs(arr.get(arr.size() - 1) - mi);
            ans = Math.max(ans, Math.max(a, b));
            // 将当前数组的首尾极值并入全局 mi 与 mx
            mi = Math.min(mi, arr.get(0));
            mx = Math.max(mx, arr.get(arr.size() - 1));
        }
        return ans;
    }
}