// clang-format off
// ============================================================================
// 1300. 转变数组后最接近目标值的数组和 - 方法一：排序 + 前缀和 + 二分查找 + 枚举
// 【题目描述】
// 给你一个整数数组 arr 和一个目标值 target ，请你返回一个整数 value ，使得将数组中所有大于 value 的值变成 value 后，数组的和最接近 target （最接近表示两者之差的绝对值最小）。
//
// 如果有多种使得和最接近 target 的方案，请你返回这些整数中的最小值。
//
// 请注意，答案不一定是 arr 中的数字。
//
// 示例 1：
//
// 输入：arr = [4,9,3], target = 10
// 输出：3
// 解释：当选择 value 为 3 时，数组会变成 [3, 3, 3]，和为 9 ，这是最接近 target 的方案。
//
// 示例 2：
//
// 输入：arr = [2,3,5], target = 10
// 输出：5
//
// 示例 3：
//
// 输入：arr = [60864,25176,27249,21296,20204], target = 56803
// 输出：11361
//
// 提示：
//
// - 1 <= arr.length <= 10^4
//
// - 1 <= arr[i], target <= 10^5
//
// 【算法思路】
// 将数组 arr 排序并预处理前缀和数组 s，对于任意阈值 value，数组中不超过 value 的元素保持不变，大于 value 的元素全部变为 value。
// 从小到大枚举 value ∈ [0, max(arr)]，用二分查找定位首个大于 value 的下标 i，即可 O(1) 算出转变后数组和 s[i] + (n - i) * value，严格更接近 target 时更新答案以保证同差值时取最小 value。
// 【图示推演】
// 示例: arr = [4, 9, 3], target = 10
// 排序后 arr = [3, 4, 9], 前缀和 s = [0, 3, 7, 16]
// value=3: i=1 (首个>3的下标) -> sum=s[1]+2*3=9,  diff=|9-10|=1 -> ans=3
// value=4: i=2 (首个>4的下标) -> sum=s[2]+1*4=11, diff=|11-10|=1 (不严格小于1，保持 ans=3)
// value=5: i=2 -> sum=7+5=12, diff=2 -> 最终返回 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n log n + M log n)，其中 M = max(arr)，排序耗时 O(n log n)，枚举 value 并二分耗时 O(M log n)。
// 空间复杂度：O(n)，用于存储前缀和数组。
// ============================================================================
// clang-format on

class Solution {
    public int findBestValue(int[] arr, int target) {
        // 排序并构建前缀和数组 s
        Arrays.sort(arr);
        int n = arr.length;
        int[] s = new int[n + 1];
        int mx = 0;
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + arr[i];
            mx = Math.max(mx, arr[i]);
        }
        int ans = 0, diff = 1 << 30;
        for (int value = 0; value <= mx; ++value) {
            // 二分查找首个严格大于 value 的下标 i
            int i = search(arr, value);
            int d = Math.abs(s[i] + (n - i) * value - target);
            // 严格更接近 target 时更新答案与最小差值
            if (diff > d) {
                diff = d;
                ans = value;
            }
        }
        return ans;
    }

    // 手写 upper_bound 二分查找首个大于 x 的位置
    private int search(int[] arr, int x) {
        int left = 0, right = arr.length;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (arr[mid] > x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}