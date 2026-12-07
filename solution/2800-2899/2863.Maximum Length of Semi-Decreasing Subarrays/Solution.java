// clang-format off
// ============================================================================
// 2863. 最长半递减子数组的长度 - 方法一：哈希表 + 排序
//
// 【算法思路】
// 半递减子数组 [l, r] 要求 nums[l] > nums[r]，目标是最大化 r - l + 1。
// 先用哈希表 d 按元素值分组收集所有出现下标（按升序自然有序），再将所有不同值按从大到小排序。
// 从大到小遍历每个值 x 时，维护此前所有严格大于 x 的元素中出现过的最小左下标 k：
// 当前值 x 的最右下标 idx.back() 与 k 构成的区间长度为 idx.back() - k + 1，更新答案后用 idx[0] 更新最小左下标 k。
//
// 【图示推演】
// 以 nums = [7, 6, 5, 4, 3, 2, 1, 6, 10, 11] 为例：
//   按值降序：11:[9], 10:[8], 7:[0], 6:[1,7], ...
//   x=11: k=inf -> k=9；x=10: k=9 -> k=8；x=7: k=8 -> k=0
//   x=6: 最右下标 7，ans = max(0, 7 - 0 + 1) = 8，k = min(0, 1) = 0 => 返回 8
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序不同元素值耗时 O(n log n)。
// 空间复杂度：O(n)，哈希表存储所有下标。
// ============================================================================
// clang-format on

class Solution {
    public int maxSubarrayLength(int[] nums) {
        // 使用降序 TreeMap 按值从大到小存储下标列表
        TreeMap<Integer, List<Integer>> d = new TreeMap<>(Comparator.reverseOrder());
        for (int i = 0; i < nums.length; ++i) {
            d.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        int ans = 0, k = 1 << 30;
        for (List<Integer> idx : d.values()) {
            // 用当前值最右下标与历史最小左下标 k 更新答案
            ans = Math.max(ans, idx.get(idx.size() - 1) - k + 1);
            k = Math.min(k, idx.get(0));
        }
        return ans;
    }
}