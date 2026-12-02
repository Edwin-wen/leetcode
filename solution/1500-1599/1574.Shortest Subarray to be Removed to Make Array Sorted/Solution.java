// clang-format off
// ============================================================================
// 1574. 删除最短的子数组使剩余数组有序 - 方法一：双指针 + 二分查找
//
// 【算法思路】
// 1. 删除一段连续子数组后，剩余部分由一段非递减前缀与一段非递减后缀拼接而成。先分别找到最长非递减前缀 [0..i] 与最长非递减后缀 [j..n-1]。
// 2. 若 i >= j，数组本身已有序，返回 0；否则只保留前缀或只保留后缀对应删除长度 min(n - i - 1, j)。
// 3. 枚举前缀右端点 l ∈ [0..i]，在有序后缀 [j..n-1] 中二分查找首个 >= arr[l] 的位置 r，删除区间 (l, r) 长度为 r - l - 1，取最小值。
//
// 【图示推演】
// arr = [1, 2, 3, 10, 4, 2, 3, 5], n = 8
// 最长前缀 [0..3]=[1,2,3,10] (i=3), 最长后缀 [5..7]=[2,3,5] (j=5)
// 初始 ans = min(8-3-1, 5) = 4
// l=0(1)->r=5(2): 删4 | l=1(2)->r=5(2): 删3 | l=2(3)->r=6(3): 删3 | l=3(10)->r=8: 删4
// 最短删除长度 ans = 3
//
// 【复杂度分析】
// - 时间复杂度：O(n log n)，其中 n 为数组长度，枚举前缀并在后缀中二分查找。
// - 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
    public int findLengthOfShortestSubarray(int[] arr) {
        int n = arr.length;
        int i = 0, j = n - 1;
        // 向右扩展找到最长非递减前缀 [0..i]
        while (i + 1 < n && arr[i] <= arr[i + 1]) {
            ++i;
        }
        // 向左扩展找到最长非递减后缀 [j..n-1]
        while (j - 1 >= 0 && arr[j - 1] <= arr[j]) {
            --j;
        }
        if (i >= j) {
            return 0;
        }
        int ans = Math.min(n - i - 1, j);
        for (int l = 0; l <= i; ++l) {
            // 在有序后缀 [j..n-1] 中二分查找首个 >= arr[l] 的位置 r
            int r = search(arr, arr[l], j);
            ans = Math.min(ans, r - l - 1);
        }
        return ans;
    }

    private int search(int[] arr, int x, int left) {
        int right = arr.length;
        while (left < right) {
            int mid = (left + right) >> 1;
            if (arr[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}