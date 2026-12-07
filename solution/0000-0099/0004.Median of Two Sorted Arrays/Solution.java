// clang-format off
// ============================================================================
// 4. 寻找两个正序数组的中位数 - 方法一：分治
//
// 【题目描述】
// 给定两个大小分别为 m 和 n 的正序（从小到大）数组 nums1 和 nums2。请你找出并返回这两个正序数组的 中位数 。
//
// 算法的时间复杂度应该为 O(log (m+n)) 。
//
// 示例 1：
//
// 输入：nums1 = [1,3], nums2 = [2]
// 输出：2.00000
// 解释：合并数组 = [1,2,3] ，中位数 2
//
// 示例 2：
//
// 输入：nums1 = [1,2], nums2 = [3,4]
// 输出：2.50000
// 解释：合并数组 = [1,2,3,4] ，中位数 (2 + 3) / 2 = 2.5
//
// 提示：
//
// - nums1.length == m
//
// - nums2.length == n
//
// - 0 <= m <= 1000
//
// - 0 <= n <= 1000
//
// - 1 <= m + n <= 2000
//
// - -10^6 <= nums1[i], nums2[i] <= 10^6
//
// 【算法思路】
// 将求两个有序数组的中位数转化为求两数组合并后的第 k 小元素（1-based）：总长度为 m + n 时，中位数即为第 floor((m+n+1)/2) 小与第 floor((m+n+2)/2) 小元素的平均值，奇偶长度可统一处理。
// 定义递归函数 f(i, j, k) 在 nums1[i..] 与 nums2[j..] 中找第 k 小元素。每次取步长 p = floor(k/2)，比较 nums1[i+p-1] 与 nums2[j+p-1]（若某侧长度不足则视作正无穷大）。
// 较小一侧的前 p 个元素最多只有 (p-1)+(p-1) < k-1 个比它更小的数，绝不可能是第 k 小，因此可安全舍弃该侧前 p 个元素并递归求解 k - p 小，直至某一侧耗尽或 k == 1。
//
// 【图示推演】
// 示例：nums1 = [1, 3], nums2 = [2], m=2, n=1 -> 找第 (3+1)/2 = 2 小与第 (3+2)/2 = 2 小
// f(0, 0, 2): p=1, x = nums1[0]=1, y = nums2[0]=2
// x < y -> 排除 nums1[0]=1 -> 递归 f(1, 0, 1)
// f(1, 0, 1): k==1 -> min(nums1[1]=3, nums2[0]=2) = 2 -> 中位数 = 2.0
//
// 【复杂度分析】
// - 时间复杂度：O(log(m + n))，每次递归都将 k 折半排除，递归深度为 O(log(m + n))。
// - 空间复杂度：O(log(m + n))，由递归调用栈深度决定。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int n;
    private int[] nums1;
    private int[] nums2;

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        m = nums1.length;
        n = nums2.length;
        this.nums1 = nums1;
        this.nums2 = nums2;
        // 第 (m+n+1)/2 与 (m+n+2)/2 小的平均值即为中位数
        int a = f(0, 0, (m + n + 1) / 2);
        int b = f(0, 0, (m + n + 2) / 2);
        return (a + b) / 2.0;
    }

    private int f(int i, int j, int k) {
        // 递归边界：一侧为空则直接偏移取另一侧，k==1 取两首元最小值
        if (i >= m) {
            return nums2[j + k - 1];
        }
        if (j >= n) {
            return nums1[i + k - 1];
        }
        if (k == 1) {
            return Math.min(nums1[i], nums2[j]);
        }
        // 每轮取各自第 p = k/2 个元素比较，越界按哨兵大值处理
        int p = k / 2;
        int x = i + p - 1 < m ? nums1[i + p - 1] : 1 << 30;
        int y = j + p - 1 < n ? nums2[j + p - 1] : 1 << 30;
        // 淘汰较小侧的前 p 个元素并更新待求名次为 k - p
        return x < y ? f(i + p, j, k - p) : f(i, j + p, k - p);
    }
}