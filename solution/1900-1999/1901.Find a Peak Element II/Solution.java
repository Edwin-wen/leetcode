// clang-format off
// ============================================================================
// 1901. 寻找峰值 II - 方法一：按行二分查找
//
// 【算法思路】
// 对行号范围 [l, r] 进行二分：取中间行 mid，线性扫描找出该行最大值的列下标 j。
// 由于 mat[mid][j] 已经是第 mid 行的最大值（严格大于左右邻居），只需与下方元素 mat[mid + 1][j] 比较：若 mat[mid][j] > mat[mid + 1][j]，则上半部分 [l, mid] 必存在峰值，令 r = mid；否则下半部分 [mid + 1, r] 必存在峰值，令 l = mid + 1。
// 当 l == r 时，第 l 行的最大值位置 (l, j) 必定严格大于其上下左右四个邻居，即为合法峰值。
//
// 【图示推演】
// 示例: mat = [[10, 20, 15], [21, 30, 14], [7, 16, 32]], [l=0, r=2]
// mid=1: 第 1 行最大值 mat[1][1]=30 > mat[2][1]=16 -> r=1, 区间 [0, 1]
// mid=0: 第 0 行最大值 mat[0][1]=20 < mat[1][1]=30 -> l=1, 区间 [1, 1]
// 收敛于 l=1，第 1 行最大值在 j=1 -> 返回 [1, 1]
//
// 【复杂度分析】
// - 时间复杂度：O(n log m)，其中 m 为行数、n 为列数，二分 O(log m) 次，每次找行最大值 O(n)。
// - 空间复杂度：O(1)，仅使用常量辅助变量。
// ============================================================================
// clang-format on

class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int l = 0, r = mat.length - 1;
        int n = mat[0].length;
        while (l < r) {
            int mid = (l + r) >> 1;
            // 寻找第 mid 行最大值所在的列下标 j
            int j = maxPos(mat[mid]);
            // 比较 mat[mid][j] 与正下方元素以收缩行区间
            if (mat[mid][j] > mat[mid + 1][j]) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        // 返回收敛行 l 及其最大值列下标
        return new int[] {l, maxPos(mat[l])};
    }

    private int maxPos(int[] arr) {
        int j = 0;
        for (int i = 1; i < arr.length; ++i) {
            if (arr[j] < arr[i]) {
                j = i;
            }
        }
        return j;
    }
}