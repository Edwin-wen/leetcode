// clang-format off
// ============================================================================
// 1343. 大小为 K 且平均值大于等于阈值的子数组数目 - 方法一：滑动窗口
// 【算法思路】
// 长度为 k 的子数组平均值 >= threshold 等价于其元素之和 s >= k * threshold，先将 threshold 乘以 k 避免浮点除法。
// 先计算首个窗口 [0..k-1] 的和 s，随后向右滑动窗口，每次加上新进入的 arr[i] 并减去移出的 arr[i-k]，统计满足 s >= threshold 的窗口个数。
// 【图示推演】
// 示例: arr = [2, 2, 2, 2, 5, 5, 5, 8], k = 3, threshold = 4 -> 目标和 >= 12
// [2,2,2]: s=6  <12 -> ans=0
// [2,2,5]: s=9  <12 -> ans=0
// [2,5,5]: s=12 >=12 -> ans=1
// [5,5,5]: s=15 >=12 -> ans=2
// [5,5,8]: s=18 >=12 -> ans=3 -> 返回 3
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素进入和离开窗口各一次。
// 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================
// clang-format on

class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        // 将平均值条件等价转换为窗口和 >= k * threshold
        threshold *= k;
        int s = 0;
        for (int i = 0; i < k; ++i) {
            s += arr[i];
        }
        int ans = s >= threshold ? 1 : 0;
        for (int i = k; i < arr.length; ++i) {
            // 滑动窗口更新当前和并统计满足条件的子数组
            s += arr[i] - arr[i - k];
            ans += s >= threshold ? 1 : 0;
        }
        return ans;
    }
}