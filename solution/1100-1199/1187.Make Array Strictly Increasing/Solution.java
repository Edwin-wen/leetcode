// clang-format off
// ============================================================================
// 1187. 使数组严格递增 - 方法一：动态规划 + 二分查找
// 【题目描述】
// 给你两个整数数组 arr1 和 arr2，返回使 arr1 严格递增所需要的最小「操作」数（可能为 0）。
//
// 每一步「操作」中，你可以分别从 arr1 和 arr2 中各选出一个索引，分别为 i 和 j，0 <= i < arr1.length 和 0 <= j < arr2.length，然后进行赋值运算 arr1[i] = arr2[j]。
//
// 如果无法让 arr1 严格递增，请返回 -1。
//
// 示例 1：
//
// 输入：arr1 = [1,5,3,6,7], arr2 = [1,3,2,4]
// 输出：1
// 解释：用 2 来替换 5，之后 arr1 = [1, 2, 3, 6, 7]。
//
// 示例 2：
//
// 输入：arr1 = [1,5,3,6,7], arr2 = [4,3,1]
// 输出：2
// 解释：用 3 来替换 5，然后用 4 来替换 3，得到 arr1 = [1, 3, 4, 6, 7]。
//
// 示例 3：
//
// 输入：arr1 = [1,5,3,6,7], arr2 = [1,6,3,3]
// 输出：-1
// 解释：无法使 arr1 严格递增。
//
// 提示：
//
// - 1 <= arr1.length, arr2.length <= 2000
//
// - 0 <= arr1[i], arr2[i] <= 10^9
//
// 【算法思路】
// 先对 arr2 排序去重，并在 arr1 首尾分别添加哨兵 -∞ 和 +∞。定义 f[i] 表示使前 i+1 个元素严格递增且 arr1[i] 不被替换的最小操作数，初始 f[0] = 0。
// 转移时：若 arr1[i-1] < arr1[i] 可直接从 f[i-1] 转移；否则二分找 arr2 中第一个 ≥ arr1[i] 的下标 j，枚举将 i 前面连续 k 个元素替换为 arr2[j-k..j-1]，若 arr1[i-k-1] < arr2[j-k] 则 f[i] = min(f[i], f[i-k-1] + k)。
// 【图示推演】
// 以 arr1 = [1, 5, 3, 6, 7], arr2 = [1, 2, 3, 4]（排序去重后）为例：
//   加哨兵 arr = [-∞, 1, 5, 3, 6, 7, +∞]
//   i=3(值 3): arr[2]=5>=3，二分 j=2(arr2[2]=3)，枚举 k=1: arr[1]=1 < arr2[1]=2
//   -> 将 5 替换为 2，f[3] = f[1] + 1 = 1，最终 f[6] = 1。
// 【复杂度分析】
// 时间复杂度：O(n * (log m + min(n, m)))；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public int makeArrayIncreasing(int[] arr1, int[] arr2) {
        Arrays.sort(arr2);
        int m = 0;
        for (int x : arr2) {
            // 对排序后的 arr2 原地去重，保留前 m 个元素
            if (m == 0 || x != arr2[m - 1]) {
                arr2[m++] = x;
            }
        }
        final int inf = 1 << 30;
        int[] arr = new int[arr1.length + 2];
        arr[0] = -inf;
        arr[arr.length - 1] = inf;
        System.arraycopy(arr1, 0, arr, 1, arr1.length);
        int[] f = new int[arr.length];
        Arrays.fill(f, inf);
        f[0] = 0;
        for (int i = 1; i < arr.length; ++i) {
            if (arr[i - 1] < arr[i]) {
                f[i] = f[i - 1];
            }
            // 二分定位 arr2 中第一个 >= arr[i] 的下标 j
            int j = search(arr2, arr[i], m);
            for (int k = 1; k <= Math.min(i - 1, j); ++k) {
                if (arr[i - k - 1] < arr2[j - k]) {
                    // 枚举连续替换 k 个元素为 arr2[j-k..j-1] 进行状态转移
                    f[i] = Math.min(f[i], f[i - k - 1] + k);
                }
            }
        }
        return f[arr.length - 1] >= inf ? -1 : f[arr.length - 1];
    }

    private int search(int[] nums, int x, int n) {
        int l = 0, r = n;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] >= x) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}