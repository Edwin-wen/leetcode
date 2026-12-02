// clang-format off
// ============================================================================
// 2475. 数组中不等三元组的数目 - 方法二：排序 + 二分查找
// 【算法思路】
// 三元组只要求三个元素值两两不同，排序后不影响不同值的组合总数。
// 排序后枚举中间元素 nums[j]，通过两次二分查找分别定位：左侧严格小于 nums[j] 的最大下标 i（共 i+1 个），以及右侧严格大于 nums[j] 的最小下标 k（共 n-k 个）。
// 以 nums[j] 为中间值的不等三元组贡献为 (i + 1) * (n - k)，累加所有 j 即可。
// 【图示推演】
// 示例: nums = [4, 4, 2, 4, 3] -> 排序: [2, 3, 4, 4, 4], n = 5
// j=1 (nums[1]=3): 左侧 <3 有 [2] (1个), 右侧 >3 有 [4,4,4] (3个) -> 1 * 3 = 3
// j=2 (nums[2]=4): 左侧 <4 有 2个, 右侧 >4 有 0个 -> 0
// j=3 (nums[3]=4): 右侧 >4 有 0个 -> 0
// 总计返回 3。
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序与 n 次二分查找均耗时 O(n log n)。
// 空间复杂度：O(log n)，排序栈空间占用 O(log n)。
// ============================================================================
// clang-format on

class Solution {
    public int unequalTriplets(int[] nums) {
        Arrays.sort(nums);
        int ans = 0, n = nums.length;
        for (int j = 1; j < n - 1; ++j) {
            // 二分查找左侧小于 nums[j] 的最右位置 i
            int i = search(nums, nums[j], 0, j) - 1;
            // 二分查找右侧大于 nums[j] 的最左位置 k
            int k = search(nums, nums[j] + 1, j + 1, n);
            if (i >= 0 && k < n) {
                // 累加当前中间元素贡献的三元组数目
                ans += (i + 1) * (n - k);
            }
        }
        return ans;
    }

    private int search(int[] nums, int x, int left, int right) {
        while (left < right) {
            int mid = (left + right) >> 1;
            if (nums[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}