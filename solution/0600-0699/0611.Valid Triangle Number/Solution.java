// clang-format off
// ============================================================================
// 611. 有效三角形的个数 - 方法一：排序 + 二分查找
//
// 【算法思路】
// 将数组升序排列后，若选定三条边满足 a <= b <= c，则 a + c > b 与 b + c > a 必然成立，只需检验 a + b > c。
// 双重循环枚举前两条边 nums[i] 与 nums[j]，在区间 [j + 1, n - 1] 内二分查找首个大于等于 nums[i] + nums[j] 的位置，其左侧下标 k 均满足条件，累加合法第三边个数。
//
// 【图示推演】
// nums = [2, 2, 3, 4] (已排序)
//   i=0(2), j=1(2): sum=4, 在 [2,3] 中找 <4 的边界 -> 下标 2(3), 个数 1: (2,2,3)
//   i=0(2), j=2(3): sum=5, 在 [3,3] 中找 <5 的边界 -> 下标 3(4), 个数 1: (2,3,4)
//   i=1(2), j=2(3): sum=5, 在 [3,3] 中找 <5 的边界 -> 下标 3(4), 个数 1: (2,3,4)
// 累计总数 = 3
//
// 【复杂度分析】
// 时间复杂度 O(n^2 log n)，空间复杂度 O(log n)（排序栈空间），其中 n 为数组长度。
//
// 【语言实现说明】
// Java 版本在固定 i、j 后手写左闭右开区间二分查找（查找第一个 >= nums[i]+nums[j] 的下标），与库函数 lower_bound 等价。
// ============================================================================
// clang-format on

class Solution {
    public int triangleNumber(int[] nums) {
        // 对数组升序排序，保证枚举顺序满足 a <= b <= c
        Arrays.sort(nums);
        int ans = 0;
        for (int i = 0, n = nums.length; i < n - 2; ++i) {
            for (int j = i + 1; j < n - 1; ++j) {
                int left = j + 1, right = n;
                // 手写二分查找右侧第一个不小于 nums[i] + nums[j] 的下标 left
                while (left < right) {
                    int mid = (left + right) >> 1;
                    if (nums[mid] >= nums[i] + nums[j]) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                // 区间 [j + 1, left - 1] 内的元素均可作为合法第三边
                ans += left - j - 1;
            }
        }
        return ans;
    }
}
