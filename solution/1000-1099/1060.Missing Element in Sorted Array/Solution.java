// clang-format off
// ============================================================================
// 1060. 有序数组中的缺失元素 - 方法一：二分查找
//
// 【算法思路】
// 数组严格递增且元素互不相同，从 nums[0] 到 nums[i] 之间理论上应有 nums[i] - nums[0] + 1 个整数，实际已有 i + 1 个，因此下标 i 之前缺失的整数个数为 missing(i) = nums[i] - nums[0] - i。
// 函数 missing(i) 随下标 i 单调非降。若 k 大于数组末尾的总缺失数 missing(n - 1)，第 k 个缺失数落在 nums[n - 1] 右侧，直接计算 nums[n - 1] + k - missing(n - 1)。
// 否则在 [0, n - 1] 内二分查找首个满足 missing(i) >= k 的下标 l，第 k 个缺失数必处于 nums[l - 1] 与 nums[l] 之间，结果为 nums[l - 1] + k - missing(l - 1)。
//
// 【图示推演】
// nums = [4, 7, 9, 10], k = 3
// 各下标缺失数 missing(i) = nums[i] - 4 - i：
//   i=0: 4-4-0=0 | i=1: 7-4-1=2 | i=2: 9-4-2=3 | i=3: 10-4-3=3
// k=3 <= missing(3)=3, 二分找首个 missing(l) >= 3 得 l = 2
// 答案 = nums[1] + k - missing(1) = 7 + 3 - 2 = 8
//
// 【复杂度分析】
// 时间复杂度：O(log n)，二分查找定位区间；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int missingElement(int[] nums, int k) {
        int n = nums.length;
        // 若总缺失数不足 k，直接从末尾元素向后推算结果
        if (k > missing(nums, n - 1)) {
            return nums[n - 1] + k - missing(nums, n - 1);
        }
        int l = 0, r = n - 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            // 二分查找第一个满足 missing(mid) >= k 的下标
            if (missing(nums, mid) >= k) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        // 用前一个元素 nums[l - 1] 加上剩余需要跳过的缺失步数
        return nums[l - 1] + k - missing(nums, l - 1);
    }

    private int missing(int[] nums, int i) {
        return nums[i] - nums[0] - i;
    }
}