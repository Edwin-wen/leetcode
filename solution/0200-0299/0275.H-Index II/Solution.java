// clang-format off
// ============================================================================
// 275. H 指数 II - 方法一：二分查找
//
// 【算法思路】
// 数组 citations 已经按非降序排列。如果存在合法的 H 指数 h（0 <= h <= n），意味着倒数第 h 篇论文（即下标 n - h）及其之后的共 h 篇论文引用次数都 >= h。
// 由于「h 可行」对 h 具有单调性，可以在 [0, n] 范围内对 h 二分查找最大可行值：取上中位数 mid = (left + right + 1) >> 1，若 citations[n - mid] >= mid 说明 mid 可行，令 left = mid；否则令 right = mid - 1。
// （等价地，也可以直接对分界下标 mid 二分寻找首个满足 citations[mid] >= n - mid 的位置，最终结果为 n - left。）
//
// 【图示推演】
// 以 citations = [0, 1, 3, 5, 6]（n = 5）为例，对 h ∈ [0, 5] 二分：
//   left=0, right=5 -> mid=3: citations[5-3]=citations[2]=3 >= 3 => left=3
//   left=3, right=5 -> mid=4: citations[5-4]=citations[1]=1 < 4  => right=3
//   left == right == 3 结束 => 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(log n)，二分查找每次将区间减半，其中 n 为数组长度。
// 空间复杂度：O(1)，仅使用常数个指针变量。
//
// 【语言实现说明】
// Java 实现直接对数组下标二分寻找最左满足 citations[mid] >= n - mid 的分界点，最终返回 n - left（注意当 citations 全为 0 时 left 停在 n，返回 0）。
// ============================================================================
// clang-format on

class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int left = 0, right = n;
        while (left < right) {
            // 使用无符号右移防止 left + right 溢出并二分数组下标
            int mid = (left + right) >>> 1;
            // 若当前位置及右侧共 n - mid 篇引用均 >= n - mid，说明可行点在左半区
            if (citations[mid] >= n - mid) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return n - left;
    }
}