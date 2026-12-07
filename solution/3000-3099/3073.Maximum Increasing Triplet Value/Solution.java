// clang-format off
// ============================================================================
// 3073. 最大递增三元组 - 方法一：后缀最大值 + 有序集合
//
// 【算法思路】
// 1. 要最大化 nums[i] - nums[j] + nums[k]（i < j < k 且 nums[i] < nums[j] < nums[k]），可枚举中间下标 j。
// 2. 对固定的 j，最优的 nums[k] 必为 j 右侧的最大值 right[j+1]（前提是 right[j+1] > nums[j]）；最优的 nums[i] 必为 j 左侧严格小于 nums[j] 的最大元素。
// 3. 预处理后缀最大值数组 right，再从左到右枚举 j，用有序集合维护左侧元素并在 O(log n) 时间内查询严格小于 nums[j] 的最大值，更新答案。
//
// 【图示推演】
// 以 nums = [1, 5, 3, 6] 为例：
// 后缀最大值 right = [6, 6, 6, 6]，初始有序集合 ts = {1}
// j = 1 (nums[1]=5)：right[2]=6 > 5，ts 中 <5 的最大值为 1 -> 1 - 5 + 6 = 2，ts 加入 5
// j = 2 (nums[2]=3)：right[3]=6 > 3，ts 中 <3 的最大值为 1 -> 1 - 3 + 6 = 4，ts 加入 3
// 最终最大值为 4。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，其中 n 为数组 nums 的长度，有序集合单次插入与前驱查询均为 O(log n)。
// 空间复杂度：O(n)，用于存储后缀最大值数组和有序集合。
// ============================================================================
// clang-format on

class Solution {
    public int maximumTripletValue(int[] nums) {
        int n = nums.length;
        int[] right = new int[n];
        right[n - 1] = nums[n - 1];
        // 从右向左预处理后缀最大值数组 right
        for (int i = n - 2; i >= 0; --i) {
            right[i] = Math.max(nums[i], right[i + 1]);
        }
        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(nums[0]);
        int ans = 0;
        for (int j = 1; j < n - 1; ++j) {
            // 右侧最大值需严格大于 nums[j] 才合法
            if (right[j + 1] > nums[j]) {
                // 利用 TreeSet.lower 查询左侧严格小于 nums[j] 的最大值
                Integer it = ts.lower(nums[j]);
                if (it != null) {
                    ans = Math.max(ans, it - nums[j] + right[j + 1]);
                }
            }
            ts.add(nums[j]);
        }
        return ans;
    }
}