// clang-format off
// ============================================================================
// 1465. 切割后面积最大的蛋糕 - 方法一：排序
// 【算法思路】
// 水平切口与竖直切口将蛋糕划分成独立网格，最大块的面积必然等于最大相邻水平间距与最大相邻竖直间距的乘积。
// 分别对水平和竖直切口排序，并补齐边界 0 与 h、w（或单独比较首尾边界差），求得两个方向的最大间隔后相乘并对 10^9 + 7 取模。
// 【图示推演】
// h = 5, w = 4, horizontalCuts = [1, 2, 4], verticalCuts = [1, 3]
// 水平补边界排序: [0, 1, 2, 4, 5] -> 相邻差 [1, 1, 2, 1] -> 最大高 x = 2
// 竖直补边界排序: [0, 1, 3, 4]    -> 相邻差 [1, 2, 1]    -> 最大宽 y = 2
// 最大面积 = (2 * 2) % (10^9 + 7) = 4
// 【复杂度分析】
// 时间复杂度：O(m log m + n log n)，空间复杂度：O(log m + log n)，其中 m、n 为两数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int maxArea(int h, int w, int[] horizontalCuts, int[] verticalCuts) {
        final int mod = (int) 1e9 + 7;
        Arrays.sort(horizontalCuts);
        Arrays.sort(verticalCuts);
        int m = horizontalCuts.length;
        int n = verticalCuts.length;
        // 先计算首尾切口与上下边界 0、h 的最大距离
        long x = Math.max(horizontalCuts[0], h - horizontalCuts[m - 1]);
        long y = Math.max(verticalCuts[0], w - verticalCuts[n - 1]);
        for (int i = 1; i < m; ++i) {
            // 遍历中间相邻水平切口，更新最大高度差
            x = Math.max(x, horizontalCuts[i] - horizontalCuts[i - 1]);
        }
        for (int i = 1; i < n; ++i) {
            y = Math.max(y, verticalCuts[i] - verticalCuts[i - 1]);
        }
        // 用 long 相乘防溢出后取模并转回 int
        return (int) ((x * y) % mod);
    }
}