// clang-format off
// ============================================================================
// 1482. 制作 m 束花所需的最少天数 - 方法一：二分查找
//
// 【算法思路】
// 1. 答案具有单调性：若等待 days 天能凑齐 m 束花，则等待更多天也一定可以。因此可在天数区间 [1, mx + 1] 上二分查找最小可行天数。
// 2. 判定函数 check(days)：从左到右扫描 bloomDay，统计连续盛开（x <= days）的花朵数 cur；每当 cur == k 就凑成 1 束花（cnt++）并重置 cur = 0；若遇到未开花朵则打断连续性重置 cur = 0。最终判断 cnt >= m。
// 3. 二分结束后若 l > mx，说明即使所有花都开了也无法凑齐 m 束，返回 -1；否则返回 l。
//
// 【图示推演】
// 示例：bloomDay = [1, 10, 3, 10, 2], m = 3, k = 1，mx = 10
//   二分搜索 [1, 11]：
//     mid=6 -> 已开 [1, _, 3, _, 2] -> 3 束 >= 3 (可行) -> r = 6
//     mid=3 -> 已开 [1, _, 3, _, 2] -> 3 束 >= 3 (可行) -> r = 3
//     mid=2 -> 已开 [1, _, _, _, 2] -> 2 束 < 3 (不可行) -> l = 3
//   l == r == 3 <= 10 -> 返回 3
//
// 【复杂度分析】
// - 时间复杂度：O(n log M)，n 为花朵数，M 为最大开花天数（至多 10^9）。
// - 空间复杂度：O(1)，仅使用常数额外变量。
// ============================================================================
// clang-format on

class Solution {
    private int[] bloomDay;
    private int m, k;

    public int minDays(int[] bloomDay, int m, int k) {
        this.bloomDay = bloomDay;
        this.m = m;
        this.k = k;
        final int mx = (int) 1e9;
        int l = 1, r = mx + 1;
        while (l < r) {
            // 在 [1, 1e9 + 1] 范围内二分查找最小天数
            int mid = (l + r) >> 1;
            if (check(mid)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l > mx ? -1 : l;
    }

    private boolean check(int days) {
        int cnt = 0, cur = 0;
        for (int x : bloomDay) {
            // 累加连续已开花朵数，遇未开则中断归零
            cur = x <= days ? cur + 1 : 0;
            // 每凑满 k 朵相邻盛开花即形成一束
            if (cur == k) {
                ++cnt;
                cur = 0;
            }
        }
        return cnt >= m;
    }
}
