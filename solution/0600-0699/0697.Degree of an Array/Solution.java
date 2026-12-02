// clang-format off
// ============================================================================
// 697. 数组的度 - 方法一：哈希表统计频次与首末下标
//
// 【算法思路】
// 数组的「度」定义为数组中出现频次最高的元素的出现次数 degree。若一个子数组与原数组拥有相同的度，它必须完整包含至少一个频次等于 degree 的元素（众数）的所有出现位置。
// 因此，对每个众数 v，包含它的最短连续子数组恰好从其首次出现下标 left[v] 到末次出现下标 right[v]，长度为 right[v] - left[v] + 1。
// 一次遍历数组用三个哈希表分别记录每个数的出现次数 cnt、首次下标 left 与末次下标 right，同时维护最大频次 degree；再筛选所有 cnt[v] == degree 的元素，取区间长度最小值即可。
//
// 【图示推演】
// 示例：nums = [1, 2, 2, 3, 1]
// 一次遍历后：
//   1: cnt=2, left=0, right=4 -> 区间 [0..4] 长度 5
//   2: cnt=2, left=1, right=2 -> 区间 [1..2] 长度 2
//   3: cnt=1, left=3, right=3
// 最大度 degree = 2，候选众数为 1 与 2 -> 取 min(5, 2) = 2（对应子数组 [2, 2]）
//
// 【复杂度分析】
// - 时间复杂度：O(n)，两次线性遍历，哈希表查询和更新均为均摊 O(1)。
// - 空间复杂度：O(n)，哈希表 cnt、left、right 最多存储 n 个不同元素。
// ============================================================================
// clang-format on

class Solution {
    public int findShortestSubArray(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        Map<Integer, Integer> left = new HashMap<>();
        Map<Integer, Integer> right = new HashMap<>();
        int degree = 0;
        for (int i = 0; i < nums.length; ++i) {
            int v = nums[i];
            // 统计出现次数并维护最大频次 degree
            cnt.put(v, cnt.getOrDefault(v, 0) + 1);
            degree = Math.max(degree, cnt.get(v));
            // 首次出现时记录最左下标，末次下标则持续更新
            if (!left.containsKey(v)) {
                left.put(v, i);
            }
            right.put(v, i);
        }
        int ans = 1000000;
        for (int v : nums) {
            // 只检查频次等于 degree 的众数，求其最小覆盖区间长度
            if (cnt.get(v) == degree) {
                int t = right.get(v) - left.get(v) + 1;
                if (ans > t) {
                    ans = t;
                }
            }
        }
        return ans;
    }
}