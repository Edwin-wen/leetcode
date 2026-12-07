// clang-format off
// ============================================================================
// 2762. 不间断子数组 - 方法一：有序列表 + 双指针
// 【算法思路】
// 1. 子数组满足不间断条件等价于其最大值与最小值之差不超过 2，且满足单调性（合法子数组的子数组仍合法）。
// 2. 使用双指针维护滑动窗口 [i, j]，并用有序集合（multiset / TreeMap / SortedList）动态维护窗口内元素的最值。
// 3. 右端点 j 加入新元素后，若 max - min > 2 则不断右移左指针 i 并删除 nums[i]；此时以 j 结尾的合法子数组共有 j - i + 1 个。
// 【图示推演】
// 例: nums = [5, 4, 2, 4]
// j=0 (5): 窗口[5], 差0<=2 -> ans += 1 (1)
// j=1 (4): 窗口[5,4], 差1<=2 -> ans += 2 (3)
// j=2 (2): 窗口[5,4,2] 差3>2 -> 移出 5 -> 窗口[4,2] 差2<=2 -> ans += 2 (5)
// j=3 (4): 窗口[4,2,4], 差2<=2 -> ans += 3 (8)
// 【复杂度分析】
// 时间复杂度：O(n log n)；空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public long continuousSubarrays(int[] nums) {
        long ans = 0;
        int i = 0, n = nums.length;
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        for (int j = 0; j < n; ++j) {
            // 将右端点元素加入 TreeMap 并更新频次
            tm.merge(nums[j], 1, Integer::sum);
            // 若窗口最大值与最小值之差超过 2，则收缩左边界
            while (tm.lastEntry().getKey() - tm.firstEntry().getKey() > 2) {
                tm.merge(nums[i], -1, Integer::sum);
                if (tm.get(nums[i]) == 0) {
                    tm.remove(nums[i]);
                }
                ++i;
            }
            // 累加所有以 j 为右端点的合法子数组个数
            ans += j - i + 1;
        }
        return ans;
    }
}