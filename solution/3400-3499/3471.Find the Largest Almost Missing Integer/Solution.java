// clang-format off
// ============================================================================
// 3471. 找出最大的几近缺失整数 - 方法一：分情况讨论
// 【算法思路】
// 1. 若 k == 1，每个元素单独构成窗口，答案为全局恰好出现一次的最大元素；若 k == n，只有一个窗口，答案为数组最大值。
// 2. 若 1 < k < n，所有中间下标都会被至少两个长为 k 的子数组覆盖，只有两端 nums[0] 与 nums[n-1] 可能恰好出现在一个窗口中，检查它们是否在别处重复即可。
// 【图示推演】
// 以 nums = [3, 9, 2, 1, 7], k = 3 为例（1 < k < n）：
//   窗口覆盖：[3,9,2], [9,2,1], [2,1,7]
//   中间元素 9, 2, 1 均被覆盖 >= 2 次，直接排除
//   端点检查：nums[0]=3 无重复 -> 候选 3；nums[4]=7 无重复 -> 候选 7
//   结果：max(3, 7) = 7
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度；空间复杂度：O(n)（k == 1 时使用哈希表）。
// ============================================================================
// clang-format on

class Solution {
    private int[] nums;

    public int largestInteger(int[] nums, int k) {
        this.nums = nums;
        // k == 1 时统计频次，取仅出现一次的最大元素
        if (k == 1) {
            Map<Integer, Integer> cnt = new HashMap<>();
            for (int x : nums) {
                cnt.merge(x, 1, Integer::sum);
            }
            int ans = -1;
            for (var e : cnt.entrySet()) {
                if (e.getValue() == 1) {
                    ans = Math.max(ans, e.getKey());
                }
            }
            return ans;
        }
        // k == n 时整个数组唯一成窗，直接返回最大值
        if (k == nums.length) {
            return Arrays.stream(nums).max().getAsInt();
        }
        // 1 < k < n 时仅首尾元素可能合法，取较大者
        return Math.max(f(0), f(nums.length - 1));
    }

    // 检查下标 k 处的端点元素是否在数组其他位置重复出现
    private int f(int k) {
        for (int i = 0; i < nums.length; ++i) {
            if (i != k && nums[i] == nums[k]) {
                return -1;
            }
        }
        return nums[k];
    }
}
