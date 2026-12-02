// clang-format off
// ============================================================================
// 1508. 子数组和排序后的区间和 - 方法一：模拟
// 【算法思路】
// 数组长度 n <= 1000，非空连续子数组总数 n * (n + 1) / 2 <= 5 * 10^5，可直接模拟生成全部子数组和。
// 枚举左端点 i 并累加向右延伸的子数组和 s 存入数组 arr，对 arr 升序排序后，累加 0-based 区间 [left - 1, right - 1] 的元素并对 10^9 + 7 取模。
// 【图示推演】
// nums = [1, 2, 3, 4], left = 1, right = 5
// 生成全部子数组和: [1, 3, 6, 10, 2, 5, 9, 3, 7, 4]
// 排序后: [1, 2, 3, 3, 4, 5, 6, 7, 9, 10]
// 取第 1..5 项求和: 1 + 2 + 3 + 3 + 4 = 13
// 【复杂度分析】
// 时间复杂度：O(n^2 log n)，空间复杂度：O(n^2)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int rangeSum(int[] nums, int n, int left, int right) {
        int[] arr = new int[n * (n + 1) / 2];
        for (int i = 0, k = 0; i < n; ++i) {
            int s = 0;
            for (int j = i; j < n; ++j) {
                s += nums[j];
                // 双重循环生成全部 n*(n+1)/2 个连续子数组和
                arr[k++] = s;
            }
        }
        // 对子数组和数组升序排序
        Arrays.sort(arr);
        int ans = 0;
        final int mod = (int) 1e9 + 7;
        for (int i = left - 1; i < right; ++i) {
            // 累加区间 [left-1, right-1] 并取模防溢出
            ans = (ans + arr[i]) % mod;
        }
        return ans;
    }
}