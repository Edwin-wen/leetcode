// clang-format off
// ============================================================================
// 493. 翻转对 - 方法一：归并排序
//
// 【题目描述】
// 给定一个数组 nums ，如果 i < j 且 nums[i] > 2*nums[j] 我们就将 (i, j) 称作一个重要翻转对。
//
// 你需要返回给定数组中的重要翻转对的数量。
//
// 示例 1:
//
// 输入: [1,3,2,3,1]
// 输出: 2
//
// 示例 2:
//
// 输入: [2,4,3,5,1]
// 输出: 3
//
// 注意:
//
// - 给定数组的长度不会超过50000。
//
// - 输入数组中的所有数字都在32位整数的表示范围内。
//
// 【算法思路】
// 利用归并排序的分治结构：先递归统计左半区间 [l, mid] 与右半区间 [mid+1, r] 各自内部的翻转对数，此时左右两半均已升序。
// 在按原值归并前，用双指针统计跨半区间的翻转对：当 nums[i] > 2 * nums[j] 时，左半 [i..mid] 所有元素均满足条件，累加 mid - i + 1 并右移 j；最后再完成常规升序归并。
//
// 【图示推演】
// 左半 [3, 5]（i 从 0 扫），右半 [1, 2]（j 从 0 扫）：
// j=0 (nums[j]=1, 2*1=2)：i=0 时 3 > 2 -> 累加 mid-i+1 = 2 对，j 移至 1
// j=1 (nums[j]=2, 2*2=4)：3 <= 4 则 i 右移；i=1 时 5 > 4 -> 累加 1 对
// 跨半共 3 对，随后再将 [3, 5] 与 [1, 2] 归并为 [1, 2, 3, 5]
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    int reversePairs(vector<int>& nums) {
        int n = nums.size();
        int t[n];
        function<int(int, int)> mergeSort = [&](int l, int r) -> int {
            if (l >= r) {
                return 0;
            }
            int mid = (l + r) >> 1;
            int ans = mergeSort(l, mid) + mergeSort(mid + 1, r);
            int i = l, j = mid + 1, k = 0;
            while (i <= mid && j <= r) {
                // 使用 2LL 防止 2 * nums[j] 发生 32 位整数溢出
                if (nums[i] <= nums[j] * 2LL) {
                    ++i;
                } else {
                    // 左半有序，故 i..mid 均大于 2*nums[j]，一次性累加 mid - i + 1
                    ans += mid - i + 1;
                    ++j;
                }
            }
            i = l;
            j = mid + 1;
            while (i <= mid && j <= r) {
                // 计数完成后执行标准升序归并排序
                if (nums[i] <= nums[j]) {
                    t[k++] = nums[i++];
                } else {
                    t[k++] = nums[j++];
                }
            }
            while (i <= mid) {
                t[k++] = nums[i++];
            }
            while (j <= r) {
                t[k++] = nums[j++];
            }
            for (i = l; i <= r; ++i) {
                nums[i] = t[i - l];
            }
            return ans;
        };
        return mergeSort(0, n - 1);
    }
};