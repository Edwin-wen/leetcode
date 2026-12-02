// clang-format off
// ============================================================================
// 1608. 特殊数组的特征值 - 方法二：排序 + 二分查找
// 【算法思路】
// 先将 nums 按升序排序，使得大于等于 x 的元素全部集中在数组右侧。
// 枚举候选特征值 x ∈ [1, n]，通过二分查找定位第一个 >= x 的元素下标 idx，则大于等于 x 的元素个数为 cnt = n - idx；若 cnt == x 则返回 x，否则返回 -1。
// 【图示推演】
// 以 nums = [0, 4, 3, 0, 4] 为例，排序后得 [0, 0, 3, 4, 4]（n = 5）：
// x = 1 -> lower_bound = 2 -> cnt = 5 - 2 = 3 != 1
// x = 2 -> lower_bound = 2 -> cnt = 5 - 2 = 3 != 2
// x = 3 -> lower_bound = 2 -> cnt = 5 - 2 = 3 == 3 -> 返回 3
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，枚举 x 与二分查找总计 O(n log n)。
// 空间复杂度：O(log n)，排序所需的递归栈空间。
// ============================================================================
// clang-format on

class Solution {
    public int specialArray(int[] nums) {
        // 先对数组升序排序
        Arrays.sort(nums);
        int n = nums.length;
        for (int x = 1; x <= n; ++x) {
            int left = 0, right = n;
            // 二分查找第一个大于等于 x 的元素下标
            while (left < right) {
                int mid = (left + right) >> 1;
                if (nums[mid] >= x) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            // 后缀长度 n - left 即为大于等于 x 的元素个数
            int cnt = n - left;
            if (cnt == x) {
                return x;
            }
        }
        return -1;
    }
}