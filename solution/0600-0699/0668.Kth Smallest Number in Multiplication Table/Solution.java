// clang-format off
// ============================================================================
// 668. 乘法表中第k小的数 - 方法一：值域二分查找
//
// 【算法思路】
// m x n 的乘法表共有 m * n 个数，直接展开排序在 m, n <= 30000 时不可行。注意到对于任意整数 x，乘法表中「小于等于 x 的元素个数 cnt(x)」随 x 单调递增，因此可以在值域 [1, m * n] 上二分查找满足 cnt(x) >= k 的最小整数 x。
// 如何统计 cnt(x)：乘法表第 i 行（1 <= i <= m）的元素依次为 i, 2i, ..., ni，其中不超过 x 的元素共有 min(floor(x / i), n) 个，累加全部 m 行即可在 O(m) 时间内得到 cnt(x)。
// 当 cnt(mid) >= k 时，说明第 k 小的数不超过 mid，收缩右边界 right = mid；否则收缩左边界 left = mid + 1。最终收敛到的 left 必然存在于乘法表中且恰好为第 k 小的数。
//
// 【图示推演】
// 示例：m = 3, n = 3, k = 5
// 初始 left = 1, right = 9
// mid = 5: cnt = min(5/1,3) + min(5/2,3) + min(5/3,3) = 3 + 2 + 1 = 6 >= 5 -> right = 5
// mid = 3: cnt = min(3/1,3) + min(3/2,3) + min(3/3,3) = 3 + 1 + 1 = 5 >= 5 -> right = 3
// mid = 2: cnt = 2 + 1 + 0 = 3 < 5 -> left = 3 -> 终止返回 3
//
// 【复杂度分析】
// - 时间复杂度：O(m * log(m * n))，二分查找执行 O(log(mn)) 次，每次统计行数耗时 O(m)。
// - 空间复杂度：O(1)，仅使用常数个整型变量。
// ============================================================================
// clang-format on

class Solution {
    public int findKthNumber(int m, int n, int k) {
        int left = 1, right = m * n;
        while (left < right) {
            // 使用无符号右移 >>> 1 计算中点防止大数加法溢出
            int mid = (left + right) >>> 1;
            int cnt = 0;
            for (int i = 1; i <= m; ++i) {
                // 第 i 行满足 i * j <= mid 的列数为 min(mid / i, n)
                cnt += Math.min(mid / i, n);
            }
            // 找到第一个使得 cnt >= k 成立的值即为第 k 小元素
            if (cnt >= k) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}